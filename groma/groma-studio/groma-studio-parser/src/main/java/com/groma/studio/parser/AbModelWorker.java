package com.groma.studio.parser;

import com.groma.studio.ir.CompilePlanIR;
import com.groma.studio.ir.CompilePlanIR.ArgBindingIR;
import com.groma.studio.ir.CompilePlanIR.AssocTypeIR;
import com.groma.studio.ir.CompilePlanIR.BuiltinIR;
import com.groma.studio.ir.CompilePlanIR.ConditionIR;
import com.groma.studio.ir.CompilePlanIR.ConditionRuleIR;
import com.groma.studio.ir.CompilePlanIR.ControlRuleIR;
import com.groma.studio.ir.CompilePlanIR.ExceptionFlowIR;
import com.groma.studio.ir.CompilePlanIR.LengthMemberIR;
import com.groma.studio.ir.CompilePlanIR.ProxyDefIR;
import com.groma.studio.ir.CompilePlanIR.ConstIR;
import com.groma.studio.ir.CompilePlanIR.DefaultStartIR;
import com.groma.studio.ir.CompilePlanIR.InstanceIR;
import com.groma.studio.ir.CompilePlanIR.ListSpec;
import com.groma.studio.ir.CompilePlanIR.LocalIR;
import com.groma.studio.ir.CompilePlanIR.LocalVarIR;
import com.groma.studio.ir.CompilePlanIR.MapSpec;
import com.groma.studio.ir.CompilePlanIR.MemberIR;
import com.groma.studio.ir.CompilePlanIR.MemberPathIR;
import com.groma.studio.ir.CompilePlanIR.ManualStartIR;
import com.groma.studio.ir.CompilePlanIR.NamedInstanceIR;
import com.groma.studio.ir.CompilePlanIR.NextIR;
import com.groma.studio.ir.CompilePlanIR.NodeIR;
import com.groma.studio.ir.CompilePlanIR.NodeOutputIR;
import com.groma.studio.ir.CompilePlanIR.NullSpec;
import com.groma.studio.ir.CompilePlanIR.ObjectSpec;
import com.groma.studio.ir.CompilePlanIR.OperandIR;
import com.groma.studio.ir.CompilePlanIR.ParamIR;
import com.groma.studio.ir.CompilePlanIR.PortIR;
import com.groma.studio.ir.CompilePlanIR.PostIR;
import com.groma.studio.ir.CompilePlanIR.ProcessDefIR;
import com.groma.studio.ir.CompilePlanIR.RefSpec;
import com.groma.studio.ir.CompilePlanIR.ScalarSpec;
import com.groma.studio.ir.CompilePlanIR.SelfIR;
import com.groma.studio.ir.CompilePlanIR.TriggerIR;
import com.groma.studio.ir.CompilePlanIR.TypeDefIR;
import com.groma.studio.ir.CompilePlanIR.ValueSpec;
import com.groma.studio.ir.GromaModuleIR;
import com.groma.studio.ir.GromaTypes;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;

/**
 * 语料双流合并解析编排器（1202-7 架构收割：parser 拆分阶段 1 自 AbModelMergerAndParser 内部类顶层化）：
 * 持有全部解析态（实体/视图索引、组织树、类型/成员归属、枚举映射、过程与触发器收集），
 * 编排 结构收获（TypeMemberHarvester）/ 实例装配（InstanceAssembler）/ 过程图与触发器接线（留在本类）。
 * 行为与拆分前逐字节一致；公开入口仍为 AbModelMergerAndParser#parse。
 */
final class AbModelWorker {

    private static final Logger log = LoggerFactory.getLogger(AbModelWorker.class);

        /** 结构收获协作层（1202-7 拆分阶段 1）：类型/成员/关联/枚举与审计 */
        final TypeMemberHarvester harvester = new TypeMemberHarvester(this);
        /** 实例与装配协作层（1202-7 拆分阶段 1）：命名实例、关联类型与模块 IR 组装 */
        final InstanceAssembler assembler = new InstanceAssembler(this, harvester);


        final byte[] bytesA;
        final byte[] bytesB;
        final ObjectMapper mapper = new ObjectMapper();

        final TreeMap<String, JsonNode> entities = new TreeMap<>();
        final TreeMap<String, List<JsonNode>> rawViews = new TreeMap<>();
        final Map<String, ViewCtx> viewCache = new HashMap<>();

        final Map<String, String> treeTop = new HashMap<>();
        final Map<String, List<String>> treeChildren = new HashMap<>();
        final List<String> treeSceneIds = new ArrayList<>();
        final Set<String> builtinTypeIds = new HashSet<>();
        final LinkedHashSet<String> domainTypeIds = new LinkedHashSet<>();
        final List<String> sceneIds = new ArrayList<>();
        final List<String> assocTypeIds = new ArrayList<>();
        final Map<String, String> typeKind = new HashMap<>();
        final Map<String, List<String>> typeMembers = new HashMap<>();
        final Map<String, String> memberOwner = new HashMap<>();
        final Map<String, String> enumOfState = new HashMap<>();
        final Map<String, List<String>> enumStates = new HashMap<>();
        final Map<String, String> enumInitial = new HashMap<>();
        final List<String> warnings = new ArrayList<>();

        final Map<String, String> defKeyCache = new HashMap<>();
        final List<ProcessDefIR> processDefs = new ArrayList<>();
        final List<TriggerIR> triggers = new ArrayList<>();
        final List<DefaultStartIR> defaultStarts = new ArrayList<>();
        final List<ManualStartIR> manualStarts = new ArrayList<>();

        String modelId = "";
        String modelLabel = "";
        int modelVersion = 1;

        /**
         * 本轮解析推导的步长毫秒（1030-1.html GAP-08b 收割）：取语料实体 timeAccuracyValue ×
         * timeAccuracyUnit 换算后的最小毫秒精度（说明书"可达调用图最小时间精度步长"），
         * 无任何精度实体时维持 {@link CanvasJson#DEFAULT_STEP_MS}。FIXED 延迟
         * 换算与 CompilePlanIR configuredStepMs 共用它，消除两处 1000L 硬编码。
         */
        long derivedStepMs = CanvasJson.DEFAULT_STEP_MS;

        AbModelWorker(byte[] bytesA, byte[] bytesB) {
            this.bytesA = bytesA;
            this.bytesB = bytesB;
        }

        GromaModuleIR run() {
            JsonNode objA = unwrap(mapper.readTree(bytesA));
            JsonNode objB = unwrap(mapper.readTree(bytesB));
            if (objA == null || !objA.isObject() || !CanvasJson.field(objA, "entities").isArray()) {
                throw new IllegalArgumentException("[PRS-ERR-001] a.json 主体缺少 entities 实体表");
            }
            modelId = CanvasJson.text(objA, "id");
            modelLabel = CanvasJson.text(objA, "label");
            modelVersion = (int) CanvasJson.longOf(objA, "version", 1L);

            indexEntities(objA);
            derivePlanStepMs();
            collectCells(CanvasJson.field(objA, "cellMap"));
            if (objB != null) {
                collectCells(CanvasJson.field(objB, "cellMap"));
            }
            walkTree(CanvasJson.field(objA, "nodes"), "");
            harvester.classifyTypes();
            harvester.indexEnums();
            harvester.backfillComponentEnumsFromStates();
            buildProcessDefs();
            buildWiring();
            harvester.auditOrphanSemanticLinks();

            CompilePlanIR plan = new CompilePlanIR(
                    derivedStepMs, harvester.buildTypeDefs(), List.copyOf(processDefs), assembler.buildInstances(), assembler.buildAssocTypes(),
                    List.copyOf(triggers), List.copyOf(defaultStarts), List.copyOf(manualStarts), List.copyOf(warnings));
            log.info("[Parser] 模型 {} v{}：实体 {}，视图 {}，过程定义 {}，事件接线 {}，默认启动 {}，手动启动 {}，诊断 {}",
                    modelLabel, modelVersion, entities.size(), rawViews.size(), processDefs.size(),
                    triggers.size(), defaultStarts.size(), manualStarts.size(), warnings.size());
            return assembler.assemble(plan);
        }

        // ------------------------------------------------------------------ 基础索引

        JsonNode unwrap(JsonNode raw) {
            if (raw == null) {
                return null;
            }
            JsonNode obj = CanvasJson.field(raw, "obj");
            if (obj != null) {
                return obj.isString() ? mapper.readTree(obj.asString()) : obj;
            }
            JsonNode data = CanvasJson.field(raw, "data");
            return (data != null && data.isObject()) ? data : raw;
        }

        void indexEntities(JsonNode objA) {
            for (JsonNode entity : CanvasJson.field(objA, "entities")) {
                String id = CanvasJson.text(entity, "id");
                if (!id.isEmpty()) {
                    entities.put(id, entity);
                }
            }
        }

        void collectCells(JsonNode cellMap) {
            if (cellMap == null || !cellMap.isObject()) {
                return;
            }
            for (Map.Entry<String, JsonNode> entry : cellMap.properties()) {
                JsonNode cells = entry.getValue();
                List<JsonNode> list = new ArrayList<>();
                if (cells != null && cells.isArray()) {
                    for (JsonNode cell : cells) {
                        list.add(cell);
                    }
                }
                // B 覆盖 A
                rawViews.put(entry.getKey(), list);
            }
        }

        ViewCtx view(String viewId) {
            if (viewId == null || viewId.isEmpty() || !rawViews.containsKey(viewId)) {
                return null;
            }
            return viewCache.computeIfAbsent(viewId, id -> new ViewCtx(id, rawViews.get(id)));
        }

        void walkTree(JsonNode nodes, String top) {
            if (nodes == null || !nodes.isArray()) {
                return;
            }
            for (JsonNode node : nodes) {
                String label = CanvasJson.text(node, "label");
                String currentTop = top.isEmpty() ? label : top;
                String eid = CanvasJson.text(node, "entityId");
                JsonNode kids = CanvasJson.field(node, "nodes");
                if (!eid.isEmpty()) {
                    treeTop.put(eid, currentTop);
                    if ("SCENE".equals(CanvasJson.text(node, "type")) && CanvasJson.SCENES_TOP.equals(currentTop)) {
                        treeSceneIds.add(eid);
                    }
                    List<String> children = new ArrayList<>();
                    if (kids != null && kids.isArray()) {
                        for (JsonNode kid : kids) {
                            String kidEid = CanvasJson.text(kid, "entityId");
                            if (!kidEid.isEmpty()) {
                                children.add(kidEid);
                            }
                        }
                    }
                    treeChildren.put(eid, children);
                }
                walkTree(kids, currentTop);
            }
        }

        // ------------------------------------------------------------------ 类型、成员、枚举

        /**
         * 收割块 18（模型 2 组件枚举兜底）：ENUM 定义视图未随本包导出时，
         * 从 STATE 实体的 typeEntityId 反向归集枚举归属（enumOfState），避免枚举字段降级为 String。
         */
        boolean isTimeRelated(JsonNode node) {
            if (!"RELATED".equalsIgnoreCase(CanvasJson.text(node, "timeRelated"))) {
                return false;
            }
            if ("INNER".equalsIgnoreCase(CanvasJson.text(node, "componentType"))
                    && CanvasJson.text(node, "timeNormal").isBlank()
                    && CanvasJson.text(node, "timeAccuracyValue").isBlank()
                    && CanvasJson.text(node, "distribution").isBlank()) {
                return false;
            }
            return true;
        }

        boolean isToolProcess(JsonNode entity) {
            return entity != null && !CanvasJson.text(entity, "innerClass").isEmpty();
        }

        boolean isBusinessProcess(JsonNode entity) {
            return entity != null && CanvasJson.PROCESS_CELL_TYPES.contains(CanvasJson.text(entity, "type")) && !isToolProcess(entity)
                    && !CanvasJson.BUILTIN_TOOL_TOPS.contains(treeTop.getOrDefault(CanvasJson.text(entity, "id"), ""));
        }

        /** 过程定义键：有独立设计视图按视图去重（多份实体副本共享一份流程），无设计视图的叶过程按实体 */
        String defKeyOf(JsonNode entity) {
            String id = CanvasJson.text(entity, "id");
            String cached = defKeyCache.get(id);
            if (cached != null) {
                return cached;
            }
            String designView = CanvasJson.text(entity, "designViewId");
            String key = (designView.isEmpty() || !rawViews.containsKey(designView)) ? "ent:" + id : "dv:" + designView;
            defKeyCache.put(id, key);
            return key;
        }

        String ownerKindOf(String typeId) {
            return typeId == null || typeId.isEmpty() ? "INDEPENDENT" : typeKind.getOrDefault(typeId, CanvasJson.TYPE_KIND);
        }

