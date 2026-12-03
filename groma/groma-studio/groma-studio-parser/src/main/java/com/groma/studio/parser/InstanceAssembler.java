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
 * 实例与装配协作层（1202-7 架构收割：parser 拆分阶段 1）——命名实例/集合字面量装配、关联类型、模块 IR 组装
 * 与视图图导出。行为与拆分前逐字节一致。
 */
final class InstanceAssembler {

    private final AbModelWorker w;

    private final TypeMemberHarvester harvester;

    InstanceAssembler(AbModelWorker w, TypeMemberHarvester harvester) {
        this.w = w;
        this.harvester = harvester;
    }

        List<InstanceIR> buildInstances() {
            List<InstanceIR> instances = new ArrayList<>();
            for (String eid : w.entities.keySet()) {
                JsonNode entity = w.entities.get(eid);
                if (!"INSTANCE".equals(CanvasJson.text(entity, "type"))) {
                    continue;
                }
                String typeId = CanvasJson.text(entity, "instanceTypeEntityId");
                if (typeId.isEmpty()) {
                    typeId = CanvasJson.text(entity, "typeEntityId");
                }
                AbModelWorker.ViewCtx view = w.view(CanvasJson.text(entity, "defineViewId"));
                JsonNode root = null;
                if (view != null) {
                    for (JsonNode cell : view.cells) {
                        if ("INSTANCE".equals(CanvasJson.text(cell, "type")) && eid.equals(CanvasJson.text(cell, "data"))) {
                            root = cell;
                            break;
                        }
                    }
                }
                ValueSpec spec;
                if (CanvasJson.flag(entity, "isCollection")) {
                    // 数组 / 映射实例：元素经 ARRAY-ELEMENT / MAP-ELEMENT 的“成员”引用其他命名实例
                    spec = root == null ? new ListSpec(List.of()) : collectionSpec(view, root, CanvasJson.text(entity, "containerType"));
                } else {
                    spec = root == null
                            ? new ObjectSpec(typeId, Map.of())
                            : new ObjectSpec(typeId, objectMembers(view, root));
                }
                instances.add(new InstanceIR(eid, CanvasJson.text(entity, "label"), typeId, spec));
            }
            // 场景自身：场景设计视图里的组成成员即场景对象的成员取值
            for (String sceneId : w.sceneIds) {
                JsonNode scene = w.entities.get(sceneId);
                AbModelWorker.ViewCtx view = w.view(CanvasJson.text(scene, "designViewId"));
                Map<String, ValueSpec> members = new LinkedHashMap<>();
                if (view != null) {
                    List<JsonNode> memberCells = new ArrayList<>();
                    for (JsonNode cell : view.cells) {
                        JsonNode entity = w.entities.get(CanvasJson.text(cell, "data"));
                        if (entity != null && "COMPOSE-MEMBER".equals(CanvasJson.text(entity, "type"))
                                && sceneId.equals(CanvasJson.text(entity, "typeEntityId"))) {
                            memberCells.add(cell);
                        }
                    }
                    memberCells.sort(CanvasJson.CELL_ORDER);
                    for (JsonNode cell : memberCells) {
                        members.putIfAbsent(CanvasJson.text(cell, "data"), valueSpecOf(view, cell));
                    }
                }
                instances.add(new InstanceIR("scene:" + sceneId, CanvasJson.text(scene, "label"), sceneId,
                        new ObjectSpec(sceneId, members)));
            }
            return instances;
        }
        Map<String, ValueSpec> objectMembers(AbModelWorker.ViewCtx view, JsonNode container) {
            Map<String, ValueSpec> members = new LinkedHashMap<>();
            List<JsonNode> memberCells = new ArrayList<>();
            for (JsonNode edge : view.outgoing(CanvasJson.text(container, "id"))) {
                String linkType = w.linkType(edge);
                JsonNode target = view.target(edge);
                if (("exhibition".equals(linkType) || "composition".equals(linkType)) && target != null
                        && !w.isProcessCell(target) && !"NOTE".equals(CanvasJson.text(target, "type"))) {
                    memberCells.add(target);
                }
            }
            memberCells.sort(CanvasJson.CELL_ORDER);
            for (JsonNode cell : memberCells) {
                members.putIfAbsent(CanvasJson.text(cell, "data"), valueSpecOf(view, cell));
            }
            return members;
        }
        ValueSpec valueSpecOf(AbModelWorker.ViewCtx view, JsonNode cell) {
            JsonNode entity = w.entities.get(CanvasJson.text(cell, "data"));
            String reference = CanvasJson.text(cell, "instanceEntityId");
            if (reference.isEmpty() && entity != null) {
                reference = CanvasJson.text(entity, "instanceEntityId");
            }
            List<JsonNode> elements = new ArrayList<>();
            List<JsonNode> inline = new ArrayList<>();
            for (JsonNode edge : view.outgoing(CanvasJson.text(cell, "id"))) {
                if (!"composition".equals(w.linkType(edge))) {
                    continue;
                }
                JsonNode child = view.target(edge);
                if (child == null) {
                    continue;
                }
                String childType = CanvasJson.text(child, "type");
                if ("MAP-ELEMENT".equals(childType) || "ARRAY-ELEMENT".equals(childType)) {
                    elements.add(child);
                } else if (!w.isProcessCell(child)) {
                    inline.add(child);
                }
            }
            if (!elements.isEmpty()) {
                return collectionSpec(view, cell, CanvasJson.text(entity, "containerType"));
            }
            if (!reference.isEmpty()) {
                String typeId = (entity != null && "DEFINE".equals(CanvasJson.text(entity, "typeRange")))
                        ? w.refTypeIdOf(entity) : (entity == null ? "" : CanvasJson.text(entity, "instanceTypeEntityId"));
                return new RefSpec(reference, typeId);
            }
            if (!inline.isEmpty()) {
                String typeId = entity == null ? "" : w.refTypeIdOf(entity);
                Map<String, ValueSpec> nested = new LinkedHashMap<>();
                for (JsonNode child : inline) {
                    nested.put(CanvasJson.text(child, "data"), valueSpecOf(view, child));
                }
                return new ObjectSpec(typeId, nested);
            }
            String raw = CanvasJson.text(cell, "defaultValue");
            if (raw.isEmpty() && entity != null) {
                raw = CanvasJson.text(entity, "defaultValue");
            }
            if (!raw.isEmpty()) {
                return new ScalarSpec(raw, entity == null ? "string" : CanvasJson.text(entity, "fieldType"));
            }
            return NullSpec.INSTANCE;
        }
        ValueSpec collectionSpec(AbModelWorker.ViewCtx view, JsonNode container, String containerType) {
            List<JsonNode> elements = new ArrayList<>();
            for (JsonNode edge : view.outgoing(CanvasJson.text(container, "id"))) {
                if (!"composition".equals(w.linkType(edge))) {
                    continue;
                }
                JsonNode child = view.target(edge);
                if (child != null && ("MAP-ELEMENT".equals(CanvasJson.text(child, "type")) || "ARRAY-ELEMENT".equals(CanvasJson.text(child, "type")))) {
                    elements.add(child);
                }
            }
            elements.sort(CanvasJson.ELEMENT_ORDER);
            boolean map = "map".equals(containerType) || elements.stream().anyMatch(e -> "MAP-ELEMENT".equals(CanvasJson.text(e, "type")));
            if (map) {
                Map<String, ValueSpec> entries = new LinkedHashMap<>();
                for (JsonNode element : elements) {
                    String[] pair = elementLabelPair(element);
                    entries.put(pair[0], elementValue(view, element));
                }
                return new MapSpec(entries);
            }
            List<ValueSpec> items = new ArrayList<>();
            for (JsonNode element : elements) {
                items.add(elementValue(view, element));
            }
            return new ListSpec(items);
        }
        String[] elementLabelPair(JsonNode element) {
            String label = CanvasJson.text(element, "label");
            int hash = label.indexOf('#');
            return hash > 0 ? new String[] {label.substring(0, hash), label.substring(hash + 1)}
                    : new String[] {label, ""};
        }
        ValueSpec elementValue(AbModelWorker.ViewCtx view, JsonNode element) {
            for (JsonNode edge : view.outgoing(CanvasJson.text(element, "id"))) {
                if (!"composition".equals(w.linkType(edge))) {
                    continue;
                }
                JsonNode child = view.target(edge);
                if (child != null && !w.isProcessCell(child)) {
                    return valueSpecOf(view, child);
                }
            }
            String raw = CanvasJson.text(element, "defaultValue");
            JsonNode entity = w.entities.get(CanvasJson.text(element, "data"));
            return raw.isEmpty() ? NullSpec.INSTANCE
                    : new ScalarSpec(raw, entity == null ? "string" : CanvasJson.text(entity, "fieldType"));
        }
        List<AssocTypeIR> buildAssocTypes() {
            List<AssocTypeIR> out = new ArrayList<>();
            for (String assocId : w.assocTypeIds) {
                JsonNode assoc = w.entities.get(assocId);
                AbModelWorker.ViewCtx view = w.view(CanvasJson.text(assoc, "designViewId"));
                if (view == null) {
                    continue;
                }
                for (JsonNode edge : view.cells) {
                    if (!"LINK".equals(CanvasJson.text(edge, "type")) || !"bidirectional-tagged".equals(w.linkType(edge))) {
                        continue;
                    }
                    JsonNode leftCell = view.source(edge);
                    JsonNode rightCell = view.target(edge);
                    JsonNode left = w.entities.get(CanvasJson.text(leftCell, "data"));
                    JsonNode right = w.entities.get(CanvasJson.text(rightCell, "data"));
                    JsonNode linkEntity = w.entities.get(CanvasJson.text(edge, "data"));
                    out.add(new AssocTypeIR(
                            assocId, CanvasJson.text(assoc, "label"),
                            CanvasJson.text(leftCell, "data"), CanvasJson.text(left, "label"), w.refTypeIdOf(left),
                            CanvasJson.text(rightCell, "data"), CanvasJson.text(right, "label"), w.refTypeIdOf(right),
                            CanvasJson.text(linkEntity, "constraint1"), CanvasJson.text(linkEntity, "constraint2"),
                            CanvasJson.text(linkEntity, "linkLabel1"), CanvasJson.text(linkEntity, "linkLabel2")));
                }
            }
            return out;
        }
        GromaModuleIR assemble(CompilePlanIR plan) {
            List<GromaModuleIR.ConstantIR> constants = new ArrayList<>();
            for (String eid : w.entities.keySet()) {
                JsonNode entity = w.entities.get(eid);
                if ("CONSTANT".equals(CanvasJson.text(entity, "type")) && !CanvasJson.BUILTIN_TOOL_TOPS.contains(w.treeTop.getOrDefault(eid, ""))) {
                    String label = CanvasJson.text(entity, "label");
                    if (label.startsWith("定值") && !CanvasJson.text(entity, "alias").isEmpty()) {
                        label = CanvasJson.text(entity, "alias");
                    }
                    constants.add(new GromaModuleIR.ConstantIR(eid, label, legacyFieldType(w.slotType(entity)),
                            CanvasJson.text(entity, "defaultValue"), CanvasJson.text(entity, "unit")));
                }
            }
            List<GromaModuleIR.EnumIR> enums = new ArrayList<>();
            for (String enumId : w.enumStates.keySet()) {
                enums.add(new GromaModuleIR.EnumIR(enumId, CanvasJson.text(w.entities.get(enumId), "label"), w.enumStates.get(enumId),
                        w.enumInitial.getOrDefault(enumId, "")));
            }
            List<GromaModuleIR.TypeIR> domainTypes = new ArrayList<>();
            List<GromaModuleIR.ProcessIR> independentProcesses = new ArrayList<>();
            for (TypeDefIR type : plan.types()) {
                List<GromaModuleIR.FieldIR> fields = new ArrayList<>();
                List<GromaModuleIR.TriggerBindingIR> noTriggers = List.of();
                for (MemberIR member : type.members()) {
                    fields.add(new GromaModuleIR.FieldIR(
                            member.entityId(), member.zhName(), legacyFieldType(w.slotType(member.entityId())),
                            member.typeRange(), member.collection(), false, member.unit(), member.minValue(),
                            member.maxValue(), member.defaultValue(), noTriggers));
                }
                List<GromaModuleIR.ProcessIR> methods = new ArrayList<>();
                for (ProcessDefIR def : plan.processDefs()) {
                    if (type.entityId().equals(def.ownerTypeId())) {
                        methods.add(toProcessIR(def, plan.configuredStepMs()));
                    }
                }
                domainTypes.add(new GromaModuleIR.TypeIR(type.entityId(), type.zhName(), type.description(), type.essence(),
                        type.primaryParentId().isEmpty() ? null : type.primaryParentId(), List.of(), fields, methods));
            }
            for (ProcessDefIR def : plan.processDefs()) {
                if ("INDEPENDENT".equals(def.ownerKind())) {
                    independentProcesses.add(toProcessIR(def, plan.configuredStepMs()));
                }
            }
            List<GromaModuleIR.SceneIR> scenes = new ArrayList<>();
            for (String sceneId : w.sceneIds) {
                JsonNode scene = w.entities.get(sceneId);
                List<GromaModuleIR.SceneMemberIR> initMembers = new ArrayList<>();
                for (MemberIR member : memberIRsOf(plan, sceneId)) {
                    Map<String, String> overrides = new LinkedHashMap<>();
                    if (!member.defaultValue().isEmpty()) {
                        overrides.put("defaultValue", member.defaultValue());
                    }
                    String reference = instanceReferenceOf(plan, sceneId, member.entityId());
                    if (!reference.isEmpty()) {
                        overrides.put("instance", reference);
                    }
                    String memberType = member.refTypeId().isEmpty() ? member.fieldType() : member.refTypeId();
                    initMembers.add(new GromaModuleIR.SceneMemberIR(member.entityId(), member.zhName(), memberType, overrides));
                }
                List<String> defaultStartOperators = new ArrayList<>();
                List<String> defaultStartProcesses = new ArrayList<>();
                List<GromaModuleIR.ProcessIR> sceneLevel = new ArrayList<>();
                for (ProcessDefIR def : plan.processDefs()) {
                    if (!sceneId.equals(def.ownerTypeId())) {
                        continue;
                    }
                    GromaModuleIR.ProcessIR process = toProcessIR(def, plan.configuredStepMs());
                    sceneLevel.add(process);
                    boolean started = plan.defaultStarts().stream().anyMatch(ds -> ds.targetDefKey().equals(def.defKey())
                            && sceneId.equals(ds.typeId()));
                    if (started) {
                        (def.timeConsuming() ? defaultStartProcesses : defaultStartOperators).add(def.defKey());
                    }
                }
                scenes.add(new GromaModuleIR.SceneIR(
                        "tree:" + sceneId, sceneId, CanvasJson.text(scene, "label"), CanvasJson.text(scene, "defineViewId"),
                        CanvasJson.text(scene, "designViewId"), initMembers, defaultStartOperators, defaultStartProcesses, sceneLevel));
            }
            Map<String, GromaModuleIR.ViewGraphIR> views = new TreeMap<>();
            for (Map.Entry<String, List<JsonNode>> entry : w.rawViews.entrySet()) {
                views.put(entry.getKey(), toViewGraph(entry.getKey(), entry.getValue()));
            }
            String digest = CanvasJson.sha256Hex(w.bytesA) + ":" + CanvasJson.sha256Hex(w.bytesB);
            return new GromaModuleIR("2.0", w.modelId, "", w.modelLabel, w.modelVersion, digest, plan.configuredStepMs(),
                    constants, enums, domainTypes, independentProcesses, scenes, views, plan);
        }
        List<MemberIR> memberIRsOf(CompilePlanIR plan, String typeId) {
            for (TypeDefIR type : plan.types()) {
                if (typeId.equals(type.entityId())) {
                    return type.members();
                }
            }
            return List.of();
        }
        String instanceReferenceOf(CompilePlanIR plan, String sceneId, String memberId) {
            for (InstanceIR instance : plan.instances()) {
                if (("scene:" + sceneId).equals(instance.instanceId()) && instance.spec() instanceof ObjectSpec object) {
                    if (object.members().get(memberId) instanceof RefSpec ref) {
                        return ref.instanceId();
                    }
                }
            }
            return "";
        }
        String legacyFieldType(String placeholder) {
            if (GromaTypes.isEnum(placeholder) || GromaTypes.isEntity(placeholder)) {
                return placeholder.substring(placeholder.indexOf(':') + 1);
            }
            if (GromaTypes.isCollection(placeholder)) {
                return "Object";
            }
            return placeholder;
        }
        boolean selfInvoking(ProcessDefIR def) {
            AbModelWorker.ViewCtx view = w.view(def.designViewId());
            if (view == null) {
                return false;
            }
            for (JsonNode cell : view.cells) {
                if ("LINK".equals(CanvasJson.text(cell, "type")) && "invocation-self".equals(w.linkType(cell))) {
                    return true;
                }
            }
            return false;
        }
        GromaModuleIR.ProcessIR toProcessIR(ProcessDefIR def, long stepMs) {
            List<GromaModuleIR.ParamPortIR> inputs = new ArrayList<>();
            List<GromaModuleIR.ParamPortIR> outputs = new ArrayList<>();
            for (PortIR port : def.params()) {
                GromaModuleIR.ParamPortIR legacy = new GromaModuleIR.ParamPortIR(
                        port.entityId(), port.entityId(), port.zhName(), legacyFieldType(port.javaType()),
                        GromaTypes.isEnum(port.javaType()) ? "ENUM" : GromaTypes.isEntity(port.javaType()) ? "DEFINE" : "BASE",
                        port.nonnull(), "IN".equals(port.direction()), "", null, null, null);
                if ("IN".equals(port.direction()) || "IN_OUT".equals(port.direction())) {
                    inputs.add(legacy);
                }
                if ("OUT".equals(port.direction()) || "IN_OUT".equals(port.direction()) || "LOCAL".equals(port.direction())) {
                    outputs.add(legacy);
                }
            }
            List<GromaModuleIR.FieldIR> locals = new ArrayList<>();
            for (LocalVarIR local : def.locals()) {
                locals.add(new GromaModuleIR.FieldIR(local.entityId(), local.zhName(), legacyFieldType(local.javaType()),
                        "BASE", false, false, "", "", "", local.initLiteral(), List.of()));
            }
            List<GromaModuleIR.SubProcessStepIR> subSteps = new ArrayList<>();
            for (NodeIR node : def.nodes()) {
                if (!"CALL".equals(node.kind())) {
                    continue;
                }
                List<Integer> nextPcs = new ArrayList<>();
                for (NextIR next : node.nexts()) {
                    nextPcs.add(next.targetPc());
                }
                subSteps.add(new GromaModuleIR.SubProcessStepIR(node.pc(), node.cellId(), node.entityId(), node.zhName(),
                        node.calleeTimeConsuming(), node.firstStart(), false, nextPcs, null));
            }
            List<GromaModuleIR.PostActionIR> postActions = new ArrayList<>();
            for (NodeIR node : def.nodes()) {
                for (PostIR post : node.postActions()) {
                    postActions.add(new GromaModuleIR.PostActionIR(
                            "OUT_CHANGE".equals(post.kind()) ? "OUT_CHANGE" : post.kind(),
                            post.kind() + "@" + node.pc(), post.stateLabel(), 1.0D, ""));
                }
            }
            long period = def.accuracyMs() == null ? 1L : Math.max(1L, (def.accuracyMs() + stepMs - 1L) / stepMs);
            String singleton = def.singletonMode() == 3 ? "GLOBAL_SINGLETON"
                    : def.singletonMode() == 1 ? "OBJECT_SINGLETON" : "NONE";
            return new GromaModuleIR.ProcessIR(
                    def.entityId(), def.ownerTypeId(), def.zhName(), def.description(),
                    def.timeConsuming(), def.twinLocked(), def.asyncMode(), singleton, selfInvoking(def),
                    def.durationParamType(), def.timeNormal(), def.timeMin(), def.timeMax(), def.timeUnit(), period,
                    def.javaCode(), inputs, outputs, locals, subSteps, List.of(), List.of(), postActions,
                    !"SCENE".equals(def.ownerKind()), CanvasJson.text(w.entities.get(def.entityId()), "defineViewId"), def.designViewId());
        }
        GromaModuleIR.ViewGraphIR toViewGraph(String viewId, List<JsonNode> cells) {
            List<GromaModuleIR.NodeCellIR> nodes = new ArrayList<>();
            List<GromaModuleIR.EdgeCellIR> edges = new ArrayList<>();
            for (JsonNode cell : cells) {
                if ("LINK".equals(CanvasJson.text(cell, "type"))) {
                    String relation = w.linkType(cell);
                    if (!CanvasMappingTables.SHAPE_TO_RELATION.containsKey("edge-" + relation) && !relation.isEmpty()) {
                        if (w.warnings.stream().noneMatch(w -> w.contains("未注册的连线形状: " + relation))) {
                            w.warnings.add("[PRS-WARN-001] 未注册的连线形状: shape=edge-" + relation + ", viewId=" + viewId
                                    + "（按原样保留，不做语义编译）");
                        }
                    }
                    edges.add(new GromaModuleIR.EdgeCellIR(
                            CanvasJson.text(cell, "id"), CanvasJson.text(cell, "data"), relation,
                            CanvasJson.text(cell.path("source"), "cell"), CanvasJson.text(cell.path("target"), "cell"), CanvasJson.text(cell, "event")));
                } else {
                    JsonNode entity = w.entities.get(CanvasJson.text(cell, "data"));
                    nodes.add(new GromaModuleIR.NodeCellIR(
                            CanvasJson.text(cell, "id"), CanvasJson.text(cell, "data"), CanvasJson.text(cell, "type"), CanvasJson.text(cell, "shape"),
                            entity == null ? CanvasJson.text(cell, "label") : CanvasJson.text(entity, "label"),
                            CanvasJson.flag(cell, "defaultStart"), CanvasJson.flag(cell, "firstStart"), CanvasJson.flag(cell, "lastEnd"),
                            CanvasJson.doubleOf(cell, "x", 0.0D), CanvasJson.doubleOf(cell, "y", 0.0D)));
                }
            }
            return new GromaModuleIR.ViewGraphIR(viewId, viewId.startsWith("defineView"), nodes, edges);
        }
}
