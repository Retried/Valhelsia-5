package io.github.retried.dryguyessentials.twilightforest.mixin.client;

import io.github.retried.dryguyessentials.twilightforest.StunlessNaga;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.client.model.entity.NagaModel;

/** The head turns red before a charge that a shield cannot stop. */
@Mixin(NagaModel.class)
public abstract class NagaModelMixin {
    @Unique
    private float twilightforestfix$redOverlay;

    @Inject(method = "setupAnim", at = @At("HEAD"))
    private void twilightforestfix$readOverlay(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        this.twilightforestfix$redOverlay = entity instanceof StunlessNaga naga ? naga.twilightforestfix$redOverlay() : 0.0F;
    }

    @ModifyVariable(method = "renderToBuffer", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private float twilightforestfix$lessGreen(float green) {
        return green - this.twilightforestfix$redOverlay;
    }

    @ModifyVariable(method = "renderToBuffer", at = @At("HEAD"), argsOnly = true, ordinal = 2)
    private float twilightforestfix$lessBlue(float blue) {
        return blue - this.twilightforestfix$redOverlay;
    }
}