        // ------------------------------------------------------------------ 类型占位

        String refTypeIdOf(JsonNode entity) {
            JsonNode custom = CanvasJson.field(entity, "customType");
            if (custom != null && custom.isObject()) {
                String id = CanvasJson.text(custom, "id");
                if (entities.containsKey(id)) {
                    return id;
                }
                String byLabel = findByLabel(CanvasJson.text(custom, "label"), "ENUM".equals(CanvasJson.text(entity, "typeRange")));
                if (!byLabel.isEmpty()) {
                    return byLabel;
                }
            }
            return findByLabel(CanvasJson.text(entity, "label"), "ENUM".equals(CanvasJson.text(entity, "typeRange")));
        }

        String findByLabel(String label, boolean enumFirst) {
            if (label.isEmpty()) {
                return "";
            }
            String typeHit = "";
            String enumHit = "";
            for (String eid : entities.keySet()) {
                JsonNode entity = entities.get(eid);
                if (!label.equals(CanvasJson.text(entity, "label"))) {
                    continue;
                }
                String type = CanvasJson.text(entity, "type");
                if (enumHit.isEmpty() && "ENUM".equals(type)) {
                    enumHit = eid;
                } else if (typeHit.isEmpty() && ("TYPE".equals(type) || "ASSOCIATION-TYPE".equals(type))) {
                    typeHit = eid;
                }
            }
            if (enumFirst) {
                return !enumHit.isEmpty() ? enumHit : typeHit;
            }
            return !typeHit.isEmpty() ? typeHit : enumHit;
        }

        /** 实体（成员 / 关联对象 / 模板成员）的 Java 类型占位 */
        String slotType(JsonNode entity) {
            if (entity == null) {
                return GromaTypes.OBJECT;
            }
            String typeRange = CanvasJson.text(entity, "typeRange");
            String element;
            if ("ENUM".equals(typeRange)) {
                String enumId = refTypeIdOf(entity);
                element = enumId.isEmpty() ? GromaTypes.STRING : GromaTypes.enumType(enumId);
            } else if ("DEFINE".equals(typeRange)) {
                String typeId = refTypeIdOf(entity);
                element = typeId.isEmpty() ? GromaTypes.OBJECT : GromaTypes.entity(typeId);
            } else {
                element = GromaTypes.baseJavaType(CanvasJson.text(entity, "fieldType"));
            }
            if (!CanvasJson.flag(entity, "isCollection")) {
                return element;
            }
            if ("map".equals(CanvasJson.text(entity, "containerType"))) {
                return GromaTypes.map(GromaTypes.baseJavaType(CanvasJson.text(entity, "keyType")), element);
            }
            return GromaTypes.list(element);
        }

        String slotType(String entityId) {
            return slotType(entities.get(entityId));
        }

        String memberLabel(String memberId) {
            JsonNode entity = entities.get(memberId);
            return entity == null ? "" : CanvasJson.text(entity, "label");
        }

        // ------------------------------------------------------------------ 过程定义

        void buildProcessDefs() {
            Map<String, List<String>> groups = new TreeMap<>();
            for (String eid : entities.keySet()) {
                JsonNode entity = entities.get(eid);
                if (isBusinessProcess(entity)) {
                    groups.computeIfAbsent(defKeyOf(entity), k -> new ArrayList<>()).add(eid);
                }
            }
            for (Map.Entry<String, List<String>> group : groups.entrySet()) {
                processDefs.add(parseDef(group.getKey(), group.getValue()));
            }
        }

        /** 步长推导（GAP-08b）：全实体最小毫秒精度，无精度实体时回落默认步长 */
        void derivePlanStepMs() {
            derivedStepMs = CanvasJson.DEFAULT_STEP_MS;
            for (JsonNode entity : entities.values()) {
                Long acc = accuracyMillis(entity);
                if (acc != null && acc > 0 && acc < derivedStepMs) {
                    derivedStepMs = acc;
                }
            }
        }

        Long accuracyMillis(JsonNode entity) {
            JsonNode value = CanvasJson.field(entity, "timeAccuracyValue");
            if (value == null || value.isNull()) {
                return null;
            }
            double accuracy;
            try {
                accuracy = value.isNumber() ? value.doubleValue() : Double.parseDouble(value.asString().trim());
            } catch (RuntimeException ex) {
                return null;
            }
            if (accuracy <= 0.0D) {
                return null;
            }
            double factor = switch (CanvasJson.text(entity, "timeAccuracyUnit").toLowerCase(Locale.ROOT)) {
                case "ms", "毫秒" -> 1.0D;
                case "s", "秒" -> 1_000.0D;
                case "min", "分", "分钟" -> 60_000.0D;
                case "h", "时", "小时" -> 3_600_000.0D;
                case "d", "天", "日" -> 86_400_000.0D;
                default -> -1.0D;
            };
            return factor > 0.0D ? Math.max(1L, Math.round(accuracy * factor)) : null;
        }

        /**
         * 收割（1202-7）：画布默认占位名（类过程3 / 过程2 / 关联对象1 等）不作为过程 Java 名——
         * label 命中占位模式且 purpose 是有效业务词（data-a/scene-a 各 24 例实证：类过程3=增加元素）
         * 时回退取 purpose，杜绝 LeiGuoCheng3 式无意义类名。
         */
        String effectiveProcessLabel(JsonNode entity) {
            String label = CanvasJson.text(entity, "label");
            if (!CanvasJson.PLACEHOLDER_PROCESS_LABEL.matcher(label.trim()).matches()) {
                return label;
            }
            String purpose = CanvasJson.text(entity, "purpose").trim();
            if (!purpose.isEmpty() && !CanvasJson.PLACEHOLDER_PROCESS_LABEL.matcher(purpose).matches()) {
                return purpose;
            }
            return label;
        }

        ProcessDefIR parseDef(String key, List<String> entityIds) {
            JsonNode rep = entities.get(entityIds.get(0));
            String repId = CanvasJson.text(rep, "id");
            String rawOwner = CanvasJson.text(rep, "typeEntityId");
            String ownerKind = "INDEPENDENT-PROCESS".equals(CanvasJson.text(rep, "type")) ? "INDEPENDENT" : ownerKindOf(rawOwner);
            String ownerTypeId = "INDEPENDENT".equals(ownerKind) ? "" : rawOwner;
            JsonNode owner = entities.get(ownerTypeId);
            ViewCtx design = view(CanvasJson.text(rep, "designViewId"));
            ViewCtx define = view(CanvasJson.text(rep, "defineViewId"));
            DefCtx def = new DefCtx(key, ownerTypeId, design);

            List<PortIR> params = parseParams(define);
            for (PortIR port : params) {
                def.params.put(port.entityId(), port);
            }
            parseFlowNodes(def, design, params);
            GuardBundle guards = parseGuardsAndExceptions(def, repId, entityIds, define, design, topLevelGuardViews());
            List<ConditionRuleIR> starts = guards.starts();
            List<ConditionRuleIR> maintains = guards.maintains();
            List<ExceptionFlowIR> exceptions = guards.exceptions();

            String durationType = CanvasJson.text(rep, "timeParamType");
            if (durationType.isEmpty()) {
                durationType = "STEP";
            }
            return new ProcessDefIR(
                    key, repId, effectiveProcessLabel(rep), CanvasJson.text(rep, "description"), ownerKind, ownerTypeId,
                    owner == null ? "" : CanvasJson.text(owner, "label"),
                    isTimeRelated(rep), CanvasJson.flag(rep, "fromRealWorld"), CanvasJson.flag(rep, "async"),
                    (int) CanvasJson.longOf(rep, "singleton", 0L),
                    durationType.toUpperCase(Locale.ROOT), CanvasJson.doubleOf(rep, "timeNormal", 1.0D),
                    CanvasJson.text(rep, "timeUnit"), CanvasJson.nullableDouble(rep, "timeMin"), CanvasJson.nullableDouble(rep, "timeMax"),
                    CanvasJson.text(rep, "distribution"), CanvasJson.nullableDouble(rep, "distributionMin"), CanvasJson.nullableDouble(rep, "distributionMax"),
                    CanvasJson.nullableDouble(rep, "distributionAvg"), CanvasJson.nullableDouble(rep, "distributionSd"),
                    CanvasJson.nullableDouble(rep, "distributionParam"), accuracyMillis(rep),
                    CanvasJson.text(rep, "javaCode"), CanvasJson.text(rep, "designViewId"),
                    List.copyOf(params), List.copyOf(def.localVars), List.copyOf(def.nodes), List.copyOf(def.entries),
                    List.copyOf(starts), List.copyOf(maintains), List.copyOf(exceptions), CanvasJson.text(rep, "encode"));
        }

        /**
         * 收割补丁 C + R25/R26：解析过程定义视图与设计视图上的
         * R22 启动条件（condition）、R21 维持条件（agent）、R13/R15 源状态前置（in-change / in-out），
         * 以及 R25 超时（overtime-exception → pcd）/ R26 提前完成（undertime-exception → pca）异常边。
         * in-out 按说明书拆解语义：源状态作为启动前置（R13），目标状态记入规则描述（R14 后置由节点 PostIR 承载）。
         */
        record GuardBundle(
                List<ConditionRuleIR> starts,
                List<ConditionRuleIR> maintains,
                List<ExceptionFlowIR> exceptions
        ) {}

        /** 类型/场景级视图缓存（守卫扫描用；单次解析内只构建一次） */
        List<ViewCtx> topLevelGuardViewsCache;

        /** 全部 TYPE/SCENE 实体的 define/design 视图（过程调用点上的启动/维持条件可能挂在任意复合类型视图） */
        List<ViewCtx> topLevelGuardViews() {
            if (topLevelGuardViewsCache != null) {
                return topLevelGuardViewsCache;
            }
            List<ViewCtx> views = new ArrayList<>();
            for (String eid : entities.keySet()) {
                if (!"TYPE".equals(typeKind.get(eid)) && !sceneIds.contains(eid) && !"ASSOCIATION".equals(typeKind.get(eid))) {
                    continue;
                }
                JsonNode ent = entities.get(eid);
                for (String vid : List.of(CanvasJson.text(ent, "defineViewId"), CanvasJson.text(ent, "designViewId"))) {
                    ViewCtx v = view(vid);
                    if (v != null && !views.contains(v)) {
                        views.add(v);
                    }
                }
            }
            topLevelGuardViewsCache = List.copyOf(views);
            return views;
        }

