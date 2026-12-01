#!/usr/bin/env python3
"""Groma 命名引擎 ConvS2Seq (1D-CNN + GLU) 端到端自训练、ONNX 导出脚本（1201-2.html 收割）。

种子语料直接来自仓内 groma-glossary*.properties（中文术语 -> 英文下划线词），
并合成动宾组合短语增强泛化；无需任何外部数据集。导出的张量契约与
groma-naming-engine 的 CnnConvS2SeqTranslator 严丝合缝：
  Encoder: src_ids [B,S] int64 -> enc_convs/enc_combined [B,S,D] float32
  Decoder: tgt_ids [B,T] int64, enc_convs, enc_combined -> logits [B,T,V] float32

用法（仓库 groma/ 根目录）:
  pip install torch onnx
  python tools/cnn-zh2en-trainer/train_and_export.py
产出:
  groma-naming-engine/src/main/resources/models/cnn-zh2en/{encoder.onnx, decoder.onnx, vocab.json}
（该目录已 gitignore；部署时放入 jar 同级 models/cnn-zh2en/ 或随包 resources 分发均自动生效）
"""
import copy
import json
import math
import random
from pathlib import Path

import torch
import torch.nn as nn
import torch.nn.functional as F

REPO_ROOT = Path(__file__).resolve().parents[2]
GLOSSARY_DIR = REPO_ROOT / "groma-studio/groma-naming-engine/src/main/resources/com/groma/studio/naming"
OUTPUT_DIR = REPO_ROOT / "groma-studio/groma-naming-engine/src/main/resources/models/cnn-zh2en"
ROLE_TOKENS = ["<role:entity>", "<role:method>", "<role:field>", "<role:bool>", "<role:enum>"]
VERB_PREFIXES = ("计算", "生成", "获取", "更新", "创建", "删除", "修改", "查询", "加载")


def load_glossary_pairs():
    pairs = []
    for prop_file in sorted(GLOSSARY_DIR.glob("groma-glossary*.properties")):
        for raw_line in prop_file.read_text(encoding="utf-8").splitlines():
            line = raw_line.strip()
            if not line or line.startswith("#") or "=" not in line:
                continue
            zh, en = [x.strip() for x in line.split("=", 1)]
            en_tokens = [t for t in en.lower().split("_") if t]
            if not zh or not en_tokens:
                continue
            if zh.startswith("是否") and len(zh) > 2:
                pairs.append(("<role:bool>", zh[2:], en_tokens))
            elif any(zh.startswith(v) for v in VERB_PREFIXES):
                pairs.append(("<role:method>", zh, en_tokens))
            else:
                pairs.append(("<role:entity>", zh, en_tokens))
                pairs.append(("<role:field>", zh, en_tokens))
    # 合成动宾组合短语增强泛化（"查询+专题"这类词典未整词收录、生产会落到 Tier 3 的输入）
    verbs = [("查询", "query"), ("加载", "load"), ("新增", "create"), ("修改", "update"), ("删除", "delete")]
    nouns = [(zh, toks) for r, zh, toks in pairs if r == "<role:entity>" and 2 <= len(zh) <= 4][:80]
    for v_zh, v_en in verbs:
        for n_zh, n_toks in nouns:
            pairs.append(("<role:method>", v_zh + n_zh, [v_en] + n_toks[:4]))
    return pairs


