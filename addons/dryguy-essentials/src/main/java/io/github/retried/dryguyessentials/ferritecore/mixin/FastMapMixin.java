package io.github.retried.dryguyessentials.ferritecore.mixin;

import malte0811.ferritecore.fastmap.FastMap;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * A mod that sets a block property to a value of the wrong type gets Minecraft's normal "not an allowed value" error
 * again, instead of a wrong block or a ClassCastException.
 */
@Mixin(value = FastMap.class, remap = false)
public abstract class FastMapMixin {
    @Inject(method = "withUnsafe", at = @At("HEAD"), cancellable = true)
    private void ferritecorefix$rejectWrongType(int index, Property<?> property, Object value, CallbackInfoReturnable<Object> cir) {
        if (!property.getValueClass().isInstance(value)) {
            cir.setReturnValue(null);
        }
    }
}