        GuardBundle parseGuardsAndExceptions(DefCtx def, String repId, List<String> entityIds,
                                                     ViewCtx define, ViewCtx design, List<ViewCtx> ownerViews) {
            List<ConditionRuleIR> starts = new ArrayList<>();
            List<ConditionRuleIR> maintains = new ArrayList<>();
            List<ExceptionFlowIR> exceptions = new ArrayList<>();
            Map<String, Integer> pcByCell = new HashMap<>();
            for (NodeIR node : def.nodes) {
                pcByCell.put(node.cellId(), node.pc());
            }
            List<ViewCtx> guardViews = new ArrayList<>();
            if (define != null) {
                guardViews.add(define);
            }
            if (design != null) {
                guardViews.add(design);
            }
            // 收割（code3.html G6 语料实证）：R22 启动条件/R21 维持条件/R13 源状态前置挂在
            // 类型/场景设计视图的过程调用点上，且可以在任意复合类型视图（不限于过程直属属主——
            // 模型 1 实证三条积水条件分属 区域/区间与端点车站/区域与区域内车站 三个类型的视图）。
            // 按目标过程实体归组、逐 def 认领（targetsThisProcess 过滤），与过程自身视图去重。
            for (ViewCtx ownerView : topLevelGuardViews()) {
                if (ownerView != null && ownerView != define && ownerView != design) {
                    guardViews.add(ownerView);
                }
            }
            for (ViewCtx v : guardViews) {
                for (JsonNode edge : v.cells) {
                    if (!"LINK".equals(CanvasJson.text(edge, "type"))) {
                        continue;
                    }
                    String lt = linkType(edge);
                    boolean cond = "condition".equals(lt);
                    boolean agent = "agent".equals(lt);
                    boolean inChange = "in-change".equals(lt) || "in-out".equals(lt);
                    boolean overtime = "overtime-exception".equals(lt);
                    boolean undertime = "undertime-exception".equals(lt);
                    if (!cond && !agent && !inChange && !overtime && !undertime) {
                        continue;
                    }
                    JsonNode target = v.target(edge);
                    JsonNode source = v.source(edge);
                    if (target == null || source == null) {
                        continue;
                    }
                    String targetData = CanvasJson.text(target, "data");
                    // R13/R15 前锚点豁免（1030-1.html GAP-01 死代码互斥修复）：in-change/in-out 线
                    // 的 target 端为 STATE 图元时表达"过程启动即切换到该状态"，不指向本过程节点——
                    // 原 targetsThisProcess 过滤会在锚点提取之前把它 continue 掉，下方锚点分支成为
                    // 不可达死代码（v12 轮挂账确认，说明书 7.2"首次步进前切换"）
                    boolean anchorTarget = inChange && "STATE".equals(CanvasJson.text(target, "type"));
                    boolean targetsThisProcess = repId.equals(targetData) || entityIds.contains(targetData)
                            || pcByCell.containsKey(CanvasJson.text(target, "id"));
                    if (!targetsThisProcess && !anchorTarget) {
                        continue;
                    }
                    if (overtime || undertime) {
                        // 收割【修复 4】：连线位于设计视图两个子过程之间时，source=被监控耗时子过程、
                        // target=异常处理子过程；sourcePc=-1 表示过程级超时/提前监控
                        Integer srcPc = pcByCell.get(CanvasJson.text(source, "id"));
                        Integer dstPc = pcByCell.get(CanvasJson.text(target, "id"));
                        if (dstPc != null) {
                            // 过程级（sourcePc=-1）补偿目标须带过程定义键：顶层补偿 wiring
                            // （ModuleRuntimeEmitter）按 targetDefKey 注册 pcd/pca 触发监听；
                            // 空串会被消费侧跳过（rm-c4 运行期裁判实证的真缺口）
                            String compensationDefKey = srcPc != null && srcPc >= 0 ? ""
                                    : defKeyOf(entities.get(CanvasJson.text(target, "data")));
                            exceptions.add(new ExceptionFlowIR(
                                    overtime ? "OVERTIME_PCD" : "UNDERTIME_PCA",
                                    srcPc == null ? -1 : srcPc,
                                    dstPc, compensationDefKey));
                        }
                        continue;
                    }
                    JsonNode linkEntity = entities.get(CanvasJson.text(edge, "data"));
                    String stateLabel = "";
                    OperandIR op;
                    boolean fromTopLevel = v != define && v != design;
                    if ("STATE".equals(CanvasJson.text(source, "type"))) {
                        JsonNode stateEntity = entities.get(CanvasJson.text(source, "data"));
                        stateLabel = stateEntity == null ? CanvasJson.text(source, "label") : CanvasJson.text(stateEntity, "label");
                        String enumId = enumOfState.getOrDefault(CanvasJson.text(source, "data"), "");
                        if (fromTopLevel && !enumId.isEmpty()) {
                            // 类型级守卫：操作数必须从【目标过程宿主的成员链】直接构造（含主父类链），
                            // 不经视图 cell 解算——复合类型视图里的同枚举成员 cell 属于别的宿主，
                            // 拼到本过程宿主上是 ECJ 实证的错误宿主调用（getWaterloggingState on null）。
                            String hostMemberId = harvester.hostEnumMemberId(def.ownerTypeId, enumId);
                            if (hostMemberId.isEmpty()) {
                                warnings.add("[PRS-WARN-003] 类型级" + lt + "条件: " + CanvasJson.text(source, "label")
                                        + " -> " + CanvasJson.text(entities.getOrDefault(CanvasJson.text(target, "data"), target), "label")
                                        + " 源枚举成员不在宿主 " + def.ownerTypeId + " 成员链上，规则降级告警");
                                continue;
                            }
                            op = new MemberPathIR(new SelfIR(GromaTypes.entity(def.ownerTypeId)),
                                    List.of(hostMemberId), GromaTypes.enumType(enumId));
                        } else {
                            op = enumId.isEmpty() ? operandOf(def, v, source) : enumMemberOperand(def, v, enumId);
                        }
                    } else {
                        op = operandOf(def, v, source, edge);
                    }
                    String describe = lt + ":" + CanvasJson.text(source, "label");
                    // R13/R15 前锚点（code4.html M5 收割，说明书 7.2）：in-change/in-out 线的
                    // target 端为 STATE 图元时，过程启动（条件全过、首次步进前）把该成员切换到
                    // 目标状态（引擎 transitionTo → sx/sv/sa 事件链）。
                    // 锚点提取前移到 op 判空之前（GAP-01 修复的第二处）：PROCESS-->STATE 形态的
                    // 源端是过程图元，operandOf 可返回 null——若仍在判空之后提取，锚点规则会连同
                    // op 一起被丢弃
                    String anchorTargetState = "";
                    OperandIR anchorMember = null;
                    String anchorEnumTypeId = "";
                    if (inChange) {
                        JsonNode targetStateCell = v.cell(CanvasJson.text(target, "id"));
                        JsonNode targetStateEntity = entities.get(CanvasJson.text(target, "data"));
                        String targetEnumId = enumOfState.getOrDefault(CanvasJson.text(target, "data"), "");
                        if (targetStateEntity != null && "STATE".equals(CanvasJson.text(target, "type"))
                                && !targetEnumId.isEmpty()) {
                            anchorTargetState = CanvasJson.text(targetStateCell, "label").isEmpty()
                                    ? CanvasJson.text(targetStateEntity, "label") : CanvasJson.text(targetStateCell, "label");
                            anchorEnumTypeId = targetEnumId;
                            if (fromTopLevel && !targetEnumId.isEmpty()) {
                                String hostMemberId = harvester.hostEnumMemberId(def.ownerTypeId, targetEnumId);
                                if (!hostMemberId.isEmpty()) {
                                    anchorMember = new MemberPathIR(
                                            new SelfIR(GromaTypes.entity(def.ownerTypeId)),
                                            List.of(hostMemberId), GromaTypes.enumType(targetEnumId));
                                }
                            } else {
                                anchorMember = enumMemberOperand(def, v, targetEnumId);
                            }
                        }
                    }
                    if (op == null && anchorMember == null) {
                        continue;
                    }
                    if (op == null) {
                        // 锚点专属规则：源端（过程图元）无成员操作数可判定，判定侧退化为锚点成员自身
                        //（空条件恒过，出码侧只消费 anchor 三元组）
                        op = anchorMember;
                    }
                    ConditionRuleIR rule = new ConditionRuleIR(
                            op, stateLabel, conditionsOf(linkEntity), describe, expressionOf(linkEntity),
                            anchorTargetState, anchorMember, anchorEnumTypeId);
                    if (agent) {
                        // R21 维持条件只进运行期逐拍检查（checkMaintain → paa）。
                        // 修复：此前 agent 兼作 canStart 启动门槛——初始不满足时退化为 psf，
                        // "维持中断"路径永不可达（合成模型 RM-C1 运行期实证）。
                        maintains.add(rule);
                    } else {
                        starts.add(rule);
                    }
                }
            }
            return new GuardBundle(starts, maintains, exceptions);
        }

        /** 连线概率（rate/percentage 兼容：>1 视为百分数） */
        double probabilityOf(JsonNode edge, JsonNode linkEntity) {
            Double p = CanvasJson.nullableDouble(edge, "probability");
            if (p == null && linkEntity != null) {
                p = CanvasJson.nullableDouble(linkEntity, "probability");
            }
            if (p == null && linkEntity != null) {
                p = CanvasJson.nullableDouble(linkEntity, "rate");
            }
            if (p == null) {
                return 1.0D;
            }
            return p > 1.0001D ? p / 100.0D : Math.max(0.0D, p);
        }

        /** 互斥概率组（标准 10.4）：probabilityGroup / groupCode / mutexGroup 字段兼容 */
        String probabilityGroupOf(JsonNode edge, JsonNode linkEntity) {
            String g = CanvasJson.text(edge, "probabilityGroup");
            if (g.isEmpty() && linkEntity != null) {
                g = CanvasJson.text(linkEntity, "probabilityGroup");
            }
            if (g.isEmpty() && linkEntity != null) {
                g = CanvasJson.text(linkEntity, "groupCode");
            }
            if (g.isEmpty() && linkEntity != null) {
                g = CanvasJson.text(linkEntity, "mutexGroup");
            }
            return g;
        }

        /** 定义视图 → 形参契约 */
        List<PortIR> parseParams(ViewCtx define) {
            List<PortIR> params = new ArrayList<>();
            if (define == null) {
                return params;
            }
            List<JsonNode> relevanceCells = new ArrayList<>();
            for (JsonNode cell : define.cells) {
                if ("RELEVANCE-OBJECT".equals(CanvasJson.text(cell, "type")) && !CanvasJson.text(cell, "data").isEmpty()) {
                    relevanceCells.add(cell);
                }
            }
            relevanceCells.sort(CanvasJson.CELL_ORDER);
            Set<String> seen = new HashSet<>();
            for (JsonNode cell : relevanceCells) {
                String id = CanvasJson.text(cell, "data");
                if (!seen.add(id)) {
                    continue;
                }
                String direction = "LOCAL";
                boolean nonnull = false;
                boolean result = false;
                // 影响类连线的方向固定为“关联对象 → 过程.端口”，因此看关联对象的出向连线判断输入、入向连线判断输出
                for (JsonNode edge : define.outgoing(CanvasJson.text(cell, "id"))) {
                    if (!isProcessCell(define.target(edge))) {
                        continue;
                    }
                    switch (linkType(edge)) {
                        case "in-influence-nonnull", "in-influence" -> {
                            direction = "IN";
                            nonnull = true;
                        }
                        case "in-influence-nullable" -> direction = "IN";
                        case "in-out-influence-nonnull", "in-out-influence" -> {
                            direction = "IN_OUT";
                            nonnull = true;
                        }
                        case "in-out-influence-nullable" -> direction = "IN_OUT";
                        case "agent", "condition", "consumption" -> {
                            direction = "IN";
                            nonnull = true;
                        }
                        default -> {
                            // 其余连线不改变方向
                        }
                    }
                }
                for (JsonNode edge : define.incoming(CanvasJson.text(cell, "id"))) {
                    if (!isProcessCell(define.source(edge))) {
                        continue;
                    }
                    String linkType = linkType(edge);
                    if ("result".equals(linkType)) {
                        direction = "OUT";
                        result = true;
                    } else if ("out-influence".equals(linkType)) {
                        direction = "OUT";
                    }
                }
                params.add(new PortIR(id, CanvasJson.text(entities.get(id), "label"), direction, nonnull, result, slotType(id)));
            }
            return params;
        }

        // ------------------------------------------------------------------ 设计视图 → 数据流节点

        /**
         * 过程定义解析上下文
         */
        final class DefCtx {
            final String defKey;
            final String ownerTypeId;
            final ViewCtx design;
            final Map<String, PortIR> params = new HashMap<>();
            final Map<String, OperandIR> operands = new HashMap<>();
            final LinkedHashSet<String> localIds = new LinkedHashSet<>();
            final List<LocalVarIR> localVars = new ArrayList<>();
            final List<NodeIR> nodes = new ArrayList<>();
            final List<Integer> entries = new ArrayList<>();
            final Set<String> warned = new HashSet<>();

            DefCtx(String defKey, String ownerTypeId, ViewCtx design) {
                this.defKey = defKey;
                this.ownerTypeId = ownerTypeId;
                this.design = design;
            }

            void warn(String message) {
                if (warned.add(defKey + "|" + message)) {
                    warnings.add("[" + defKey + "] " + message);
                }
            }
        }

        /** 节点原始信息（排序前） */
        final class NodeRaw {
            final JsonNode cell;
            final JsonNode entity;
            final String cellId;
            boolean tool;
            String toolKey = "";
            String calleeDefKey = "";
            boolean calleeTimeConsuming;
            boolean slow;
            boolean firstStart;
            boolean lastEnd;
            OperandIR host;
            final List<ArgBindingIR> inputs = new ArrayList<>();
            final List<ArgBindingIR> writes = new ArrayList<>();
            final List<JsonNode> nextEdges = new ArrayList<>();
            final List<PostIR> postActions = new ArrayList<>();
            String resultJavaType = "";

            NodeRaw(JsonNode cell, JsonNode entity) {
                this.cell = cell;
                this.entity = entity;
                this.cellId = CanvasJson.text(cell, "id");
            }
        }

        List<JsonNode> portsOf(JsonNode cell) {
            List<JsonNode> ports = new ArrayList<>();
            JsonNode items = CanvasJson.field(CanvasJson.field(cell, "ports"), "items");
            if (items != null && items.isArray()) {
                for (JsonNode port : items) {
                    ports.add(port);
                }
            }
            return ports;
        }

        JsonNode portArgs(JsonNode port) {
            return CanvasJson.field(port, "args");
        }

