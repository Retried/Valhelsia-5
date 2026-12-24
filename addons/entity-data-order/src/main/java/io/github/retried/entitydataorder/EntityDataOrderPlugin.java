package io.github.retried.entitydataorder;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.logging.ILogger;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The game numbers entity data (SynchedEntityData.defineId) in the order in which the class defines it, and sends only
 * the numbers. Mods add their data to vanilla classes with mixins, and Forge applies the mixins of mods that do not
 * depend on each other in an order that changes with the set of installed mods. The client and the server have
 * different sets, so the same number can mean different data, and entity updates fail with
 * "Invalid entity data item type".
 *
 * This runs after all mixins of a class and sorts the definitions added by mods by field name.
 */
public final class EntityDataOrderPlugin implements IMixinConfigPlugin {

    private static final ILogger LOGGER = MixinService.getService().getLogger("EntityDataOrder");
    private static final String DATA_CLASS = "net/minecraft/network/syncher/SynchedEntityData";
    /** SRG name of SynchedEntityData.defineId. */
    private static final String DEFINE_ID = "m_135353_";

    private final Map<String, Set<String>> vanillaFields = new HashMap<>();

    private record Definition(FieldInsnNode serializer, FieldInsnNode field) {
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        Set<String> names = new HashSet<>();
        for (FieldNode field : targetClass.fields) {
            names.add(field.name);
        }
        vanillaFields.put(targetClassName, names);
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        Set<String> vanilla = vanillaFields.remove(targetClassName);
        for (MethodNode method : targetClass.methods) {
            if (method.name.equals("<clinit>")) {
                sort(targetClassName, method, vanilla);
            }
        }
    }

    private static void sort(String className, MethodNode staticInit, Set<String> vanilla) {
        List<Definition> definitions = new ArrayList<>();
        for (AbstractInsnNode insn : staticInit.instructions) {
            if (!(insn instanceof MethodInsnNode call) || !call.owner.equals(DATA_CLASS) || !call.name.equals(DEFINE_ID)) {
                continue;
            }
            AbstractInsnNode before = previousCode(call);
            AbstractInsnNode after = nextCode(call);
            if (after instanceof FieldInsnNode field && field.getOpcode() == Opcodes.PUTSTATIC) {
                if (vanilla.contains(field.name)) {
                    continue;
                }
                if (before instanceof FieldInsnNode serializer && serializer.getOpcode() == Opcodes.GETSTATIC) {
                    definitions.add(new Definition(serializer, field));
                    continue;
                }
            }
            LOGGER.error("Unexpected entity data definition in {}, leaving the order unchanged", className);
            return;
        }
        if (definitions.size() < 2) {
            return;
        }

        // Copy the names first, because the instructions are overwritten in place.
        List<String[]> sorted = new ArrayList<>();
        for (Definition d : definitions) {
            sorted.add(new String[]{d.field.name, d.field.owner, d.field.desc, d.serializer.name, d.serializer.owner, d.serializer.desc});
        }
        List<String> oldOrder = sorted.stream().map(names -> names[0]).toList();
        sorted.sort(Comparator.comparing((String[] names) -> names[0]).thenComparing(names -> names[3]));

        for (int i = 0; i < definitions.size(); i++) {
            Definition d = definitions.get(i);
            String[] names = sorted.get(i);
            d.field.name = names[0];
            d.field.owner = names[1];
            d.field.desc = names[2];
            d.serializer.name = names[3];
            d.serializer.owner = names[4];
            d.serializer.desc = names[5];
        }
        LOGGER.info("{}: {} -> {}", className, oldOrder, sorted.stream().map(names -> names[0]).toList());
    }

    private static AbstractInsnNode previousCode(AbstractInsnNode insn) {
        do {
            insn = insn.getPrevious();
        } while (insn != null && insn.getOpcode() < 0);
        return insn;
    }

    private static AbstractInsnNode nextCode(AbstractInsnNode insn) {
        do {
            insn = insn.getNext();
        } while (insn != null && insn.getOpcode() < 0);
        return insn;
    }

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }
}
