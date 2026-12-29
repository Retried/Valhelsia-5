package io.github.retried.dryguyessentials.estrogen.mixin;

import dev.mayaqq.estrogen.registry.common.effects.EstrogenEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Only players have the attributes of the effect, but Estrogen sets them on every mob that gets it and throws an error. */
@Mixin(EstrogenEffect.class)
abstract class EstrogenEffectMixin {

    @Inject(method = "addAttributeModifiers", at = @At("HEAD"), cancellable = true)
    private void dryguy_essentials$onlyPlayers(LivingEntity entity, AttributeMap attributes, int amplifier, CallbackInfo ci) {
        if (!(entity instanceof Player)) {
            ci.cancel();
        }
    }
}