        String portName(JsonNode args) {
            String other = CanvasJson.text(args, "otherData");
            String name = other.isEmpty() ? "" : CanvasJson.text(entities.get(other), "label");
            if (name.isEmpty()) {
                name = CanvasJson.text(args, "text");
            }
            return name;
        }

        static String portDirection(JsonNode args) {
            String type = CanvasJson.text(args, "type");
            if (type.startsWith("in-out")) {
                return "IN_OUT";
            }
            if (type.startsWith("in-")) {
                return "IN";
            }
            if (type.startsWith("out-")) {
                return "OUT";
            }
            return "";
        }

        boolean isProcessCell(JsonNode cell) {
            return cell != null && CanvasJson.PROCESS_CELL_TYPES.contains(CanvasJson.text(cell, "type"));
        }

        List<JsonNode> fixedIntoPort(ViewCtx view, String cellId, String portId) {
            List<JsonNode> out = new ArrayList<>();
            for (JsonNode edge : view.incoming(cellId)) {
                if ("fixed".equals(linkType(edge)) && portId.equals(CanvasJson.text(edge.path("target"), "port"))) {
                    out.add(edge);
                }
            }
            return out;
        }

        /** 正向输出锚点线：源=本过程指定端口 → 目标=形参/成员图元（1203-1 断流1 新语料形态） */
        List<JsonNode> fixedFromPort(ViewCtx view, String cellId, String portId) {
            List<JsonNode> out = new ArrayList<>();
            for (JsonNode edge : view.outgoing(cellId)) {
                if ("fixed".equals(linkType(edge)) && portId.equals(CanvasJson.text(edge.path("source"), "port"))) {
                    out.add(edge);
                }
            }
            return out;
        }

        void parseFlowNodes(DefCtx def, ViewCtx view, List<PortIR> params) {
            if (view == null) {
                return;
            }
            List<JsonNode> procCells = new ArrayList<>();
            for (JsonNode cell : view.cells) {
                if (isProcessCell(cell) && entities.containsKey(CanvasJson.text(cell, "data"))) {
                    procCells.add(cell);
                }
            }
            procCells.sort(CanvasJson.CELL_ORDER);
            Map<String, NodeRaw> raws = new LinkedHashMap<>();
            Map<String, Integer> visualOrder = new HashMap<>();
            for (int i = 0; i < procCells.size(); i++) {
                JsonNode cell = procCells.get(i);
                visualOrder.put(CanvasJson.text(cell, "id"), i);
                raws.put(CanvasJson.text(cell, "id"), readNode(def, view, cell));
            }
            if (raws.isEmpty()) {
                def.warn("设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=" + view.viewId);
            }

            // 3. 控制流：全部调用线
            for (JsonNode cell : view.cells) {
                if (!"LINK".equals(CanvasJson.text(cell, "type"))) {
                    continue;
                }
                String linkType = linkType(cell);
                NodeRaw from = raws.get(CanvasJson.text(cell.path("source"), "cell"));
                if (from == null) {
                    continue;
                }
                if ("invocation".equals(linkType) || "invocation-self".equals(linkType)) {
                    if (raws.containsKey(CanvasJson.text(cell.path("target"), "cell"))) {
                        from.nextEdges.add(cell);
                    }
                }
            }

            // 4. 类型推断（工具输出类型沿数据流传播，迭代到稳定）
            for (int round = 0; round < 8; round++) {
                boolean changed = false;
                for (NodeRaw raw : raws.values()) {
                    String next = raw.tool ? inferToolResult(def, raw, raws) : "";
                    if (!next.equals(raw.resultJavaType)) {
                        raw.resultJavaType = next;
                        changed = true;
                    }
                }
                if (!changed) {
                    break;
                }
            }

            // 5. 排序与编号：从入口沿调用线广度优先，其余按画布位置追加
            List<NodeRaw> ordered = orderNodes(view, raws, visualOrder);
            Map<String, Integer> pcOf = new HashMap<>();
            for (int i = 0; i < ordered.size(); i++) {
                pcOf.put(ordered.get(i).cellId, i);
            }
            for (NodeRaw raw : ordered) {
                List<NextIR> nexts = new ArrayList<>();
                raw.nextEdges.sort(Comparator.comparingInt(e -> visualOrder.getOrDefault(CanvasJson.text(e.path("target"), "cell"), Integer.MAX_VALUE)));
                for (JsonNode edge : raw.nextEdges) {
                    String targetCell = CanvasJson.text(edge.path("target"), "cell");
                    Integer targetPc = pcOf.get(targetCell);
                    if (targetPc == null) {
                        continue;
                    }
                    String sourcePort = CanvasJson.text(edge.path("source"), "port");
                    JsonNode linkEntity = entities.get(CanvasJson.text(edge, "data"));
                    boolean conditional = !sourcePort.isEmpty();
                    // 连线延迟（存量语义：线上 delayType=STEP N 拍 / FIXED 秒 → 延迟 N 步后激活后继）
                    long delayTicks = 0L;
                    String delayType = CanvasJson.text(edge, "delayType");
                    double delayValue = CanvasJson.doubleOf(edge, "delayValue", 0.0D);
                    if ("STEP".equalsIgnoreCase(delayType) && delayValue > 0) {
                        delayTicks = Math.max(1L, StrictMath.round(delayValue));
                    } else if ("FIXED".equalsIgnoreCase(delayType) && delayValue > 0) {
                        delayTicks = Math.max(1L, StrictMath.round(delayValue * 1000.0D / derivedStepMs));
                    }
                    NextIR next = new NextIR(
                            targetPc, conditional, conditional ? portName(portArgs(portOfId(raw.cell, sourcePort))) : "",
                            conditionsOf(linkEntity), expressionOf(linkEntity), CanvasJson.text(edge, "event"), delayTicks,
                            probabilityOf(edge, linkEntity), probabilityGroupOf(edge, linkEntity));
                    // 去重：同一条连线只登记一次
                    if (!nexts.contains(next)) {
                        nexts.add(next);
                    }
                }
                // 上游节点输出槽位的类型此刻已推断完成，回填到操作数上
                Function<OperandIR, OperandIR> resolve = op -> retargetOutput(op, raws);
                NodeIR node = new NodeIR(
                        pcOf.get(raw.cellId), raw.cellId, CanvasJson.text(raw.entity, "id"), CanvasJson.text(raw.entity, "label"),
                        raw.tool ? "TOOL" : "CALL", raw.toolKey, raw.calleeDefKey, raw.calleeTimeConsuming, raw.slow,
                        raw.firstStart, raw.lastEnd, raw.host == null ? null : resolve.apply(raw.host),
                        retarget(raw.inputs, resolve), retarget(raw.writes, resolve), raw.resultJavaType,
                        List.copyOf(nexts), retargetPosts(raw.postActions, resolve),
                        CanvasJson.doubleOf(raw.cell, "x", 0.0D), CanvasJson.doubleOf(raw.cell, "y", 0.0D));
                def.nodes.add(node);
                if (raw.firstStart) {
                    def.entries.add(node.pc());
                }
            }
            // 入口兜底：没有 firstStart 时取没有入向调用线的节点
            if (def.entries.isEmpty() && !def.nodes.isEmpty()) {
                Set<Integer> targeted = new HashSet<>();
                for (NodeIR node : def.nodes) {
                    for (NextIR next : node.nexts()) {
                        targeted.add(next.targetPc());
                    }
                }
                for (NodeIR node : def.nodes) {
                    if (!targeted.contains(node.pc())) {
                        def.entries.add(node.pc());
                    }
                }
                if (def.entries.isEmpty()) {
                    def.entries.add(def.nodes.get(0).pc());
                }
            }
            diagnoseClockReads(def, raws);
        }

        // ------------------------------------------------------------------ T1.1 编译期诊断

        /**
         * 同拍双读仿真时间的诊断（只告警，不改语义）：
         * 1) “减”的两个输入都直接读 仿真时间.持续运行时长 —— 按拍量化语义下同拍读数相同，差值恒为 0；
         * 2) “减”位于回边循环内，且两个输入的写入源都能追溯到仿真时钟 —— 循环每圈把两个输入
         *    重刷为同一量化时刻，差值恒为 0（典型：开始时刻在循环体内赋值）。
         * 修正途径：改用 ΔT（CUR-PROCESS-TIME 图元，编译为步长秒数），或把起始量的赋值移出循环。
         */
        void diagnoseClockReads(DefCtx def, Map<String, NodeRaw> raws) {
            Map<String, List<String>> succ = new HashMap<>();
            for (NodeRaw raw : raws.values()) {
                List<String> out = new ArrayList<>();
                for (JsonNode edge : raw.nextEdges) {
                    String target = CanvasJson.text(edge.path("target"), "cell");
                    if (raws.containsKey(target)) {
                        out.add(target);
                    }
                }
                succ.put(raw.cellId, out);
            }
            Set<String> cycle = new LinkedHashSet<>();
            Map<String, Integer> state = new HashMap<>();
            for (String id : raws.keySet()) {
                if (!state.containsKey(id)) {
                    collectCycleNodes(id, succ, state, new ArrayList<>(), cycle);
                }
            }
            for (NodeRaw raw : raws.values()) {
                if (!"arithmetic.minus".equals(raw.toolKey) || raw.inputs.size() < 2) {
                    continue;
                }
                if (raw.inputs.stream().allMatch(b -> b.operand() instanceof BuiltinIR builtin
                        && "SIM_ELAPSED_SECONDS".equals(builtin.key()))) {
                    def.warn("节点 " + raw.cellId + "（减）的两个输入都是仿真时间.持续运行时长：同拍量化读取差值恒为 0，"
                            + "请改用 ΔT（CUR-PROCESS-TIME 图元，编译为步长秒数）或调整画布");
                    continue;
                }
                if (!cycle.contains(raw.cellId)) {
                    continue;
                }
                boolean allClockFed = raw.inputs.stream()
                        .allMatch(b -> clockFed(b.operand(), raws, 0, new HashSet<>()));
                if (allClockFed) {
                    def.warn("节点 " + raw.cellId + "（减）位于回边循环内，且两个输入在循环体内每圈都重新赋值为当前量化时刻："
                            + "差值恒为 0；请把起始量的赋值移出循环，或改用 ΔT（CUR-PROCESS-TIME 图元）");
                }
            }
        }

        /** DFS 找回边，把回边覆盖的环上节点记入 cycle */
        void collectCycleNodes(String id, Map<String, List<String>> succ, Map<String, Integer> state,
                List<String> path, Set<String> cycle) {
            state.put(id, 1);
            path.add(id);
            for (String next : succ.getOrDefault(id, List.of())) {
                Integer st = state.get(next);
                if (st == null) {
                    collectCycleNodes(next, succ, state, path, cycle);
                } else if (st == 1) {
                    boolean inCycle = false;
                    for (String node : path) {
                        if (node.equals(next)) {
                            inCycle = true;
                        }
                        if (inCycle) {
                            cycle.add(node);
                        }
                    }
                }
            }
            path.remove(path.size() - 1);
            state.put(id, 2);
        }

        /** 操作数的取值链能否追溯到仿真时钟（赋值传递、局部量/成员的写入节点递归，深度与访问集防环） */
        boolean clockFed(OperandIR operand, Map<String, NodeRaw> raws, int depth, Set<String> visiting) {
            if (operand == null || depth > 6) {
                return false;
            }
            if (operand instanceof BuiltinIR builtin && "SIM_ELAPSED_SECONDS".equals(builtin.key())) {
                return true;
            }
            if (operand instanceof NodeOutputIR output) {
                NodeRaw source = raws.get(output.cellId());
                if (source == null || !visiting.add(source.cellId)) {
                    return false;
                }
                try {
                    for (ArgBindingIR binding : source.inputs) {
                        if (clockFed(binding.operand(), raws, depth + 1, visiting)) {
                            return true;
                        }
                    }
                } finally {
                    visiting.remove(source.cellId);
                }
                return false;
            }
            String entityId = operandEntityId(operand);
            if (entityId == null || entityId.isEmpty() || !visiting.add("member:" + entityId)) {
                return false;
            }
            try {
                for (NodeRaw raw : raws.values()) {
                    for (ArgBindingIR binding : raw.writes) {
                        if (!entityId.equals(operandEntityId(binding.operand()))) {
                            continue;
                        }
                        for (ArgBindingIR input : raw.inputs) {
                            if (clockFed(input.operand(), raws, depth + 1, visiting)) {
                                return true;
                            }
                        }
                    }
                }
            } finally {
                visiting.remove("member:" + entityId);
            }
            return false;
        }

