package com.groma.studio.parser;

import com.groma.studio.ir.CompilePlanIR;
import com.groma.studio.ir.GromaModuleIR;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** 临时探针（场景直挂实例取证，跑完即删） */
class SceneSpecProbeTest {

    @Test
    void probe() throws Exception {
        Path dir = null;
        for (Path p = Path.of("").toAbsolutePath(); p != null; p = p.getParent()) {
            for (Path c : List.of(p.resolve("docs/model-data"), p.resolve("groma/docs/model-data"))) {
                if (Files.isDirectory(c)) {
                    dir = c;
                    break;
                }
            }
            if (dir != null) break;
        }
        org.junit.jupiter.api.Assumptions.assumeTrue(dir != null);
        GromaModuleIR ir = new AbModelMergerAndParser().parse(dir.resolve("2-a.json"), dir.resolve("2-b.json"));
        CompilePlanIR plan = ir.compilePlan();
        System.out.println("SCENES:");
        ir.scenes().forEach(s -> System.out.println("  scene " + s.zhName() + " entity=" + s.entityId()
                + " initMembers=" + s.initMembers().size()
                + " defaultStartProcesses=" + s.defaultStartProcessIds()));
        System.out.println("INSTANCES:");
        for (CompilePlanIR.InstanceIR inst : plan.instances()) {
            System.out.println("  inst " + inst.instanceId().substring(0, Math.min(20, inst.instanceId().length()))
                    + " type=" + inst.typeId().substring(0, Math.min(12, inst.typeId().length()))
                    + " zh=" + inst.zhName()
                    + " spec=" + (inst.spec() != null ? inst.spec().getClass().getSimpleName() : "null"));
            if (inst.spec() instanceof CompilePlanIR.ObjectSpec os) {
                os.members().forEach((k, v) -> System.out.println("     member " + k.substring(0, Math.min(12, k.length()))
                        + " -> " + (v != null ? v.getClass().getSimpleName() : "null")));
            }
        }
        // 场景成员的 spec（PlanModel.scenes 里 SceneMember.value）
        System.out.println("SCENE TYPE DEFS (kind=SCENE):");
        plan.types().stream().filter(t -> "SCENE".equals(t.kind())).forEach(t -> {
            System.out.println("  sceneType " + t.zhName() + " id=" + t.entityId() + " members=" + t.members().size());
            t.members().forEach(m -> System.out.println("     m " + m.zhName() + " fieldType=" + m.fieldType()
                    + " range=" + m.typeRange() + " ref=" + m.refTypeId()));
        });
    }
}
