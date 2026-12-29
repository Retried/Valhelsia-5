package io.github.retried.dryguyessentials.malumparticles;

import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * Malum was compiled against a Lodestone that kept the particles of the screen in a HashMap. Newer versions keep them in
 * their own class, and an item draws them in spawnEarlyParticles instead of spawnParticles. The rest did not change, so
 * the old names are replaced with the new ones.
 */
public final class ParticleTypes {
    private static final String OLD = "java/util/HashMap";
    private static final String NEW = "team/lodestar/lodestone/systems/particle/screen/ScreenParticleHolder";
    private static final Set<String> METHODS = Set.of("create", "spawnParticles", "spawnSpiritShardScreenParticles");

    private ParticleTypes() {
    }

    public static void update(ClassNode target) {
        for (MethodNode method : target.methods) {
            boolean takesParticles = METHODS.contains(method.name) && method.desc.contains(OLD);
            if (takesParticles) {
                method.name = newName(method.name);
                method.desc = method.desc.replace(OLD, NEW);
                method.signature = null;
                method.localVariables = null;
            }
            for (AbstractInsnNode instruction : method.instructions) {
                if (instruction instanceof FieldInsnNode field && field.name.equals("EARLY_PARTICLES")) {
                    field.desc = field.desc.replace(OLD, NEW);
                } else if (instruction instanceof MethodInsnNode call && METHODS.contains(call.name)) {
                    if (call.desc.contains(OLD)) {
                        call.name = newName(call.name);
                        call.desc = call.desc.replace(OLD, NEW);
                    }
                } else if (instruction instanceof FrameNode frame && takesParticles) {
                    replaceType(frame.local);
                    replaceType(frame.stack);
                }
            }
        }
    }

    private static String newName(String name) {
        return name.equals("spawnParticles") ? "spawnEarlyParticles" : name;
    }

    private static void replaceType(List<Object> types) {
        if (types != null) {
            types.replaceAll(type -> OLD.equals(type) ? NEW : type);
        }
    }
}
