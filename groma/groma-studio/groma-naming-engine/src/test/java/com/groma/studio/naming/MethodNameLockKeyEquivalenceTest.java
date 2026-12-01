package com.groma.studio.naming;

import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

/**
 * 1201-2 收敛回归：resolveMethodName 与现网 PlanModel:642 原写法
 * {@code resolveFieldName("method:" + ownerTypeId, "method:" + procEntityId, ...)}
 * 锁键与词典/拼音输出逐字节一致——快照零漂移红线。
 */
class MethodNameLockKeyEquivalenceTest {

    @Test
    void methodNameMatchesLegacyResolveFieldNameKeyAndOutput() {
        for (String zh : List.of("讯汇", "涡流耦合器", "查询专题模板配置数据")) {
            SymbolLockTable legacyTable = new SymbolLockTable();
            DeterministicNamingFacade legacy = new DeterministicNamingFacade(legacyTable, new DomainGlossaryTokenizer());
            String legacyName = legacy.resolveFieldName("method:t1", "method:p1", "", zh, null, false);

            SymbolLockTable newTable = new SymbolLockTable();
            DeterministicNamingFacade facade = new DeterministicNamingFacade(newTable, new DomainGlossaryTokenizer());
            String newName = facade.resolveMethodName("t1", "p1", "", zh);

            Assertions.assertEquals(legacyName, newName, "词典/拼音路径必须逐字节一致: " + zh);
            Assertions.assertEquals(legacyTable.snapshot(), newTable.snapshot(),
                    "锁表键必须与 PlanModel:642 原写法完全一致: " + zh);
        }
    }

    @Test
    void methodNameCarriesMethodRoleIntoTranslatorOnly() {
        // Tier 3 存活时，METHOD_NAME 角色应传入翻译器（词典未命中的词才到 Tier 3）
        NamingTargetKind[] seenKind = {null};
        IdentifierTranslator recorder = new IdentifierTranslator() {
            @Override
            public boolean isAvailable() {
                return true;
            }

            @Override
            public String translateToEnglishPhrase(String chineseText, NamingTargetKind kind, String domainHint) {
                if ("涡流耦合器".equals(chineseText)) {
                    seenKind[0] = kind;
                    return "vortex coupler";
                }
                return "";
            }
        };
        DeterministicNamingFacade facade = new DeterministicNamingFacade(
                new SymbolLockTable(), new DomainGlossaryTokenizer(), List.of(recorder));
        Assertions.assertEquals("vortexCoupler", facade.resolveMethodName("t2", "p2", "", "涡流耦合器"));
        Assertions.assertEquals(NamingTargetKind.METHOD_NAME, seenKind[0],
                "resolveMethodName 必须以 METHOD_NAME 角色进入 Tier 3");
    }
}