        /** 操作数对应的实体 id（成员路径取最后一段） */
        String operandEntityId(OperandIR operand) {
            if (operand instanceof MemberPathIR path) {
                return path.memberIds().isEmpty() ? "" : path.memberIds().get(path.memberIds().size() - 1);
            }
            if (operand instanceof LocalIR local) {
                return local.entityId();
            }
            if (operand instanceof ParamIR param) {
                return param.entityId();
            }
            if (operand instanceof NamedInstanceIR named) {
                return named.instanceId();
            }
            if (operand instanceof ConstIR constant) {
                return constant.entityId();
            }
            return "";
        }

        JsonNode portOfId(JsonNode cell, String portId) {
            for (JsonNode port : portsOf(cell)) {
                if (portId.equals(CanvasJson.text(port, "id"))) {
                    return port;
                }
            }
            return null;
        }

        /** 单个过程图元 → 节点原始信息 */
        NodeRaw readNode(DefCtx def, ViewCtx view, JsonNode cell) {
            JsonNode entity = entities.get(CanvasJson.text(cell, "data"));
            NodeRaw raw = new NodeRaw(cell, entity);
            raw.tool = isToolProcess(entity);
            raw.toolKey = raw.tool ? CanvasJson.text(entity, "innerClass") + "." + CanvasJson.text(entity, "innerType") : "";
            if (!raw.tool) {
                raw.calleeDefKey = defKeyOf(entity);
                String cellTime = CanvasJson.text(cell, "timeRelated");
                raw.calleeTimeConsuming = cellTime.isEmpty() ? isTimeRelated(entity) : "RELATED".equalsIgnoreCase(cellTime);
            } else {
                raw.slow = isTimeRelated(cell);
            }
            raw.firstStart = CanvasJson.flag(cell, "firstStart");
            raw.lastEnd = CanvasJson.flag(cell, "lastEnd");

            // 组成线：CALL 节点的宿主对象 / 集合类工具操作的集合
            for (JsonNode edge : view.incoming(raw.cellId)) {
                if ("composition".equals(linkType(edge))) {
                    raw.host = operandOf(def, view, view.source(edge));
                    break;
                }
            }

            List<JsonNode> ports = portsOf(cell);
            int portIndex = 0;
            for (JsonNode port : ports) {
                String portId = CanvasJson.text(port, "id");
                JsonNode args = portArgs(port);
                String direction = portDirection(args);
                if (direction.isEmpty()) {
                    direction = "IN";
                }
                String argName = portName(args);
                if (argName.isEmpty() || CanvasJson.ARG_NAME_BLOCKLIST.contains(argName)) {
                    // 收割（1203-1 病灶4）：关联对象未随包导出时 portName 回退到画布装饰文案
                    // （"非空输入影响" 等），双入参同名互相覆盖——按端口声明序回退 a/b/c...
                    argName = portIndex < 26 ? String.valueOf((char) ('a' + portIndex)) : "p" + portIndex;
                }
                portIndex++;
                // 锚点线永远指向被馈入的端口：来源是成员 = 读取或写出；来源是另一节点的输出端口 = 取上游结果
                List<JsonNode> into = fixedIntoPort(view, raw.cellId, portId);
                sortBySourcePosition(view, into);
                for (JsonNode edge : into) {
                    JsonNode source = view.source(edge);
                    OperandIR operand = operandOf(def, view, source, edge);
                    if (isProcessCell(source)) {
                        if ("OUT".equals(direction)) {
                            def.warn("输出端口 " + argName + " 被另一个节点的输出端口馈入，按输入处理");
                        }
                        raw.inputs.add(new ArgBindingIR(argName, operand));
                        continue;
                    }
                    if ("OUT".equals(direction)) {
                        raw.writes.add(new ArgBindingIR(argName, operand));
                        continue;
                    }
                    raw.inputs.add(new ArgBindingIR(argName, operand));
                    if ("IN_OUT".equals(direction)) {
                        raw.writes.add(new ArgBindingIR(argName, operand));
                    }
                }
                // 收割（1203-1 断流1）：正向输出锚点线（源=本过程输出端口 → 目标=形参/成员图元）——
                // 2-b 计算器语料四则运算 100% 采用正向连线，旧实现只扫入向 fixedIntoPort，
                // raw.writes 全空导致运算结果被静默丢弃（算出即扔，返回恒 0）
                for (JsonNode edge : fixedFromPort(view, raw.cellId, portId)) {
                    JsonNode targetCell = view.target(edge);
                    if (targetCell == null || isProcessCell(targetCell)) {
                        continue;
                    }
                    raw.writes.add(new ArgBindingIR(argName, operandOf(def, view, targetCell)));
                }
            }
            // 无端口定义的过程图元：入向锚点线按唯一隐式双向参数处理
            if (ports.isEmpty()) {
                List<JsonNode> implicit = new ArrayList<>();
                for (JsonNode edge : view.incoming(raw.cellId)) {
                    if ("fixed".equals(linkType(edge))) {
                        implicit.add(edge);
                    }
                }
                sortBySourcePosition(view, implicit);
                for (JsonNode edge : implicit) {
                    OperandIR operand = operandOf(def, view, view.source(edge), edge);
                    raw.inputs.add(new ArgBindingIR("a", operand));
                    raw.writes.add(new ArgBindingIR("a", operand));
                }
            }
            readPostActions(def, view, raw);
            return raw;
        }

        /**
         * 节点成功后的后置动作：out-change 状态转换、result 生成、consumption 消耗。
         * 过程设计视图里的子过程调用点与类型 / 场景设计视图里的顶层调用点共用这一规则。
         */
        void readPostActions(DefCtx def, ViewCtx view, NodeRaw raw) {
            raw.postActions.addAll(collectPostActions(def, view, raw.cellId));
        }

        List<PostIR> collectPostActions(DefCtx def, ViewCtx view, String cellId) {
            List<PostIR> posts = new ArrayList<>();
            List<JsonNode> postEdges = new ArrayList<>();
            for (JsonNode edge : view.outgoing(cellId)) {
                String linkType = linkType(edge);
                // 收割【修复 3】：R15 in-out 拆解语义——源状态前置进 canStart（parseGuards），
                // 目标状态后置转换在此与 out-change 同路承载
                if ("out-change".equals(linkType) || "in-out".equals(linkType) || "result".equals(linkType)
                        || "consumption".equals(linkType)) {
                    postEdges.add(edge);
                }
            }
            sortByTargetPosition(view, postEdges);
            for (JsonNode edge : postEdges) {
                JsonNode linkEntity = entities.get(CanvasJson.text(edge, "data"));
                JsonNode target = view.target(edge);
                if (target == null || isProcessCell(target)) {
                    continue;
                }
                String linkType = linkType(edge);
                if ("out-change".equals(linkType) || "in-out".equals(linkType)) {
                    JsonNode stateEntity = entities.get(CanvasJson.text(target, "data"));
                    String enumId = enumOfState.getOrDefault(CanvasJson.text(target, "data"), "");
                    OperandIR member = enumMemberOperand(def, view, enumId);
                    if (member == null) {
                        def.warn("输出转换找不到枚举类型 " + memberLabel(enumId) + " 的成员，已忽略");
                        continue;
                    }
                    posts.add(new PostIR("OUT_CHANGE", member, CanvasJson.text(stateEntity, "label"), enumId, null,
                            probabilityOf(edge, linkEntity), probabilityGroupOf(edge, linkEntity)));
                } else if ("result".equals(linkType)) {
                    posts.add(new PostIR("RESULT", operandOf(def, view, target), "", "", null,
                            probabilityOf(edge, linkEntity), probabilityGroupOf(edge, linkEntity)));
                } else {
                    posts.add(new PostIR("CONSUME", operandOf(def, view, target), "", "", null,
                            probabilityOf(edge, linkEntity), probabilityGroupOf(edge, linkEntity)));
                }
            }
            // 收割（1203-1 断流3）：消耗关系的画布方向是 对象 → 过程（标准图 78，3-b 语料 100% 入向形态）——
            // 旧实现只扫 outgoing（过程 → 对象）把全部入向消耗后置动作漏掉
            for (JsonNode edge : view.incoming(cellId)) {
                if (!"consumption".equals(linkType(edge))) {
                    continue;
                }
                JsonNode source = view.source(edge);
                if (source == null || isProcessCell(source)) {
                    continue;
                }
                JsonNode linkEntity = entities.get(CanvasJson.text(edge, "data"));
                posts.add(new PostIR("CONSUME", operandOf(def, view, source), "", "", null,
                        probabilityOf(edge, linkEntity), probabilityGroupOf(edge, linkEntity)));
            }
            return posts;
        }

        /** 视图里属于指定枚举类型的成员单元格 → 操作数（直接成员优先） */
        OperandIR enumMemberOperand(DefCtx def, ViewCtx view, String enumId) {
            if (enumId == null) {
                return null;
            }
            List<JsonNode> candidates = new ArrayList<>();
            for (JsonNode cell : view.cells) {
                JsonNode entity = entities.get(CanvasJson.text(cell, "data"));
                if (entity == null || !"ENUM".equals(CanvasJson.text(entity, "typeRange"))) {
                    continue;
                }
                if (enumId.equals(refTypeIdOf(entity))) {
                    candidates.add(cell);
                }
            }
            candidates.sort(CanvasJson.CELL_ORDER);
            JsonNode chosen = null;
            for (JsonNode cell : candidates) {
                if (pathSourceOf(view, CanvasJson.text(cell, "id")).isEmpty()) {
                    chosen = cell;
                    break;
                }
            }
            if (chosen == null && !candidates.isEmpty()) {
                chosen = candidates.get(0);
                def.warn("输出转换的目标枚举成员不唯一，按画布位置取第一个");
            }
            return chosen == null ? null : operandOf(def, view, chosen);
        }

        // ------------------------------------------------------------------ 操作数解析

        /** 指向该成员单元格的路径线（属性 / 组成），来源不是过程图元 */
        List<JsonNode> pathSourcesOf(ViewCtx view, String cellId) {
            List<JsonNode> sources = new ArrayList<>();
            for (JsonNode edge : view.incoming(cellId)) {
                String linkType = linkType(edge);
                if (("exhibition".equals(linkType) || "composition".equals(linkType))
                        && !isProcessCell(view.source(edge))) {
                    sources.add(edge);
                }
            }
            return sources;
        }

        String pathSourceOf(ViewCtx view, String cellId) {
            List<JsonNode> sources = pathSourcesOf(view, cellId);
            if (sources.isEmpty()) {
                return "";
            }
            sortBySourcePosition(view, sources);
            return CanvasJson.text(sources.get(0).path("source"), "cell");
        }

        void sortBySourcePosition(ViewCtx view, List<JsonNode> edges) {
            edges.sort(Comparator.comparingDouble((JsonNode e) -> posY(view.source(e)))
                    .thenComparingDouble(e -> posX(view.source(e)))
                    .thenComparing(e -> CanvasJson.text(e, "id")));
        }

        void sortByTargetPosition(ViewCtx view, List<JsonNode> edges) {
            edges.sort(Comparator.comparingDouble((JsonNode e) -> posY(view.target(e)))
                    .thenComparingDouble(e -> posX(view.target(e)))
                    .thenComparing(e -> CanvasJson.text(e, "id")));
        }

        double posX(JsonNode cell) {
            return cell == null ? 0.0D : CanvasJson.doubleOf(cell, "x", 0.0D);
        }

        double posY(JsonNode cell) {
            return cell == null ? 0.0D : CanvasJson.doubleOf(cell, "y", 0.0D);
        }

        static double positionOf(JsonNode cell) {
            return (cell == null ? 0.0D : CanvasJson.doubleOf(cell, "y", 0.0D)) * 100_000.0D
                    + (cell == null ? 0.0D : CanvasJson.doubleOf(cell, "x", 0.0D));
        }

        String entityTypePlaceholder(String typeId) {
            return (typeId == null || typeId.isEmpty()) ? GromaTypes.OBJECT : GromaTypes.entity(typeId);
        }

        /**
         * 单元格 → 操作数。edge 非空且单元格是带输出端口的过程图元时，取该节点端口的输出槽位
         */
        OperandIR operandOf(DefCtx def, ViewCtx view, JsonNode cell) {
            return operandOf(def, view, cell, null);
        }

