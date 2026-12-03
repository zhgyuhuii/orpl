package com.groma.studio.parser;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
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
 * 结构收获协作层（1202-7 架构收割：parser 拆分阶段 1）——组织树分类、枚举索引、类型/成员/关联类型定义、
 * R05 代理与长度成员、R06 控制规则、备注与孤儿语义链审计。行为与拆分前逐字节一致。
 */
final class TypeMemberHarvester {

    private final AbModelWorker w;

    /** 画布继承边预扫描缓存（child 类型 id → 有序父类型 id） */
    Map<String, List<String>> canvasExtends;

    TypeMemberHarvester(AbModelWorker w) {
        this.w = w;
    }

        void classifyTypes() {
            for (String eid : w.entities.keySet()) {
                JsonNode entity = w.entities.get(eid);
                String top = w.treeTop.getOrDefault(eid, "");
                if ("TYPE".equals(CanvasJson.text(entity, "type"))) {
                    boolean builtinComponent = "INNER".equalsIgnoreCase(CanvasJson.text(entity, "componentType"));
                    if (CanvasJson.BUILTIN_TOOL_TOPS.contains(top) || builtinComponent) {
                        // 内置工具库目录下的类型，以及内置组件（componentType=INNER）提供的类型不进入业务模型；
                        // 通用组件（GENERAL）提供的类型（如 文件信息）属于业务模型
                        w.builtinTypeIds.add(eid);
                    } else {
                        w.domainTypeIds.add(eid);
                        w.typeKind.put(eid, CanvasJson.TYPE_KIND);
                    }
                } else if ("ASSOCIATION-TYPE".equals(CanvasJson.text(entity, "type"))) {
                    w.assocTypeIds.add(eid);
                    w.typeKind.put(eid, CanvasJson.ASSOCIATION_KIND);
                }
                // 注：外部补丁的"非顶层 SCENE 兜底收录"经回归判定为错误收割——
                // 语料中挂在组件目录的 SCENE 实体（如"默认场景"占位）会被混入权威场景表（2→4），
                // 破坏"权威场景仅来自组织树 SCENES 顶层"的刻意约定（见 AbModelMergerAndParserTest 场景断言）
            }
            for (String sceneId : w.treeSceneIds) {
                w.sceneIds.add(sceneId);
                w.typeKind.put(sceneId, CanvasJson.SCENE_KIND);
            }
            // 成员归属以成员实体自己的 typeEntityId 为准
            for (String eid : w.entities.keySet()) {
                JsonNode entity = w.entities.get(eid);
                String type = CanvasJson.text(entity, "type");
                if ("ATTRIBUTE-MEMBER".equals(type) || "COMPOSE-MEMBER".equals(type)) {
                    String owner = CanvasJson.text(entity, "typeEntityId");
                    if (!owner.isEmpty() && (w.typeKind.containsKey(owner) || w.domainTypeIds.contains(owner))) {
                        w.memberOwner.put(eid, owner);
                    }
                }
            }
            // 类型成员表：组织树子节点顺序优先，其余按实体 id 追加
            LinkedHashSet<String> owners = new LinkedHashSet<>(w.domainTypeIds);
            owners.addAll(w.sceneIds);
            owners.addAll(w.assocTypeIds);
            owners.addAll(w.memberOwner.values());
            for (String ownerId : owners) {
                if (!w.entities.containsKey(ownerId)) {
                    continue;
                }
                LinkedHashSet<String> members = new LinkedHashSet<>();
                for (String child : w.treeChildren.getOrDefault(ownerId, List.of())) {
                    if (ownerId.equals(w.memberOwner.get(child))) {
                        members.add(child);
                    }
                }
                for (String memberId : w.memberOwner.keySet()) {
                    if (ownerId.equals(w.memberOwner.get(memberId))) {
                        members.add(memberId);
                    }
                }
                if (!members.isEmpty()) {
                    w.typeMembers.put(ownerId, new ArrayList<>(members));
                }
            }
        }
        void backfillComponentEnumsFromStates() {
            for (String eid : w.entities.keySet()) {
                JsonNode stateEnt = w.entities.get(eid);
                if (!"STATE".equals(CanvasJson.text(stateEnt, "type")) || w.enumOfState.containsKey(eid)) {
                    continue;
                }
                String ownerEnumId = CanvasJson.text(stateEnt, "typeEntityId");
                if (!ownerEnumId.isEmpty() && w.entities.containsKey(ownerEnumId)
                        && "ENUM".equals(CanvasJson.text(w.entities.get(ownerEnumId), "type"))) {
                    w.enumOfState.put(eid, ownerEnumId);
                }
            }
        }
        void indexEnums() {
            for (String eid : w.entities.keySet()) {
                JsonNode entity = w.entities.get(eid);
                if (!"ENUM".equals(CanvasJson.text(entity, "type"))) {
                    continue;
                }
                LinkedHashSet<String> labels = new LinkedHashSet<>();
                String initial = "";
                AbModelWorker.ViewCtx view = w.view(CanvasJson.text(entity, "defineViewId"));
                List<JsonNode> stateCells = new ArrayList<>();
                if (view != null) {
                    for (JsonNode cell : view.cells) {
                        if ("STATE".equals(CanvasJson.text(cell, "type"))) {
                            stateCells.add(cell);
                        }
                    }
                    stateCells.sort(CanvasJson.CELL_ORDER);
                }
                for (JsonNode cell : stateCells) {
                    String stateEntityId = CanvasJson.text(cell, "data");
                    JsonNode stateEntity = w.entities.get(stateEntityId);
                    String label = stateEntity != null ? CanvasJson.text(stateEntity, "label") : CanvasJson.text(cell, "label");
                    if (label.isEmpty() || !labels.add(label)) {
                        continue;
                    }
                    w.enumOfState.put(stateEntityId, eid);
                    if (initial.isEmpty() && (CanvasJson.flag(cell, "stateInitial") || CanvasJson.flag(stateEntity, "stateInitial"))) {
                        initial = label;
                    }
                }
                String defaultState = CanvasJson.text(entity, "defaultValue");
                w.enumStates.put(eid, new ArrayList<>(labels));
                w.enumInitial.put(eid, !defaultState.isEmpty() && labels.contains(defaultState) ? defaultState : initial);
            }
        }
        MemberIR memberIR(String memberId) {
            JsonNode entity = w.entities.get(memberId);
            String typeRange = CanvasJson.text(entity, "typeRange");
            String refTypeId = ("ENUM".equals(typeRange) || "DEFINE".equals(typeRange)) ? w.refTypeIdOf(entity) : "";
            String fieldType = CanvasJson.text(entity, "fieldType");
            if (fieldType.isEmpty() || "empty".equals(fieldType) || "anyType".equals(fieldType)) {
                fieldType = "ENUM".equals(typeRange) || "DEFINE".equals(typeRange) ? "string" : "Object";
            }
            String initialState = "";
            if ("ENUM".equals(typeRange)) {
                initialState = CanvasJson.text(entity, "defaultValue");
                if (initialState.isEmpty()) {
                    initialState = w.enumInitial.getOrDefault(refTypeId, "");
                }
            }
            return new MemberIR(
                    memberId, CanvasJson.text(entity, "label"), CanvasJson.text(entity, "alias"), fieldType, typeRange, refTypeId,
                    CanvasJson.flag(entity, "isCollection"), CanvasJson.text(entity, "containerType"), CanvasJson.text(entity, "defaultValue"),
                    CanvasJson.text(entity, "unit"), CanvasJson.text(entity, "minValue"), CanvasJson.text(entity, "maxValue"), initialState,
                    CanvasJson.text(entity, "description"), w.slotType(entity), CanvasJson.text(entity, "encode"));
        }
        List<String> collectNotes(String entityId) {
            JsonNode ent = w.entities.get(entityId);
            if (ent == null) {
                return List.of();
            }
            List<String> notes = new ArrayList<>();
            for (String vid : List.of(CanvasJson.text(ent, "defineViewId"), CanvasJson.text(ent, "designViewId"))) {
                AbModelWorker.ViewCtx v = w.view(vid);
                if (v == null) {
                    continue;
                }
                for (JsonNode edge : v.cells) {
                    if (!"LINK".equals(CanvasJson.text(edge, "type")) || !"note".equals(w.linkType(edge))) {
                        continue;
                    }
                    for (JsonNode end : new JsonNode[]{v.source(edge), v.target(edge)}) {
                        if (end == null || !"NOTE".equals(CanvasJson.text(end, "type"))) {
                            continue;
                        }
                        JsonNode noteEntity = w.entities.get(CanvasJson.text(end, "data"));
                        String noteText = noteEntity == null ? CanvasJson.text(end, "label") : CanvasJson.text(noteEntity, "label");
                        if (!noteText.isBlank() && !notes.contains(noteText)) {
                            notes.add(noteText);
                        }
                    }
                }
            }
            return notes;
        }
        List<TypeDefIR> buildTypeDefs() {
            List<TypeDefIR> types = new ArrayList<>();
            LinkedHashSet<String> owners = new LinkedHashSet<>(w.domainTypeIds);
            owners.addAll(w.sceneIds);
            owners.addAll(w.assocTypeIds);
            for (String typeId : owners) {
                JsonNode entity = w.entities.get(typeId);
                List<MemberIR> members = new ArrayList<>();
                for (String memberId : w.typeMembers.getOrDefault(typeId, List.of())) {
                    members.add(memberIR(memberId));
                }
                List<String> parentIds = resolveParentIds(typeId, entity);
                String parent = parentIds.isEmpty() ? "" : parentIds.get(0);
                List<String> mixins = parentIds.size() > 1 ? parentIds.subList(1, parentIds.size()) : List.of();
                types.add(new TypeDefIR(typeId, CanvasJson.text(entity, "label"), CanvasJson.text(entity, "description"),
                        CanvasJson.text(entity, "essence"), w.typeKind.get(typeId), parent,
                        List.copyOf(mixins), List.copyOf(parseProxies(typeId)), List.copyOf(members),
                        List.copyOf(collectNotes(typeId)), CanvasJson.text(entity, "encode"),
                        List.copyOf(parseControlRules(typeId)), List.copyOf(parseLengthMembers(typeId))));
            }
            return types;
        }
        List<String> resolveParentIds(String typeId, JsonNode typeEntity) {
            java.util.LinkedHashSet<String> parents = new java.util.LinkedHashSet<>();
            String direct = CanvasJson.text(typeEntity, "inheritEntityId");
            if (!direct.isEmpty() && w.entities.containsKey(direct) && !direct.equals(typeId)) {
                parents.add(direct);
            }
            // 复数继承字段（code4.html M2 收割加固）：inheritEntityIds 数组与单值同语义
            // （模型 2 智能筹划真实字段形态；此前仅画布 edge-extend/PARENT 路径兜底命中）
            JsonNode plural = CanvasJson.field(typeEntity, "inheritEntityIds");
            if (plural != null && plural.isArray()) {
                for (JsonNode item : plural) {
                    String pid = item.asText("").trim();
                    if (!pid.isEmpty() && w.entities.containsKey(pid) && !pid.equals(typeId)) {
                        parents.add(pid);
                    }
                }
            }
            // 跨组件引用对象数组：真实语料键形如 {"directCmpId":…, "entityId":…}（entityId 为父类型 id），
            // 兼容旧版 id 键
            JsonNode inherits = CanvasJson.field(typeEntity, "inherits");
            if (inherits != null && inherits.isArray()) {
                for (JsonNode item : inherits) {
                    String pid = item.isObject() ? CanvasJson.orFallback(CanvasJson.text(item, "entityId"), CanvasJson.text(item, "id"))
                            : item.asText().trim();
                    if (!pid.isEmpty() && w.entities.containsKey(pid) && !pid.equals(typeId)) {
                        parents.add(pid);
                    }
                }
            }
            for (String pid : canvasExtends().getOrDefault(typeId, List.of())) {
                if (!pid.equals(typeId)) {
                    parents.add(pid);
                }
            }
            return List.copyOf(parents);
        }
        Map<String, List<String>> canvasExtends() {
            if (canvasExtends != null) {
                return canvasExtends;
            }
            Map<String, java.util.LinkedHashSet<String>> table = new LinkedHashMap<>();
            for (Map.Entry<String, List<JsonNode>> entry : w.rawViews.entrySet()) {
                AbModelWorker.ViewCtx v = w.view(entry.getKey());
                if (v == null) {
                    continue;
                }
                for (JsonNode edge : v.cells) {
                    if (!"LINK".equals(CanvasJson.text(edge, "type")) || !"extend".equals(w.linkType(edge))) {
                        continue;
                    }
                    JsonNode src = v.source(edge);
                    JsonNode dst = v.target(edge);
                    if (src == null || dst == null) {
                        continue;
                    }
                    // 画布约定：父类型 --edge-extend--> 子类型（src=父，dst=子）
                    String parentData = CanvasJson.text(src, "data");
                    String childData = CanvasJson.text(dst, "data");
                    JsonNode parentEntity = w.entities.get(parentData);
                    if (parentEntity != null && !"TYPE".equals(CanvasJson.text(parentEntity, "type"))) {
                        String viaRef = w.refTypeIdOf(parentEntity);
                        parentData = viaRef.isEmpty() ? w.findByLabel(CanvasJson.text(parentEntity, "label"), false) : viaRef;
                    }
                    JsonNode childEntity = w.entities.get(childData);
                    if (childEntity != null && !"TYPE".equals(CanvasJson.text(childEntity, "type"))) {
                        String viaRef = w.refTypeIdOf(childEntity);
                        childData = viaRef.isEmpty() ? w.findByLabel(CanvasJson.text(childEntity, "label"), false) : viaRef;
                    }
                    if (!parentData.isEmpty() && !childData.isEmpty()
                            && w.domainTypeIds.contains(parentData) && w.domainTypeIds.contains(childData)
                            && !parentData.equals(childData)) {
                        table.computeIfAbsent(childData, k -> new java.util.LinkedHashSet<>()).add(parentData);
                    }
                }
            }
            for (JsonNode pe : w.entities.values()) {
                if (!"PARENT".equals(CanvasJson.text(pe, "type"))) {
                    continue;
                }
                String childId = CanvasJson.text(pe, "typeEntityId");
                String parentId = CanvasJson.text(pe, "inheritEntityId");
                if (parentId.isEmpty()) {
                    parentId = w.findByLabel(CanvasJson.text(pe, "label"), false);
                }
                if (!childId.isEmpty() && !parentId.isEmpty() && w.domainTypeIds.contains(parentId)
                        && !parentId.equals(childId)) {
                    table.computeIfAbsent(childId, k -> new java.util.LinkedHashSet<>()).add(parentId);
                }
            }
            Map<String, List<String>> frozen = new LinkedHashMap<>();
            for (Map.Entry<String, java.util.LinkedHashSet<String>> entry : table.entrySet()) {
                frozen.put(entry.getKey(), List.copyOf(entry.getValue()));
            }
            canvasExtends = frozen;
            return frozen;
        }
        List<ProxyDefIR> parseProxies(String typeId) {
            List<ProxyDefIR> out = new ArrayList<>();
            for (String viewId : List.of(CanvasJson.text(w.entities.get(typeId), "defineViewId"),
                    CanvasJson.text(w.entities.get(typeId), "designViewId"))) {
                AbModelWorker.ViewCtx v = w.view(viewId);
                if (v == null) {
                    continue;
                }
                for (JsonNode cell : v.cells) {
                    if (!"PROXY".equals(CanvasJson.text(cell, "type"))) {
                        continue;
                    }
                    String proxyEid = CanvasJson.text(cell, "data");
                    JsonNode proxyEntity = w.entities.get(proxyEid);
                    String label = proxyEntity == null ? CanvasJson.text(cell, "label") : CanvasJson.text(proxyEntity, "label");
                    for (JsonNode edge : v.incoming(CanvasJson.text(cell, "id"))) {
                        if (!"proxy".equals(w.linkType(edge))) {
                            continue;
                        }
                        JsonNode collCell = v.source(edge);
                        if (collCell == null) {
                            continue;
                        }
                        String collMemberId = CanvasJson.text(collCell, "data");
                        String elemType = GromaTypes.entityIdOf(GromaTypes.elementTypeOf(w.slotType(collMemberId)));
                        out.add(new ProxyDefIR(
                                proxyEid.isEmpty() ? CanvasJson.text(cell, "id") : proxyEid,
                                label,
                                collMemberId,
                                elemType == null ? "" : elemType));
                    }
                }
            }
            return out;
        }
        List<LengthMemberIR> parseLengthMembers(String typeId) {
            List<LengthMemberIR> out = new ArrayList<>();
            java.util.Set<String> seen = new java.util.LinkedHashSet<>();
            for (String viewId : List.of(CanvasJson.text(w.entities.get(typeId), "defineViewId"),
                    CanvasJson.text(w.entities.get(typeId), "designViewId"))) {
                AbModelWorker.ViewCtx v = w.view(viewId);
                if (v == null) {
                    continue;
                }
                for (JsonNode cell : v.cells) {
                    JsonNode lengthEntity = w.entities.get(CanvasJson.text(cell, "data"));
                    if (!"SETTING-MEMBER".equals(CanvasJson.text(cell, "type"))
                            || lengthEntity == null
                            || !"length".equals(CanvasJson.text(lengthEntity, "supplementType"))) {
                        continue;
                    }
                    String lengthEid = CanvasJson.text(cell, "data");
                    if (lengthEid.isEmpty() || !seen.add(lengthEid)) {
                        continue;
                    }
                    // 长度图元的归属链：入向 exhibition/composition（或 proxy）到集合成员图元
                    String source = w.pathSourceOf(v, CanvasJson.text(cell, "id"));
                    while (!source.isEmpty()) {
                        JsonNode srcCell = v.cell(source);
                        String collMemberId = srcCell == null ? "" : CanvasJson.text(srcCell, "data");
                        JsonNode collEntity = w.entities.get(collMemberId);
                        boolean isCollectionMember = collEntity != null
                                && ("COMPOSE-MEMBER".equals(CanvasJson.text(collEntity, "type"))
                                || "ATTRIBUTE-MEMBER".equals(CanvasJson.text(collEntity, "type")))
                                && CanvasJson.flag(collEntity, "isCollection")
                                && typeId.equals(w.memberOwner.get(collMemberId));
                        if (isCollectionMember) {
                            out.add(new LengthMemberIR(collMemberId, lengthEid,
                                    lengthEntity == null ? CanvasJson.text(cell, "label") : CanvasJson.text(lengthEntity, "label")));
                            break;
                        }
                        source = w.pathSourceOf(v, source);
                    }
                }
            }
            return out;
        }
        List<ControlRuleIR> parseControlRules(String typeId) {
            List<ControlRuleIR> rules = new ArrayList<>();
            List<JsonNode> controlEdges = new ArrayList<>();
            Map<String, AbModelWorker.ViewCtx> edgeView = new HashMap<>();
            for (String viewId : List.of(CanvasJson.text(w.entities.get(typeId), "defineViewId"),
                    CanvasJson.text(w.entities.get(typeId), "designViewId"))) {
                AbModelWorker.ViewCtx v = w.view(viewId);
                if (v == null) {
                    continue;
                }
                for (JsonNode edge : v.cells) {
                    if ("LINK".equals(CanvasJson.text(edge, "type")) && "control".equals(w.linkType(edge))) {
                        controlEdges.add(edge);
                        edgeView.put(CanvasJson.text(edge, "id"), v);
                    }
                }
            }
            if (controlEdges.isEmpty()) {
                return List.of();
            }
            controlEdges.sort(java.util.Comparator.comparing(edge -> CanvasJson.text(edge, "id")));
            int memberBit = 0;
            int processBit = 0;
            for (JsonNode edge : controlEdges) {
                AbModelWorker.ViewCtx v = edgeView.get(CanvasJson.text(edge, "id"));
                JsonNode source = v.source(edge);
                JsonNode target = v.target(edge);
                if (source == null || target == null || !"STATE".equals(CanvasJson.text(source, "type"))) {
                    continue;
                }
                String stateEntityId = CanvasJson.text(source, "data");
                String enumId = w.enumOfState.getOrDefault(stateEntityId, "");
                String enumMemberId = enumId.isEmpty() ? "" : enumMemberIdOfType(typeId, enumId);
                if (enumMemberId.isEmpty()) {
                    continue;
                }
                String label = CanvasJson.text(w.entities.get(stateEntityId), "label");
                if (label.isEmpty()) {
                    label = CanvasJson.text(source, "label");
                }
                String targetData = CanvasJson.text(target, "data");
                if (targetData.isEmpty()) {
                    continue;
                }
                if (w.isProcessCell(target)) {
                    rules.add(new ControlRuleIR(enumMemberId, List.of(label), "PROCESS", targetData, processBit++));
                } else {
                    rules.add(new ControlRuleIR(enumMemberId, List.of(label), "MEMBER", targetData, memberBit++));
                }
            }
            return rules;
        }
        String enumMemberIdOfType(String typeId, String enumId) {
            for (String memberId : w.typeMembers.getOrDefault(typeId, List.of())) {
                JsonNode member = w.entities.get(memberId);
                if (member != null && "ENUM".equals(CanvasJson.text(member, "typeRange"))
                        && enumId.equals(w.refTypeIdOf(member))) {
                    return memberId;
                }
            }
            return "";
        }
        String hostEnumMemberId(String ownerTypeId, String enumId) {
            String typeId = ownerTypeId;
            int depth = 0;
            while (!typeId.isEmpty() && w.entities.containsKey(typeId) && depth++ < 16) {
                String memberId = enumMemberIdOfType(typeId, enumId);
                if (!memberId.isEmpty()) {
                    return memberId;
                }
                JsonNode typeEntity = w.entities.get(typeId);
                List<String> parents = resolveParentIds(typeId, typeEntity);
                typeId = parents.isEmpty() ? "" : parents.get(0);
            }
            return "";
        }
        void auditOrphanSemanticLinks() {
            Set<String> semanticShapes = Set.of("edge-condition", "edge-agent", "edge-invocation-self",
                    "edge-control", "edge-overtime-exception", "edge-undertime-exception");
            Set<String> semanticLinkTypes = Set.of("condition", "agent", "invocation-self",
                    "control", "overtime-exception", "undertime-exception");
            for (Map.Entry<String, List<JsonNode>> viewEntry : w.rawViews.entrySet()) {
                String viewId = viewEntry.getKey();
                Set<String> cellIds = new HashSet<>();
                for (JsonNode cell : viewEntry.getValue()) {
                    cellIds.add(CanvasJson.text(cell, "id"));
                }
                for (JsonNode cell : viewEntry.getValue()) {
                    if (!"LINK".equals(CanvasJson.text(cell, "type")) || !semanticShapes.contains(CanvasJson.text(cell, "shape"))) {
                        continue;
                    }
                    String sourceCell = CanvasJson.text(cell.path("source"), "cell");
                    String targetCell = CanvasJson.text(cell.path("target"), "cell");
                    boolean dangling = sourceCell.isEmpty() || targetCell.isEmpty()
                            || !cellIds.contains(sourceCell) || !cellIds.contains(targetCell);
                    if (!dangling) {
                        continue;
                    }
                    JsonNode linkEntity = w.entities.get(CanvasJson.text(cell, "data"));
                    String label = linkEntity == null ? CanvasJson.text(cell, "label") : CanvasJson.text(linkEntity, "label");
                    w.warnings.add("[PRS-WARN-002] 悬空语义连线: shape=" + CanvasJson.text(cell, "shape")
                            + ", label=" + label + ", viewId=" + viewId
                            + " 边端点不可解析（source=" + (sourceCell.isEmpty() ? "缺" : cellIds.contains(sourceCell) ? "有" : "缺")
                            + "/target=" + (targetCell.isEmpty() ? "缺" : cellIds.contains(targetCell) ? "有" : "缺")
                            + "），已安全跳过");
                }
            }
            for (Map.Entry<String, JsonNode> entry : w.entities.entrySet()) {
                JsonNode ent = entry.getValue();
                if (!"LINK".equals(CanvasJson.text(ent, "type"))) {
                    continue;
                }
                String lt = CanvasJson.text(ent, "linkType");
                if (!semanticLinkTypes.contains(lt) || CanvasJson.text(ent, "target").isEmpty()) {
                    continue;
                }
                boolean mounted = w.rawViews.values().stream().anyMatch(cells -> cells.stream().anyMatch(
                        cell -> "LINK".equals(CanvasJson.text(cell, "type")) && entry.getKey().equals(CanvasJson.text(cell, "data"))));
                if (!mounted) {
                    w.warnings.add("[PRS-WARN-002] 孤儿连线实体: id=" + entry.getKey() + ", linkType=" + lt
                            + ", label=" + CanvasJson.text(ent, "label") + " 未挂载到任何画布视图，已安全跳过");
                }
            }
        }
}
