package com.groma.base.engine;

/**
 * 字节码级循环配额熔断异常（1202-7 架构收割：ASM 织入护栏的运行期内核）：
 * 织入后的模型字节码在每次循环回边处调用 {@link GasMeter#chargeLoop()}，
 * 单线程预算耗尽即抛出本异常——仅隔离当前故障过程（GromaProcessTask 按 RuntimeException
 * 失败路径收束），同核其余模型推演零中断。
 */
public class GasQuotaExceededException extends RuntimeException {

    public GasQuotaExceededException(String message) {
        super(message);
    }
}
