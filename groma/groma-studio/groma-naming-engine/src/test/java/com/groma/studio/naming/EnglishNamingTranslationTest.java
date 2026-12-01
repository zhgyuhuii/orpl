package com.groma.studio.naming;

import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;
import com.groma.studio.naming.IdentifierTranslator.TranslationItem;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

class EnglishNamingTranslationTest {

    @Test
    void postProcessorProducesDeterministicEnglishIdentifiers() {
        Assertions.assertEquals("InfoSyncRepo",
                EnglishIdentifierPostProcessor.toJavaIdentifier("Information synchronization repository", NamingTargetKind.CLASS_ENTITY));
        Assertions.assertEquals("FlowIntoStation",
                EnglishIdentifierPostProcessor.toJavaIdentifier("flow into station", NamingTargetKind.CLASS_ENTITY));
        Assertions.assertEquals("fileEmpty",
                EnglishIdentifierPostProcessor.toJavaIdentifier("is file empty", NamingTargetKind.FIELD_BOOLEAN));
        Assertions.assertEquals("WATER_LOGGING_STATE",
                EnglishIdentifierPostProcessor.toJavaIdentifier("water logging state", NamingTargetKind.ENUM_CONSTANT));
        Assertions.assertEquals("ClassModel",
                EnglishIdentifierPostProcessor.toJavaIdentifier("class", NamingTargetKind.CLASS_ENTITY));
        Assertions.assertEquals("Cafe",
                EnglishIdentifierPostProcessor.toJavaIdentifier("Café", NamingTargetKind.CLASS_ENTITY));
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> EnglishIdentifierPostProcessor.toWords("讯汇", NamingTargetKind.CLASS_ENTITY));
    }

    @Test
    void compositeTranslatorFallsBackAndPreservesBatchKeys() {
        IdentifierTranslator unavailable = new StubTranslator("offline", false, Map.of());
        IdentifierTranslator failing = new StubTranslator("failing", true, Map.of()) {
            @Override
            public Map<String, String> translateBatch(List<TranslationItem> items) {
                throw new IllegalStateException("expected failure");
            }
        };
        IdentifierTranslator english = new StubTranslator("english", true,
                Map.of("讯汇", "Information hub", "积水状态", "water logging state"));
        CompositeIdentifierTranslator composite = new CompositeIdentifierTranslator(List.of(unavailable, failing, english));
        List<TranslationItem> items = List.of(
                new TranslationItem("a", "讯汇", NamingTargetKind.CLASS_ENTITY, null),
                new TranslationItem("b", "积水状态", NamingTargetKind.ENUM_CONSTANT, null));

        Map<String, String> translated = composite.translateBatch(items);

        Assertions.assertEquals(List.of("a", "b"), new ArrayList<>(translated.keySet()), translated.toString());
        Assertions.assertEquals("info hub", translated.get("a"));
        Assertions.assertEquals("water logging state", translated.get("b"));
    }

    @Test
    void facadeKeepsGlossaryPriorityAndUsesTranslatorOnlyForUnknownTerms() {
        IdentifierTranslator translator = new StubTranslator("test", true, Map.of(
                "地铁区间", "wrong translation",
                "涡流耦合器", "Vortex coupler"));
        DeterministicNamingFacade facade = new DeterministicNamingFacade(
                new SymbolLockTable(), new DomainGlossaryTokenizer(), List.of(translator));

        Assertions.assertEquals("MetroSectionEntity",
                facade.resolveEntityClassName("section", "", "地铁区间", "Entity"));
        Assertions.assertEquals("VortexCouplerEntity",
                facade.resolveEntityClassName("coupler", "", "涡流耦合器", "Entity"));
        Assertions.assertEquals("vortexCoupler",
                facade.resolveFieldName("coupler", "name", "", "涡流耦合器", null, false));

        DeterministicNamingFacade offline = new DeterministicNamingFacade(
                new SymbolLockTable(), new DomainGlossaryTokenizer());
        Assertions.assertEquals("InfoHubEntity", offline.resolveEntityClassName("hub", "", "讯汇", "Entity"));
        Assertions.assertEquals("PipingRiskEntity", offline.resolveEntityClassName("risk", "", "管涌险情", "Entity"));
        Assertions.assertEquals("FloodDetentionBasinEntity",
                offline.resolveEntityClassName("basin", "", "蓄滞洪区", "Entity"));
    }

    @Test
    void configuredTranslationModeRejectsPinyinFallback() {
        DeterministicNamingFacade facade = new DeterministicNamingFacade(
                new SymbolLockTable(), new DomainGlossaryTokenizer(), List.of());

        Assertions.assertThrows(IllegalStateException.class,
                () -> facade.resolveEntityClassName("coupler", "", "涡流耦合器", "Entity"));
    }

    @Test
    void facadePrefetchesUnknownSymbolsInOneBatch() {
        AtomicInteger batchCalls = new AtomicInteger();
        IdentifierTranslator translator = new StubTranslator("batch", true, Map.of(
                "涡流耦合器", "vortex coupler",
                "回波阈值", "echo threshold")) {
            @Override
            public Map<String, String> translateBatch(List<TranslationItem> items) {
                batchCalls.incrementAndGet();
                return super.translateBatch(items);
            }
        };
        DeterministicNamingFacade facade = new DeterministicNamingFacade(
                new SymbolLockTable(), new DomainGlossaryTokenizer(), List.of(translator));

        int added = facade.prefetchTranslations(List.of(
                new DeterministicNamingFacade.PrefetchItem(
                        "CLASS:coupler:Entity", "涡流耦合器", NamingTargetKind.CLASS_ENTITY, null),
                new DeterministicNamingFacade.PrefetchItem(
                        "FIELD_coupler:threshold", "回波阈值", NamingTargetKind.FIELD_STANDARD, null)));

        Assertions.assertEquals(2, added);
        Assertions.assertEquals("VortexCouplerEntity",
                facade.resolveEntityClassName("coupler", "", "涡流耦合器", "Entity"));
        Assertions.assertEquals("echoThreshold",
                facade.resolveFieldName("coupler", "threshold", "", "回波阈值", null, false));
        Assertions.assertEquals(1, batchCalls.get());
    }

    @Test
    void asyncBackfillCacheIsScopedAndValidatesEnglish() {
        DeterministicNamingFacade facade = new DeterministicNamingFacade(
                new SymbolLockTable(), new DomainGlossaryTokenizer());

        Assertions.assertTrue(facade.backfillFromAsyncLlm("same", "FIELD_ownerA", "", List.of("information", "hub")));
        Assertions.assertEquals("infoHub",
                facade.resolveFieldName("ownerA", "same", "", "涡流耦合器", null, false));
        Assertions.assertNotEquals("infoHub",
                facade.resolveFieldName("ownerB", "same", "", "涡流耦合器", null, false));
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> facade.backfillFromAsyncLlm("bad", "CLASS", "Entity", List.of("讯汇")));
    }

    @Test
    void openAiCompatibleTranslatorUsesOneDeterministicBatchRequest() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        AtomicReference<String> authorization = new AtomicReference<>();
        AtomicReference<String> requestBody = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/v1/chat/completions", exchange -> {
            authorization.set(exchange.getRequestHeaders().getFirst("Authorization"));
            requestBody.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            String content = "{\"k1\":\"information hub\",\"k2\":\"water logging state\"}";
            byte[] response = mapper.writeValueAsString(Map.of(
                    "choices", List.of(Map.of("message", Map.of("content", content))))).getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        });
        server.start();
        try (OpenAiCompatibleBatchTranslator translator = new OpenAiCompatibleBatchTranslator(
                "http://127.0.0.1:" + server.getAddress().getPort() + "/v1", "secret", "local-model")) {
            List<TranslationItem> items = List.of(
                    new TranslationItem("k1", "讯汇", NamingTargetKind.CLASS_ENTITY, null),
                    new TranslationItem("k2", "积水状态", NamingTargetKind.ENUM_CONSTANT, null));

            Map<String, String> translated = translator.translateBatch(items);
            JsonNode request = mapper.readTree(requestBody.get());

            Assertions.assertEquals("information hub", translated.get("k1"));
            Assertions.assertEquals("water logging state", translated.get("k2"));
            Assertions.assertEquals("Bearer secret", authorization.get());
            Assertions.assertEquals(0.0, request.path("temperature").asDouble());
            Assertions.assertEquals("local-model", request.path("model").asString());
        } finally {
            server.stop(0);
        }
    }

    private static class StubTranslator implements IdentifierTranslator {
        private final String name;
        private final boolean available;
        private final Map<String, String> phrases;

        private StubTranslator(String name, boolean available, Map<String, String> phrases) {
            this.name = name;
            this.available = available;
            this.phrases = new LinkedHashMap<>(phrases);
        }

        @Override
        public boolean isAvailable() {
            return available;
        }

        @Override
        public String providerName() {
            return name;
        }

        @Override
        public String translateToEnglishPhrase(String chineseText, NamingTargetKind kind, String domainHint) {
            return phrases.getOrDefault(chineseText, "");
        }

        @Override
        public Map<String, String> translateBatch(List<TranslationItem> items) {
            Map<String, String> result = new LinkedHashMap<>();
            for (TranslationItem item : items) {
                String phrase = phrases.get(item.sourceText());
                if (phrase != null) {
                    result.put(item.key(), phrase);
                }
            }
            return result;
        }
    }
}