class Conv1dGluEncoder(nn.Module):
    """堆叠一维卷积 + GLU 门控线性单元编码器"""

    def __init__(self, vocab_size: int, d_model: int = 128, max_len: int = 32, num_layers: int = 4, k: int = 3):
        super().__init__()
        self.tok_emb = nn.Embedding(vocab_size, d_model, padding_idx=0)
        self.pos_emb = nn.Embedding(max_len, d_model)
        self.convs = nn.ModuleList([nn.Conv1d(d_model, d_model * 2, k, padding=k // 2) for _ in range(num_layers)])
        self.scale = math.sqrt(0.5)

    def forward(self, src_ids: torch.Tensor):
        pos = torch.arange(0, src_ids.size(1), device=src_ids.device).unsqueeze(0)
        emb = self.tok_emb(src_ids) + self.pos_emb(pos)
        x = emb.transpose(1, 2)
        for conv in self.convs:
            x = (F.glu(conv(x), dim=1) + x) * self.scale
        enc_convs = x.transpose(1, 2)
        return enc_convs, (enc_convs + emb) * self.scale


class CausalConv1dGluDecoder(nn.Module):
    """因果左填充一维卷积 + 多步编码器注意力解码器（严格屏蔽未来时刻信息）"""

    def __init__(self, vocab_size: int, d_model: int = 128, max_len: int = 16, num_layers: int = 4, k: int = 3):
        super().__init__()
        self.k = k
        self.tok_emb = nn.Embedding(vocab_size, d_model, padding_idx=0)
        self.pos_emb = nn.Embedding(max_len, d_model)
        self.convs = nn.ModuleList([nn.Conv1d(d_model, d_model * 2, k) for _ in range(num_layers)])
        self.attn_proj = nn.ModuleList([nn.Linear(d_model, d_model) for _ in range(num_layers)])
        self.out_proj = nn.Linear(d_model, vocab_size)
        self.scale = math.sqrt(0.5)

    def forward(self, tgt_ids: torch.Tensor, enc_convs: torch.Tensor, enc_combined: torch.Tensor):
        pos = torch.arange(0, tgt_ids.size(1), device=tgt_ids.device).unsqueeze(0)
        t_emb = self.tok_emb(tgt_ids) + self.pos_emb(pos)
        x = t_emb.transpose(1, 2)
        for conv, proj in zip(self.convs, self.attn_proj):
            conv_out = F.glu(conv(F.pad(x, (self.k - 1, 0))), dim=1)
            q = (proj(conv_out.transpose(1, 2)) + t_emb) * self.scale
            attn = F.softmax(torch.bmm(q, enc_convs.transpose(1, 2)), dim=-1)
            ctx = torch.bmm(attn, enc_combined).transpose(1, 2)
            x = (conv_out + ctx + x) * self.scale
        return self.out_proj(x.transpose(1, 2))


def main():
    random.seed(42)
    torch.manual_seed(42)
    samples = load_glossary_pairs()
    if not samples:
        raise SystemExit(f"种子语料为空：请检查 {GLOSSARY_DIR} 下的 groma-glossary*.properties")
    src_vocab = {"<pad>": 0, "<unk>": 1, "<bos>": 2, "<eos>": 3}
    for rt in ROLE_TOKENS:
        src_vocab[rt] = len(src_vocab)
    tgt_vocab = {"<pad>": 0, "<unk>": 1, "<bos>": 2, "<eos>": 3}
    for _, zh, en_tokens in samples:
        for ch in zh:
            if not ch.isspace() and ch not in src_vocab:
                src_vocab[ch] = len(src_vocab)
        for tok in en_tokens:
            if tok not in tgt_vocab:
                tgt_vocab[tok] = len(tgt_vocab)
    print(f"样本 {len(samples)} 条 | src 词表 {len(src_vocab)} | tgt 词表 {len(tgt_vocab)}")

    encoder = Conv1dGluEncoder(len(src_vocab))
    decoder = CausalConv1dGluDecoder(len(tgt_vocab))
    optim = torch.optim.AdamW(list(encoder.parameters()) + list(decoder.parameters()), lr=3e-3)
    # 构建对齐张量批次并训练（bos + <=10 词 + eos，与 max_tgt_len=12 对齐）
    encoded = []
    for role, zh, en_tokens in samples:
        s_ids = [src_vocab[role]] + [src_vocab.get(c, 1) for c in zh[:28]] + [3]
        t_ids = [2] + [tgt_vocab[t] for t in en_tokens[:10]] + [3]
        encoded.append((s_ids, t_ids))
    best_loss = float("inf")
    best_states = None
    for epoch in range(120):
        random.shuffle(encoded)
        total_loss = 0.0
        for i in range(0, len(encoded), 32):
            batch = encoded[i:i + 32]
            max_s = max(len(x[0]) for x in batch)
            max_t = max(len(x[1]) for x in batch)
            src_tensor = torch.tensor([x[0] + [0] * (max_s - len(x[0])) for x in batch], dtype=torch.long)
            tgt_tensor = torch.tensor([x[1] + [0] * (max_t - len(x[1])) for x in batch], dtype=torch.long)
            enc_c, enc_comb = encoder(src_tensor)
            logits = decoder(tgt_tensor[:, :-1], enc_c, enc_comb)
            loss = F.cross_entropy(logits.reshape(-1, logits.size(-1)), tgt_tensor[:, 1:].reshape(-1), ignore_index=0)
            optim.zero_grad()
            loss.backward()
            # 梯度裁剪：GLU 卷积栈 + lr=3e-3 在 45 轮内易发散（实测 epoch 30 loss 冲到 33 万），必须裁剪稳住
            torch.nn.utils.clip_grad_norm_(list(encoder.parameters()) + list(decoder.parameters()), 1.0)
            optim.step()
            total_loss += loss.item()
        # 保留历史最优权重：导出永远用 loss 最低一轮，后期发散不影响产物
        if total_loss < best_loss:
            best_loss = total_loss
            best_states = (copy.deepcopy(encoder.state_dict()), copy.deepcopy(decoder.state_dict()))
        if (epoch + 1) % 15 == 0:
            print(f"[Epoch {epoch + 1}/120] loss={total_loss:.4f} (best={best_loss:.4f})")
    encoder.load_state_dict(best_states[0])
    decoder.load_state_dict(best_states[1])
    print(f"采用最优轮权重导出，best loss={best_loss:.4f}")

    OUTPUT_DIR.mkdir(parents=True, exist_ok=True)
    encoder.eval()
    decoder.eval()
    dummy_src = torch.tensor([[4, 8, 9, 3]], dtype=torch.long)
    torch.onnx.export(encoder, (dummy_src,), OUTPUT_DIR / "encoder.onnx",
                      input_names=["src_ids"], output_names=["enc_convs", "enc_combined"],
                      dynamic_axes={"src_ids": {0: "b", 1: "s"}, "enc_convs": {0: "b", 1: "s"},
                                    "enc_combined": {0: "b", 1: "s"}},
                      opset_version=17)
    ec, ecomb = encoder(dummy_src)
    dummy_tgt = torch.tensor([[2, 4]], dtype=torch.long)
    torch.onnx.export(decoder, (dummy_tgt, ec, ecomb), OUTPUT_DIR / "decoder.onnx",
                      input_names=["tgt_ids", "enc_convs", "enc_combined"], output_names=["logits"],
                      dynamic_axes={"tgt_ids": {0: "b", 1: "t"}, "enc_convs": {0: "b", 1: "s"},
                                    "enc_combined": {0: "b", 1: "s"}, "logits": {0: "b", 1: "t"}},
                      opset_version=17)
    (OUTPUT_DIR / "vocab.json").write_text(json.dumps({
        "pad_id": 0, "unk_id": 1, "bos_id": 2, "eos_id": 3,
        "max_src_len": 32, "max_tgt_len": 12,
        "src_vocab": src_vocab, "tgt_vocab": tgt_vocab
    }, ensure_ascii=False, indent=2), encoding="utf-8")
    for f in ("encoder.onnx", "decoder.onnx", "vocab.json"):
        p = OUTPUT_DIR / f
        if not p.is_file() or p.stat().st_size <= 16:
            raise SystemExit(f"导出产物缺失或为空: {p}")
    # 新版 torch 默认外置权重（*.onnx.data）：内联为单文件自包含 ONNX，
    # 与 CnnModelConfig.REQUIRED_FILES 三文件契约对齐（拷贝 3 个文件即可部署）
    import onnx
    for f in ("encoder.onnx", "decoder.onnx"):
        p = OUTPUT_DIR / f
        model = onnx.load(str(p))  # load_external_data 默认 True，读入 .data
        onnx.save(model, str(p))
    for data_file in sorted(OUTPUT_DIR.glob("*.onnx.data")):
        data_file.unlink()
    print(f"导出成功（已内联权重为单文件） -> {OUTPUT_DIR}")


if __name__ == "__main__":
    main()
