package com.groma.studio.compiler;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

import java.util.HashSet;
import java.util.Set;

/**
 * 字节码护栏织入器（1202-7 架构收割：ASM 织入挂账的工程落地件）：
 * 在模型类的每条循环回边（方法内已出现过的标签被任意跳转引用）之前插入
 * {@code com.groma.base.engine.GasMeter.chargeLoop()} 静态调用——运行期由
 * {@link com.groma.base.engine.GasMeter} 按线程预算熔断失控循环。
 * 与节点级零时间循环配额互补：护住任意节点体内、手写代码框与热补丁字节码的原生循环。
 * <p>
 * 插入的是零参 void 静态调用：不改变任何跳转目标的栈帧形态，帧表原样拷贝
 * （{@link ClassWriter#ClassWriter(ClassReader, int)} 零标志，不重算帧/最大栈）。
 * 织入失败按 fail-open 返回原字节（护栏缺陷不得阻断模型装载），由调用方记录问题。
 * 开关：{@code groma.gas.weave}（默认开）。
 * </p>
 */
public final class BytecodeGuardrailWeaver {

    /** 模型字节码中可引用到的燃气表（宿主 parent classpath 上的引擎内核） */
    public static final String GAS_METER_OWNER = "com/groma/base/engine/GasMeter";
    public static final String CHARGE_LOOP_METHOD = "chargeLoop";

    private BytecodeGuardrailWeaver() {
    }

    /** 是否织入（配置开关） */
    public static boolean enabled() {
        return Boolean.parseBoolean(System.getProperty("groma.gas.weave", "true"));
    }

    /**
     * 对单个类字节码执行回边计费织入；输入不是合法类文件或开关关闭时原样返回
     *
     * @return 织入后的字节码（无回边或未织入时可能等于原引用）
     */
    public static byte[] weave(byte[] original) {
        if (!enabled() || original == null || original.length == 0) {
            return original;
        }
        try {
            ClassReader reader = new ClassReader(original);
            ClassWriter writer = new ClassWriter(reader, 0);
            reader.accept(new BackEdgeMeterVisitor(writer), 0);
            return writer.toByteArray();
        } catch (RuntimeException ex) {
            // fail-open：织入失败不阻断模型装载（护栏自身缺陷绝不能变成可用性缺陷）
            return original;
        }
    }

    /** 回边计费访问器：记录方法内已 visit 的标签，GOTO 命中已访问标签即回边 */
    private static final class BackEdgeMeterVisitor extends ClassVisitor {

        BackEdgeMeterVisitor(ClassWriter writer) {
            super(Opcodes.ASM9, writer);
        }

        @Override
        public MethodVisitor visitMethod(int access, String name, String descriptor,
                                         String signature, String[] exceptions) {
            MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
            return new MethodVisitor(Opcodes.ASM9, mv) {
                private final Set<Object> visitedLabels = new HashSet<>();

                @Override
                public void visitLabel(org.objectweb.asm.Label label) {
                    visitedLabels.add(label);
                    super.visitLabel(label);
                }

                @Override
                public void visitJumpInsn(int opcode, org.objectweb.asm.Label label) {
                    // 回边判定：任意跳转（含条件跳转）命中方法内已访问标签即回边——
                    // ECJ 的 for 循环回边形态是 if_icmp<cond> 回跳循环头，而非 GOTO（织入探针实证）
                    boolean backEdge = visitedLabels.contains(label);
                    if (backEdge) {
                        // 回边计费：先计费后跳转（invokestatic 零参零返回，操作数栈与帧形态均不变）
                        super.visitMethodInsn(Opcodes.INVOKESTATIC, GAS_METER_OWNER,
                                CHARGE_LOOP_METHOD, "()V", false);
                    }
                    super.visitJumpInsn(opcode, label);
                }
            };
        }
    }
}
