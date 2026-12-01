#!/usr/bin/env python3
"""生成 ConvS2Seq 契约 mock ONNX 模型（groma-naming-engine 推理链路回归夹具）。

1201-1.html 收割的 CnnConvS2SeqTranslator 张量契约：
  Encoder: src_ids [B,S] int64  -> enc_convs [B,S,D] float32, enc_combined [B,S,D] float32
  Decoder: tgt_ids [B,T] int64, enc_convs, enc_combined -> logits [B,T,V] float32

这里不训练网络（真实权重待接入 models.groma.io 替身仓库），而是用常量位置表让
贪婪解码按步确定输出 vortex(4) -> coupler(5) -> eos(3)——足以端到端验证
Java 侧 ONNX 加载、张量流、argMax 解码、词表反解与命名后处理全链路。

再生成:  python3 -I generate_mock_convs2seq.py
"""
import json
from pathlib import Path

import numpy as np
import onnx
from onnx import TensorProto, helper, numpy_helper

OUT_DIR = Path(__file__).resolve().parent
D_MODEL = 8          # 契约维度 D（Java 侧只透传，不校验具体数值）
TABLE_ROWS = 12      # max_tgt_len
V_TGT = 6            # pad/unk/bos/eos/vortex/coupler

# ---------------- encoder: src_ids [B,S] -> [B,S,D] x2 ----------------
c0 = numpy_helper.from_array(np.array([0], dtype="<i8"), "c0")
c1 = numpy_helper.from_array(np.array([1], dtype="<i8"), "c1")
cD = numpy_helper.from_array(np.array([D_MODEL], dtype="<i8"), "cD")
axes2 = numpy_helper.from_array(np.array([2], dtype="<i8"), "axes2")
one5 = numpy_helper.from_array(np.array([1.5], dtype="<f4"), "one5")

enc_nodes = [
    helper.make_node("Shape", ["src_ids"], ["shape"]),
    helper.make_node("Gather", ["shape", "c0"], ["b"], axis=0),
    helper.make_node("Gather", ["shape", "c1"], ["s"], axis=0),
    helper.make_node("Cast", ["src_ids"], ["ids_f"], to=TensorProto.FLOAT),
    helper.make_node("Unsqueeze", ["ids_f", "axes2"], ["ids_3d"]),
    helper.make_node("Concat", ["b", "s", "cD"], ["out_shape"], axis=0),
    helper.make_node("Expand", ["ids_3d", "out_shape"], ["enc_convs"]),
    helper.make_node("Mul", ["enc_convs", "one5"], ["enc_combined"]),
]
enc_graph = helper.make_graph(
    enc_nodes, "mock_convs2seq_encoder",
    [helper.make_tensor_value_info("src_ids", TensorProto.INT64, ["B", "S"])],
    [helper.make_tensor_value_info("enc_convs", TensorProto.FLOAT, ["B", "S", D_MODEL]),
     helper.make_tensor_value_info("enc_combined", TensorProto.FLOAT, ["B", "S", D_MODEL])],
    [c0, c1, cD, axes2, one5],
)

# ---------------- decoder: 按步查常量表 -> logits [B,T,V] ----------------
table = np.zeros((TABLE_ROWS, V_TGT), dtype=np.float32)
for row, tok in enumerate([4, 5] + [3] * (TABLE_ROWS - 2)):  # vortex -> coupler -> eos
    table[row, tok] = 5.0
table_init = numpy_helper.from_array(table, "step_table")
zeros = numpy_helper.from_array(np.zeros(1, dtype=np.float32), "zeros")
one_i = numpy_helper.from_array(np.array(1, dtype="<i8"), "one_i")

dec_nodes = [
    helper.make_node("Shape", ["tgt_ids"], ["tshape"]),
    helper.make_node("Gather", ["tshape", "c1"], ["t1"], axis=0),
    helper.make_node("Squeeze", ["t1", "sq_axes"], ["t_scalar"]),
    helper.make_node("Range", ["zeros_i", "t_scalar", "one_i"], ["steps"]),
    helper.make_node("Gather", ["step_table", "steps"], ["rows"], axis=0),
    helper.make_node("Unsqueeze", ["rows", "axes0"], ["logits"]),
]
sq_axes = numpy_helper.from_array(np.array([0], dtype="<i8"), "sq_axes")
axes0 = numpy_helper.from_array(np.array([0], dtype="<i8"), "axes0")
zeros_i = numpy_helper.from_array(np.array(0, dtype="<i8"), "zeros_i")
dec_graph = helper.make_graph(
    dec_nodes, "mock_convs2seq_decoder",
    [helper.make_tensor_value_info("tgt_ids", TensorProto.INT64, ["B", "T"]),
     helper.make_tensor_value_info("enc_convs", TensorProto.FLOAT, ["B", "S", D_MODEL]),
     helper.make_tensor_value_info("enc_combined", TensorProto.FLOAT, ["B", "S", D_MODEL])],
    [helper.make_tensor_value_info("logits", TensorProto.FLOAT, ["B", "T", V_TGT])],
    [table_init, zeros_i, one_i, sq_axes, axes0, c1],
)

for graph, name in [(enc_graph, "encoder.onnx"), (dec_graph, "decoder.onnx")]:
    model = helper.make_model(graph, producer_name="groma-mock-gen",
                              opset_imports=[helper.make_opsetid("", 17)])
    model.ir_version = 8
    onnx.checker.check_model(model)
    onnx.save(model, OUT_DIR / name)
    print("written", name)

vocab = {
    "pad_id": 0, "unk_id": 1, "bos_id": 2, "eos_id": 3,
    "max_src_len": 32, "max_tgt_len": TABLE_ROWS,
    "src_vocab": {"<pad>": 0, "<unk>": 1, "<bos>": 2, "<eos>": 3,
                  "<role:entity>": 4, "<role:method>": 5, "<role:bool>": 6,
                  "<role:field>": 7, "<role:enum>": 8,
                  "涡": 9, "流": 10, "耦": 11, "合": 12, "器": 13},
    "tgt_vocab": {"<pad>": 0, "<unk>": 1, "<bos>": 2, "<eos>": 3,
                  "vortex": 4, "coupler": 5},
}
(OUT_DIR / "vocab.json").write_text(json.dumps(vocab, ensure_ascii=False, indent=2), encoding="utf-8")
print("written vocab.json")
