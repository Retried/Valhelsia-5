package io.github.retried.dryguyessentials.shipdeletion.mixin;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import java.util.HashSet;
import java.util.Set;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * When a ship disappears, the physics thread walks over the pairs of bodies that do not collide with each other and
 * removes them from the same set. With two or more pairs, as on a vehicle with two Trackwork sprockets, the thread died
 * with a ConcurrentModificationException and the world froze for good. Now it walks over a copy.
 *
 * <p>The class is obfuscated, so its name belongs to one version of Valkyrien Skies. See the range in mods.toml.
 */
@Mixin(targets = "org.valkyrienskies.core.impl.shadow.FN", remap = false)
public abstract class PhysicsStageMixin {
    @Redirect(method = "b(Lorg/valkyrienskies/core/impl/shadow/FG;)V", at = @At(value = "INVOKE",
            target = "Lit/unimi/dsi/fastutil/longs/Long2ObjectMap;get(J)Ljava/lang/Object;"))
    private Object dryguy$copyPairs(Long2ObjectMap<?> map, long body) {
        Object value = map.get(body);
        return value instanceof Set<?> pairs ? new HashSet<>(pairs) : value;
    }
}