        OperandIR operandOf(DefCtx def, ViewCtx view, JsonNode cell, JsonNode edge) {
            if (cell == null) {
                return new ConstIR("", "null", GromaTypes.OBJECT, "<缺失>");
            }
            String cellId = CanvasJson.text(cell, "id");
            if (isProcessCell(cell)) {
                String portId = edge == null ? "" : CanvasJson.text(edge.path("source"), "port");
                JsonNode port = portId.isEmpty() ? null : portOfId(cell, portId);
                String argName = port == null ? "" : portName(portArgs(port));
                String cacheKey = cellId + "#" + argName;
                OperandIR cachedOutput = def.operands.get(cacheKey);
                if (cachedOutput == null) {
                    cachedOutput = new NodeOutputIR(cellId, argName, GromaTypes.OBJECT);
                    def.operands.put(cacheKey, cachedOutput);
                }
                return cachedOutput;
            }
            OperandIR cached = def.operands.get(cellId);
            if (cached != null) {
                return cached;
            }
            OperandIR operand = resolveOperand(def, view, cell);
            def.operands.put(cellId, operand);
            return operand;
        }

        OperandIR resolveOperand(DefCtx def, ViewCtx view, JsonNode cell) {
            String cellId = CanvasJson.text(cell, "id");
            String type = CanvasJson.text(cell, "type");
            String entityId = CanvasJson.text(cell, "data");
            JsonNode entity = entities.get(entityId);
            String label = entity == null ? CanvasJson.text(cell, "label") : CanvasJson.text(entity, "label");

            // 内置对象根
            switch (type) {
                case "CUR-RUN-TIME":
                    return new BuiltinIR("SIM", null, GromaTypes.OBJECT);
                case "CUR-OBJECT":
                case "THING-OBJECT":
                    return new SelfIR(entityTypePlaceholder(def.ownerTypeId));
                case "CUR-PROCESS-TIME":
                    // 存量语义（initials/Helper 把该图元解析为 DELTA_T 变量，runtime/ProcessInfo.runProcess
                    // 每次运行刷新为距上次运行的秒数）：过程每拍至多推进一圈，ΔT 恒等于步长秒数
                    return new BuiltinIR("SIM_STEP_SECONDS", null, GromaTypes.DOUBLE);
                case "ACTUAL-RUN-TIME":
                    return new BuiltinIR("ACTUAL_RUN_SECONDS", null, GromaTypes.DOUBLE);
                case "USER-INFO":
                    return new BuiltinIR("USER", null, GromaTypes.OBJECT);
                case "RUN-PARAM":
                    return new BuiltinIR("RUN_PARAM", null, GromaTypes.OBJECT);
                default:
                    break;
            }

            // 路径成员：目标车站 → 位置 → 经度
            String pathSource = pathSourceOf(view, cellId);
            if (!pathSource.isEmpty()) {
                OperandIR root = operandOf(def, view, view.cell(pathSource));
                return memberStep(def, root, entity, label);
            }

            switch (type) {
                case "INSTANCE": {
                    String typeId = CanvasJson.text(entity, "instanceTypeEntityId");
                    if (typeId.isEmpty()) {
                        typeId = CanvasJson.text(entity, "typeEntityId");
                    }
                    String placeholder = entityTypePlaceholder(typeId);
                    if (CanvasJson.flag(entity, "isCollection")) {
                        placeholder = "map".equals(CanvasJson.text(entity, "containerType"))
                                ? GromaTypes.map(GromaTypes.baseJavaType(CanvasJson.text(entity, "keyType")), placeholder)
                                : GromaTypes.list(placeholder);
                    }
                    return new NamedInstanceIR(entityId, typeId, placeholder);
                }
                case "CONSTANT": {
                    String displayName = label;
                    if (CanvasJson.text(entity, "alias").length() > 0 && label.startsWith("定值")) {
                        displayName = CanvasJson.text(entity, "alias");
                    }
                    return new ConstIR(entityId, CanvasJson.text(entity, "defaultValue"), slotType(entity), displayName);
                }
                case "STATE": {
                    String enumId = enumOfState.getOrDefault(entityId, "");
                    return new ConstIR(entityId, label,
                            enumId.isEmpty() ? GromaTypes.STRING : GromaTypes.enumType(enumId), label);
                }
                case "NOTE": {
                    String text = CanvasJson.text(entity, "description");
                    return new ConstIR(entityId, text.isEmpty() ? label : text, GromaTypes.STRING, label);
                }
                default:
                    break;
            }

            if (entity == null) {
                def.warn("单元格 " + cellId + " 引用的实体不存在: " + entityId);
                return new ConstIR(entityId, "null", GromaTypes.OBJECT, label);
            }

            // 根成员：形参 / 局部量 / 宿主自身的成员
            PortIR param = def.params.get(entityId);
            if (param != null && !"LOCAL".equals(param.direction())) {
                return new ParamIR(entityId, label, param.javaType());
            }
            String entityKind = CanvasJson.text(entity, "type");
            boolean variableLike = "TEMPLATE-MEMBER".equals(entityKind) || "RELEVANCE-OBJECT".equals(entityKind)
                    || (param != null);
            if (variableLike) {
                return declareLocal(def, entity);
            }
            if ("ATTRIBUTE-MEMBER".equals(entityKind) || "COMPOSE-MEMBER".equals(entityKind)
                    || "SETTING-MEMBER".equals(entityKind)) {
                String owner = memberOwner.get(entityId);
                if (owner != null && owner.equals(def.ownerTypeId)) {
                    return new MemberPathIR(new SelfIR(entityTypePlaceholder(def.ownerTypeId)), List.of(entityId),
                            slotType(entityId));
                }
                // 成员不属于过程宿主：若恰有一个形参/局部量的类型拥有该成员，则从它出发（画布上省略了起点）
                List<OperandIR> owners = new ArrayList<>();
                for (JsonNode cell2 : view.cells) {
                    JsonNode e2 = entities.get(CanvasJson.text(cell2, "data"));
                    if (e2 == null || CanvasJson.text(cell2, "id").equals(cellId)) {
                        continue;
                    }
                    String candidateType = GromaTypes.entityIdOf(slotType(e2));
                    if (candidateType != null && candidateType.equals(owner) && pathSourceOf(view, CanvasJson.text(cell2, "id")).isEmpty()) {
                        owners.add(operandOf(def, view, cell2));
                    }
                }
                if (owners.size() == 1) {
                    return new MemberPathIR(owners.get(0), List.of(entityId), slotType(entityId));
                }
                def.warn("成员“" + label + "”不属于过程宿主类型，且无法确定归属，按宿主成员处理");
                return new MemberPathIR(new SelfIR(entityTypePlaceholder(def.ownerTypeId)), List.of(entityId),
                        slotType(entityId));
            }
            def.warn("单元格 " + cellId + "（" + type + " " + label + "）不是可解析的操作数，按空值处理");
            return new ConstIR(entityId, "null", GromaTypes.OBJECT, label);
        }

        /** 路径上的一步：内置对象的成员、集合的长度、领域对象的成员 */
        OperandIR memberStep(DefCtx def, OperandIR root, JsonNode memberEntity, String label) {
            String memberId = memberEntity == null ? "" : CanvasJson.text(memberEntity, "id");
            if (root instanceof BuiltinIR builtin && "SIM".equals(builtin.key())) {
                return switch (label) {
                    case "时间日期" -> new BuiltinIR("SIM_DATETIME", null, GromaTypes.LONG);
                    case "持续运行时长" -> new BuiltinIR("SIM_ELAPSED_SECONDS", null, GromaTypes.DOUBLE);
                    default -> new BuiltinIR("SIM_" + label, null, GromaTypes.OBJECT);
                };
            }
            if (memberEntity != null && "SETTING-MEMBER".equals(CanvasJson.text(memberEntity, "type"))) {
                return switch (CanvasJson.text(memberEntity, "supplementType")) {
                    case "length" -> new BuiltinIR("LENGTH", root, GromaTypes.LONG);
                    case "arrayIndex" -> new BuiltinIR("INDEX", root, GromaTypes.LONG);
                    default -> new BuiltinIR("KEY", root, GromaTypes.OBJECT);
                };
            }
            if (memberEntity != null && ("ARRAY-ELEMENT".equals(CanvasJson.text(memberEntity, "type"))
                    || "MAP-ELEMENT".equals(CanvasJson.text(memberEntity, "type")))) {
                // 集合字面量元素在过程设计视图里只作为展示，取其值
                return new ConstIR(memberId, CanvasJson.text(memberEntity, "defaultValue"), slotType(memberEntity), label);
            }
            return new MemberPathIR(root, List.of(memberId), slotType(memberId));
        }

        /** 模板成员 / 未连线的关联对象 → 过程局部量（首次出现时登记初值） */
        LocalIR declareLocal(DefCtx def, JsonNode entity) {
            String id = CanvasJson.text(entity, "id");
            String label = CanvasJson.text(entity, "label");
            if (def.localIds.add(id)) {
                def.localVars.add(new LocalVarIR(id, label, slotType(entity), CanvasJson.text(entity, "defaultValue")));
            }
            return new LocalIR(id, label, slotType(entity));
        }

        /** 上游节点输出槽位的最终类型 */
        OperandIR retargetOutput(OperandIR operand, Map<String, NodeRaw> raws) {
            if (!(operand instanceof NodeOutputIR out)) {
                return operand;
            }
            NodeRaw source = raws.get(out.cellId());
            String type;
            if (source == null) {
                type = GromaTypes.OBJECT;
            } else if (source.tool) {
                type = source.resultJavaType.isEmpty() ? GromaTypes.OBJECT : source.resultJavaType;
            } else {
                // 业务子过程的输出形参：按端口对应的形参实体取类型
                String argEntityId = "";
                for (JsonNode port : portsOf(source.cell)) {
                    if (out.argName().equals(portName(portArgs(port)))) {
                        argEntityId = CanvasJson.text(portArgs(port), "otherData");
                    }
                }
                type = argEntityId.isEmpty() ? GromaTypes.OBJECT : slotType(argEntityId);
            }
            return new NodeOutputIR(out.cellId(), out.argName(), type);
        }

        List<ArgBindingIR> retarget(List<ArgBindingIR> bindings, Function<OperandIR, OperandIR> resolve) {
            List<ArgBindingIR> out = new ArrayList<>(bindings.size());
            for (ArgBindingIR binding : bindings) {
                out.add(new ArgBindingIR(binding.argName(), resolve.apply(binding.operand())));
            }
            return out;
        }

        List<PostIR> retargetPosts(List<PostIR> posts, Function<OperandIR, OperandIR> resolve) {
            List<PostIR> out = new ArrayList<>(posts.size());
            for (PostIR post : posts) {
                out.add(new PostIR(post.kind(), post.target() == null ? null : resolve.apply(post.target()),
                        post.stateLabel(), post.enumTypeId(), post.value() == null ? null : resolve.apply(post.value()),
                        post.probability(), post.probabilityGroup()));
            }
            return out;
        }

        // ------------------------------------------------------------------ 类型推断与排序

        String operandType(OperandIR operand, Map<String, NodeRaw> raws) {
            if (operand instanceof NodeOutputIR out) {
                NodeRaw source = raws.get(out.cellId());
                return (source != null && source.tool && !source.resultJavaType.isEmpty())
                        ? source.resultJavaType : GromaTypes.OBJECT;
            }
            return operand.javaType();
        }

        /** 工具节点输出值类型（沿数据流迭代到稳定） */
        String inferToolResult(DefCtx def, NodeRaw raw, Map<String, NodeRaw> raws) {
            Map<String, String> argTypes = new HashMap<>();
            for (ArgBindingIR binding : raw.inputs) {
                argTypes.putIfAbsent(binding.argName(), operandType(binding.operand(), raws));
            }
            String a = argTypes.getOrDefault("a", "");
            String b = argTypes.getOrDefault("b", "");
            String host = raw.host == null ? "" : raw.host.javaType();
            String key = raw.toolKey;
            if (key.startsWith("arithmetic.")) {
                return switch (key) {
                    case "arithmetic.add", "arithmetic.minus", "arithmetic.multiply", "arithmetic.max", "arithmetic.min" ->
                            GromaTypes.numericResult(a, b);
                    case "arithmetic.reverse", "arithmetic.absolute" -> GromaTypes.isNumeric(a) ? a : GromaTypes.LONG;
                    case "arithmetic.mod" -> GromaTypes.LONG;
                    default -> GromaTypes.DOUBLE;
                };
            }
            if (key.startsWith("compare.") || key.startsWith("logic.") || "isNull.isNull".equals(key)) {
                return GromaTypes.BOOLEAN;
            }
            if ("assignment.assign".equals(key) || "assignment.assignRef".equals(key)) {
                return a.isEmpty() ? GromaTypes.OBJECT : a;
            }
            if (key.startsWith("automatic.") || key.startsWith("assignment.") || key.startsWith("types.update")) {
                return host.isEmpty() ? a : host;
            }
            if (key.startsWith("trigonometric.") || key.startsWith("accuracy.")) {
                return GromaTypes.DOUBLE;
            }
            if (key.startsWith("bitwise.") || key.startsWith("shift.") || "text.getTextLength".equals(key)) {
                return GromaTypes.LONG;
            }
            if (key.startsWith("text.")) {
                return GromaTypes.STRING;
            }
            if (key.startsWith("time.") || key.startsWith("innerCollectionSet.") || key.startsWith("innerCollectionMap.put")
                    || key.startsWith("innerCollectionMap.remove") || key.startsWith("innerCollectionMap.clear")
                    || key.startsWith("innerCollectionArray.add") || key.startsWith("innerCollectionArray.remove")
                    || key.startsWith("innerCollectionArray.clear")) {
                return GromaTypes.OBJECT;
            }
            if ("innerCollectionArray.getByIndex".equals(key)) {
                String element = GromaTypes.elementTypeOf(host);
                return GromaTypes.OBJECT.equals(element) ? explicitOutType(raw) : element;
            }
            if ("innerCollectionMap.getByKey".equals(key)) {
                String element = GromaTypes.elementTypeOf(host);
                return GromaTypes.OBJECT.equals(element) ? explicitOutType(raw) : element;
            }
            String explicit = explicitOutType(raw);
            return explicit;
        }

