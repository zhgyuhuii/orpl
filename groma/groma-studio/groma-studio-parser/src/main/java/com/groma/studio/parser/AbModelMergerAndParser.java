package com.groma.studio.parser;

import com.groma.studio.ir.GromaModuleIR;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * 语料双流合并解析门面（1202-7 架构收割：parser 拆分阶段 1）——
 * 解析编排已迁至包内协作层：{@link AbModelWorker}（解析态与编排）、{@link CanvasJson}（画布 JSON 访问与常量）、
 * {@link TypeMemberHarvester}（结构收获）与 {@link InstanceAssembler}（实例装配）。
 * 本类仅承载公开入口与文件 IO。
 */
public final class AbModelMergerAndParser {

    public GromaModuleIR parse(Path fileAPath, Path fileBPath) {
        try {
            return parse(Files.readAllBytes(fileAPath), Files.readAllBytes(fileBPath));
        } catch (IOException ex) {
            throw new UncheckedIOException("读取模型语料文件失败: " + fileAPath + " / " + fileBPath, ex);
        }
    }

    public GromaModuleIR parse(byte[] bytesA, byte[] bytesB) {
        return new AbModelWorker(bytesA, bytesB).run();
    }
}