        /** 工具定义里输出端口显式声明的类型（如 c:boolean） */
        String explicitOutType(NodeRaw raw) {
            for (JsonNode port : portsOf(raw.cell)) {
                if ("OUT".equals(portDirection(portArgs(port)))) {
                    JsonNode relevance = entities.get(CanvasJson.text(portArgs(port), "otherData"));
                    String fieldType = relevance == null ? "" : CanvasJson.text(relevance, "fieldType");
                    if (!fieldType.isEmpty() && !"empty".equals(fieldType) && !"anyType".equals(fieldType)) {
                        return slotType(relevance);
                    }
                }
            }
            return GromaTypes.OBJECT;
        }

        /** 从入口沿调用线广度优先排序；未达节点按画布位置追加 */
        List<NodeRaw> orderNodes(ViewCtx view, Map<String, NodeRaw> raws, Map<String, Integer> visualOrder) {
            List<NodeRaw> all = new ArrayList<>(raws.values());
            all.sort(Comparator.comparingInt(r -> visualOrder.get(r.cellId)));
            List<NodeRaw> entries = new ArrayList<>();
            for (NodeRaw raw : all) {
                if (raw.firstStart) {
                    entries.add(raw);
                }
            }
            if (entries.isEmpty()) {
                Set<String> targeted = new HashSet<>();
                for (NodeRaw raw : all) {
                    for (JsonNode edge : raw.nextEdges) {
                        targeted.add(CanvasJson.text(edge.path("target"), "cell"));
                    }
                }
                for (NodeRaw raw : all) {
                    if (!targeted.contains(raw.cellId)) {
                        entries.add(raw);
                    }
                }
            }
            // 视图可能只有上下文图元（常量/关联对象/连线）而无过程节点（增量包常见），此时按空流程处理
            if (entries.isEmpty() && !all.isEmpty()) {
                entries.add(all.get(0));
            }
            List<NodeRaw> ordered = new ArrayList<>(all.size());
            Set<String> visited = new HashSet<>();
            List<NodeRaw> queue = new ArrayList<>(entries);
            while (!queue.isEmpty()) {
                NodeRaw current = queue.remove(0);
                if (!visited.add(current.cellId)) {
                    continue;
                }
                ordered.add(current);
                List<NodeRaw> targets = new ArrayList<>();
                for (JsonNode edge : current.nextEdges) {
                    NodeRaw target = raws.get(CanvasJson.text(edge.path("target"), "cell"));
                    if (target != null) {
                        targets.add(target);
                    }
                }
                targets.sort(Comparator.comparingInt(r -> visualOrder.get(r.cellId)));
                queue.addAll(targets);
            }
            for (NodeRaw raw : all) {
                if (visited.add(raw.cellId)) {
                    ordered.add(raw);
                }
            }
            return ordered;
        }

        // ------------------------------------------------------------------ 连线与线上判断

        String linkType(JsonNode edge) {
            String shape = CanvasJson.text(edge, "shape");
            if (shape.startsWith("edge-")) {
                return shape.substring("edge-".length());
            }
            JsonNode linkEntity = entities.get(CanvasJson.text(edge, "data"));
            return linkTypeOfEntity(linkEntity);
        }

        String linkTypeOfEntity(JsonNode linkEntity) {
            if (linkEntity == null) {
                return "";
            }
            String linkType = CanvasJson.text(linkEntity, "linkType");
            int comma = linkType.indexOf(',');
            return comma > 0 ? linkType.substring(0, comma) : linkType;
        }

        JsonNode linkLogic(JsonNode linkEntity) {
            JsonNode logic = CanvasJson.field(linkEntity, "logic");
            return (logic != null && logic.isObject()) ? logic : null;
        }

        List<ConditionIR> conditionsOf(JsonNode linkEntity) {
            JsonNode logic = linkLogic(linkEntity);
            if (logic == null) {
                return List.of();
            }
            JsonNode conditions = CanvasJson.field(logic, "conditions");
            List<ConditionIR> out = new ArrayList<>();
            if (conditions != null && conditions.isArray()) {
                int ordinal = 0;
                for (JsonNode condition : conditions) {
                    ordinal++;
                    // 判断值有三种存法：标量、单元素数组 value:[true]、多值数组 values:[a,b]
                    JsonNode literalNode = CanvasJson.field(condition, "value");
                    if (literalNode != null && literalNode.isArray()) {
                        literalNode = literalNode.isEmpty() ? null : literalNode.get(0);
                    }
                    if (literalNode == null || literalNode.isNull() || literalNode.isMissingNode()) {
                        JsonNode values = CanvasJson.field(condition, "values");
                        literalNode = (values != null && values.isArray() && !values.isEmpty()) ? values.get(0) : null;
                    }
                    String literalType = "null";
                    String literal = "null";
                    if (literalNode != null && !literalNode.isNull()) {
                        if (literalNode.isBoolean()) {
                            literalType = "boolean";
                            literal = literalNode.asString();
                        } else if (literalNode.isNumber()) {
                            literalType = "number";
                            literal = literalNode.asString();
                        } else if (literalNode.isString()) {
                            literalType = "string";
                            literal = literalNode.stringValue();
                        }
                    }
                    String code = CanvasJson.text(condition, "code");
                    out.add(new ConditionIR((int) CanvasJson.longOf(condition, "index", ordinal),
                            code.isEmpty() ? "=" : code, literal, literalType));
                }
            }
            // 布尔线上判断的判定值：存量引擎 createOneCallJudge 以连线上的 determine（true / false）为准
            String determine = CanvasJson.text(linkEntity, "determine");
            if (out.isEmpty() && ("true".equalsIgnoreCase(determine) || "false".equalsIgnoreCase(determine))) {
                out.add(new ConditionIR(1, "=", determine.toLowerCase(Locale.ROOT), "boolean"));
            }
            return out;
        }

        String expressionOf(JsonNode linkEntity) {
            JsonNode logic = linkLogic(linkEntity);
            return logic == null ? "" : CanvasJson.text(logic, "expression");
        }

        // ------------------------------------------------------------------ 事件接线与默认启动（类型 / 场景设计视图）

        void buildWiring() {
            LinkedHashSet<String> owners = new LinkedHashSet<>(domainTypeIds);
            owners.addAll(sceneIds);
            for (String typeId : owners) {
                JsonNode type = entities.get(typeId);
                ViewCtx view = view(CanvasJson.text(type, "designViewId"));
                if (view == null) {
                    continue;
                }
                DefCtx ctx = new DefCtx("owner:" + typeId, typeId, view);
                List<JsonNode> callSites = new ArrayList<>();
                for (JsonNode cell : view.cells) {
                    if (isProcessCell(cell) && !isToolProcess(entities.get(CanvasJson.text(cell, "data")))) {
                        callSites.add(cell);
                    }
                }
                callSites.sort(CanvasJson.CELL_ORDER);
                for (JsonNode callSite : callSites) {
                    JsonNode callee = entities.get(CanvasJson.text(callSite, "data"));
                    String defKey = defKeyOf(callee);

                    // 组成线：过程宿主是接线对象的某个成员（路径含该成员自身；没有组成线时宿主就是接线对象）
                    List<String> hostPath = List.of();
                    for (JsonNode edge : view.incoming(CanvasJson.text(callSite, "id"))) {
                        if ("composition".equals(linkType(edge))) {
                            JsonNode hostCell = view.source(edge);
                            List<String> path = new ArrayList<>(memberPathOf(ctx, view, hostCell));
                            path.add(CanvasJson.text(hostCell, "data"));
                            hostPath = List.copyOf(path);
                            break;
                        }
                    }
                    // 锚点线：实参绑定（相对于接线对象）；输出影响 / 双向影响端口绑定的是成员时，过程成功后把形参终值写回该成员
                    // （存量引擎 handleInstantsWhenSuccess：PARAM_OUT / PARAM_IO / EFFECT_OUT / EFFECT_NOTNULL 走 outputParam）
                    List<ArgBindingIR> args = new ArrayList<>();
                    List<PostIR> postActions = new ArrayList<>(collectPostActions(ctx, view, CanvasJson.text(callSite, "id")));
                    for (JsonNode port : portsOf(callSite)) {
                        JsonNode portArgs = portArgs(port);
                        String argName = portName(portArgs);
                        String direction = portDirection(portArgs);
                        if (direction.isEmpty()) {
                            direction = "IN";
                        }
                        for (JsonNode edge : fixedIntoPort(view, CanvasJson.text(callSite, "id"), CanvasJson.text(port, "id"))) {
                            JsonNode source = view.source(edge);
                            OperandIR operand = operandOf(ctx, view, source, edge);
                            if (!"OUT".equals(direction)) {
                                args.add(new ArgBindingIR(argName, operand));
                            }
                            if (!"IN".equals(direction) && !isProcessCell(source)) {
                                OperandIR outParam = outParamOperand(defKey, argName, CanvasJson.text(portArgs, "otherData"));
                                if (outParam != null) {
                                    postActions.add(new PostIR("WRITE_BACK", operand, "", "", outParam));
                                } else {
                                    ctx.warn("调用点「" + CanvasJson.text(callee, "label") + "」的输出端口 " + argName + " 不在定义视图的形参契约里，输出影响回写已跳过");
                                }
                            }
                        }
                        // 收割（1203-1 病灶1 场景级残留）：调用点输出端口的正向锚点线（源=调用点输出端口
                        // → 目标=成员图元，2-b 综合测试四条写回连线全是此形态）——与入向形态同走 WRITE_BACK
                        for (JsonNode edge : fixedFromPort(view, CanvasJson.text(callSite, "id"), CanvasJson.text(port, "id"))) {
                            JsonNode targetCell = view.target(edge);
                            if (targetCell == null || isProcessCell(targetCell)) {
                                continue;
                            }
                            OperandIR operand = operandOf(ctx, view, targetCell);
                            OperandIR outParam = outParamOperand(defKey, argName, CanvasJson.text(portArgs, "otherData"));
                            if (outParam != null) {
                                postActions.add(new PostIR("WRITE_BACK", operand, "", "", outParam));
                            } else {
                                ctx.warn("调用点「" + CanvasJson.text(callee, "label") + "」的正向输出端口 " + argName + " 不在定义视图的形参契约里，输出影响回写已跳过");
                            }
                        }
                    }

                    // 收割（1203-1 断流2）：场景/类型调用点的 firstStart 标记同为"随宿主启动自动执行"——
                    // 2-b 计算器四则测试场景全部用 firstStart 标根，旧实现只认 defaultStart 导致场景一拍不跑
                    boolean defaultStart = CanvasJson.flag(callSite, "defaultStart")
                            || CanvasJson.flag(callSite, "firstStart");
                    if (defaultStart) {
                        defaultStarts.add(new DefaultStartIR(typeId, hostPath, defKey, List.copyOf(args),
                                List.copyOf(postActions)));
                        // 收割（1203-1 病灶3）：场景级 defaultStart 调用点同时保留手动入口——
                        // 否则 resolveSceneActions 拿不到该过程，综合场景独缺 加法 接口
                        // （类型级 defaultStart 是每实例自动行为，不进手动入口）
                        if (CanvasJson.SCENE_KIND.equals(typeKind.get(typeId))) {
                            manualStarts.add(new ManualStartIR(typeId, hostPath, defKey, List.copyOf(args),
                                    List.copyOf(postActions)));
                        }
                    }
                    int triggersBefore = triggers.size();
                    // 事件触发：凡是带事件码、到达过程图元的连线都登记（存量引擎 BaseClazz.addBinding：
                    // 锚点线带事件码同样进事件绑定表；组成线与属性线只是路径，不触发）
                    for (JsonNode edge : view.incoming(CanvasJson.text(callSite, "id"))) {
                        JsonNode source = view.source(edge);
                        if (isProcessCell(source) || "composition".equals(linkType(edge))
                                || "exhibition".equals(linkType(edge))) {
                            continue;
                        }
                        String events = CanvasJson.text(edge, "event");
                        if (events.isEmpty()) {
                            continue;
                        }
                        JsonNode linkEntity = entities.get(CanvasJson.text(edge, "data"));
                        double prob = probabilityOf(edge, linkEntity);
                        String probGroup = probabilityGroupOf(edge, linkEntity);
                        for (String eventCode : events.split(",")) {
                            if (!eventCode.isBlank()) {
                                triggers.add(buildTrigger(ctx, view, source, eventCode.trim(), conditionsOf(linkEntity),
                                        expressionOf(linkEntity), defKey, hostPath, args, postActions, typeId,
                                        linkType(edge) + " " + CanvasJson.text(callee, "label"), prob, probGroup));
                            }
                        }
                    }
                    // 手动启动（平台定义）：既无默认启动也无事件触发的调用点，纳入外部干预入口，
                    // 画布实参作为默认值，运行时允许按中文形参名覆盖
                    if (!defaultStart && triggers.size() == triggersBefore) {
                        manualStarts.add(new ManualStartIR(typeId, hostPath, defKey, List.copyOf(args),
                                List.copyOf(postActions)));
                    }
                }
            }
        }

        /** 被调过程的输出形参操作数（按端口上绑定的关联对象标识在定义视图的形参契约里定位） */
        OperandIR outParamOperand(String defKey, String argName, String paramEntityId) {
            for (ProcessDefIR def : processDefs) {
                if (!def.defKey().equals(defKey)) {
                    continue;
                }
                for (PortIR port : def.params()) {
                    boolean matched = paramEntityId.isEmpty() ? port.zhName().equals(argName) : port.entityId().equals(paramEntityId);
                    if (matched) {
                        return new ParamIR(port.entityId(), port.zhName(), port.javaType());
                    }
                }
            }
            return null;
        }

        /** 从接线对象到某成员单元格的成员路径（不含该单元格自身） */
        List<String> memberPathOf(DefCtx ctx, ViewCtx view, JsonNode cell) {
            String source = pathSourceOf(view, CanvasJson.text(cell, "id"));
            if (source.isEmpty()) {
                return List.of();
            }
            List<String> path = new ArrayList<>(memberPathOf(ctx, view, view.cell(source)));
            path.add(CanvasJson.text(view.cell(source), "data"));
            return path;
        }

        /** 触发源归属链的代理感知解析结果（1202-7 收割） */
        record ProxyChain(boolean lengthSource, int proxyHops, String rootCollectionMemberId) {
            static final ProxyChain PLAIN = new ProxyChain(false, 0, "");
        }

        /**
         * 从触发源图元向上走归属链（exhibition/composition/proxy 线型），识别两类特殊链形态：
         * 源本身是 SETTING-MEMBER(length)（长度订阅，事件源=持有方）；链上经过 PROXY 图元
         * （代理属性订阅，事件源=集合元素，根为集合成员）。普通链返回 PLAIN，走存量 memberPathOf。
         */
        ProxyChain proxyAwareChainOf(ViewCtx view, JsonNode sourceCell) {
            JsonNode sourceEntity = entities.get(CanvasJson.text(sourceCell, "data"));
            boolean lengthSource = "SETTING-MEMBER".equals(CanvasJson.text(sourceCell, "type"))
                    && sourceEntity != null && "length".equals(CanvasJson.text(sourceEntity, "supplementType"));
            int proxyHops = 0;
            String rootCollectionMemberId = "";
            String cursor = CanvasJson.text(sourceCell, "id");
            java.util.Set<String> visited = new java.util.LinkedHashSet<>();
            visited.add(cursor);
            while (true) {
                JsonNode incoming = firstPathEdgeOf(view, cursor);
                if (incoming == null) {
                    break;
                }
                JsonNode srcCell = view.source(incoming);
                if (srcCell == null) {
                    break;
                }
                String srcId = CanvasJson.text(srcCell, "id");
                if (!visited.add(srcId)) {
                    break;
                }
                if ("proxy".equals(linkType(incoming))) {
                    proxyHops++;
                }
                // 经由任何线型（exhibition/composition/proxy）到达的集合成员都可作为链根
                JsonNode srcEntity = entities.get(CanvasJson.text(srcCell, "data"));
                if (rootCollectionMemberId.isEmpty() && srcEntity != null
                        && ("COMPOSE-MEMBER".equals(CanvasJson.text(srcEntity, "type"))
                        || "ATTRIBUTE-MEMBER".equals(CanvasJson.text(srcEntity, "type")))
                        && CanvasJson.flag(srcEntity, "isCollection")) {
                    rootCollectionMemberId = CanvasJson.text(srcCell, "data");
                }
                cursor = srcId;
            }
            return (lengthSource || proxyHops > 0)
                    ? new ProxyChain(lengthSource, proxyHops, rootCollectionMemberId) : ProxyChain.PLAIN;
        }

        /** 归属链上一步的第一条入向路径线（exhibition/composition/proxy，按画布位置取最上） */
        JsonNode firstPathEdgeOf(ViewCtx view, String cellId) {
            List<JsonNode> candidates = new ArrayList<>();
            for (JsonNode edge : view.incoming(cellId)) {
                String linkType = linkType(edge);
                if (("exhibition".equals(linkType) || "composition".equals(linkType)
                        || "proxy".equals(linkType)) && !isProcessCell(view.source(edge))) {
                    candidates.add(edge);
                }
            }
            if (candidates.isEmpty()) {
                return null;
            }
            sortBySourcePosition(view, candidates);
            return candidates.get(0);
        }

        TriggerIR buildTrigger(DefCtx ctx, ViewCtx view, JsonNode sourceCell, String eventCode,
                                       List<ConditionIR> judge, String expression, String targetDefKey,
                                       List<String> hostPath, List<ArgBindingIR> args, List<PostIR> postActions,
                                       String ownerTypeId, String describe, double probability, String probabilityGroup) {
            JsonNode sourceEntity = entities.get(CanvasJson.text(sourceCell, "data"));
            String stateLabel = "";
            String memberToken;
            List<String> contextPath;
            OperandIR sourceOperand;
            String sourceTypeIdOverride = "";
            if ("STATE".equals(CanvasJson.text(sourceCell, "type"))) {
                stateLabel = CanvasJson.text(sourceCell, "label").isEmpty() ? CanvasJson.text(sourceEntity, "label") : CanvasJson.text(sourceCell, "label");
                String enumId = enumOfState.getOrDefault(CanvasJson.text(sourceCell, "data"), "");
                OperandIR member = enumMemberOperand(ctx, view, enumId);
                if (member instanceof MemberPathIR path) {
                    memberToken = path.memberIds().get(path.memberIds().size() - 1);
                    contextPath = fullPathOf(path);
                    contextPath = contextPath.subList(0, contextPath.size() - 1);
                    sourceOperand = path;
                } else {
                    ctx.warn("状态触发找不到枚举成员: " + stateLabel);
                    memberToken = CanvasJson.text(sourceCell, "data");
                    contextPath = List.of();
                    sourceOperand = null;
                }
            } else {
                memberToken = CanvasJson.text(sourceCell, "data");
                sourceOperand = operandOf(ctx, view, sourceCell);
                // 收割（1202-7，R05 集合订阅闭环）：两类特殊归属链在存量解析下注册到永不派发的键上——
                // ① SETTING-MEMBER 长度：集合规模变化由引擎按“持有方+长度 id”派发 v，
                //    事件源即持有方自身 → 上下文路径清空（旧路径 [集合成员id] 会在 referrers 反向索引上落空）；
                // ② 经 PROXY 图元代理的元素属性：v 由元素实体 setter 派发（事件源=元素），
                //    注册键须为“元素类型+属性 id”，上下文经集合成员反向索引解出持有方
                //    （引擎 collectionSinkWithProxies 现按集合成员 id 与代理 id 维护 referrers 索引）。
                ProxyChain chain = proxyAwareChainOf(view, sourceCell);
                if (chain.lengthSource()) {
                    contextPath = List.of();
                } else if (chain.proxyHops() > 0 && !chain.rootCollectionMemberId().isEmpty()) {
                    contextPath = List.of(chain.rootCollectionMemberId());
                    String elemType = GromaTypes.entityIdOf(GromaTypes.elementTypeOf(slotType(chain.rootCollectionMemberId())));
                    sourceTypeIdOverride = elemType == null ? "" : elemType;
                } else {
                    contextPath = memberPathOf(ctx, view, sourceCell);
                }
            }
            String sourceTypeId = contextPath.isEmpty()
                    ? ownerTypeId : GromaTypes.entityIdOf(slotType(contextPath.get(contextPath.size() - 1)));
            if (sourceTypeId == null || sourceTypeId.isEmpty()) {
                sourceTypeId = sourceTypeIdOverride.isEmpty() ? ownerTypeId : sourceTypeIdOverride;
            }
            // 被动事件订阅归一（code4.html M4 收割，标准 21 类事件全集）：am/xm/ar/vr/xr 订阅
            // 源在类型/场景图元（而非成员图元）时是类型级语义——被操作目标自身无持有方成员键，
            // 统一以通配令牌 "*" 注册；引擎派发侧 firePassiveOnTarget（令牌 "*"）与
            // GromaTriggerTable.dispatch 通配兜底（持有方令牌事件）与之对齐
            if (("am".equals(eventCode) || "xm".equals(eventCode) || "ar".equals(eventCode)
                    || "vr".equals(eventCode) || "xr".equals(eventCode))
                    && sourceEntity != null
                    && ("TYPE".equals(CanvasJson.text(sourceEntity, "type")) || "SCENE".equals(CanvasJson.text(sourceEntity, "type"))
                    || "ASSOCIATION-TYPE".equals(CanvasJson.text(sourceEntity, "type")))) {
                memberToken = "*";
            }
            return new TriggerIR(sourceTypeId, memberToken, eventCode, stateLabel, judge,
                    sourceOperand, contextPath, targetDefKey, hostPath, args, postActions, ownerTypeId, describe,
                    expression, probability, probabilityGroup);
        }

        /** 成员路径操作数 → 从宿主自身的完整成员 id 序列 */
        List<String> fullPathOf(MemberPathIR path) {
            List<String> full = new ArrayList<>();
            OperandIR cursor = path;
            while (cursor instanceof MemberPathIR step) {
                full.add(0, step.memberIds().get(step.memberIds().size() - 1));
                cursor = step.root();
            }
            return full;
        }

        // ------------------------------------------------------------------ 视图索引

        final class ViewCtx {
            final String viewId;
            final List<JsonNode> cells;
            private final Map<String, JsonNode> byId = new HashMap<>();
            private final Map<String, List<JsonNode>> incoming = new HashMap<>();
            private final Map<String, List<JsonNode>> outgoing = new HashMap<>();

            ViewCtx(String viewId, List<JsonNode> cells) {
                this.viewId = viewId;
                this.cells = cells;
                for (JsonNode cell : cells) {
                    byId.put(CanvasJson.text(cell, "id"), cell);
                }
                for (JsonNode cell : cells) {
                    if (!"LINK".equals(CanvasJson.text(cell, "type"))) {
                        continue;
                    }
                    String source = CanvasJson.text(cell.path("source"), "cell");
                    String target = CanvasJson.text(cell.path("target"), "cell");
                    if (source.isEmpty() || target.isEmpty()) {
                        continue;
                    }
                    incoming.computeIfAbsent(target, k -> new ArrayList<>()).add(cell);
                    outgoing.computeIfAbsent(source, k -> new ArrayList<>()).add(cell);
                }
            }

            JsonNode cell(String cellId) {
                return cellId == null ? null : byId.get(cellId);
            }

            JsonNode source(JsonNode edge) {
                return cell(CanvasJson.text(edge.path("source"), "cell"));
            }

            JsonNode target(JsonNode edge) {
                return cell(CanvasJson.text(edge.path("target"), "cell"));
            }

            List<JsonNode> incoming(String cellId) {
                return incoming.getOrDefault(cellId, List.of());
            }

            List<JsonNode> outgoing(String cellId) {
                return outgoing.getOrDefault(cellId, List.of());
            }
        }
    }
