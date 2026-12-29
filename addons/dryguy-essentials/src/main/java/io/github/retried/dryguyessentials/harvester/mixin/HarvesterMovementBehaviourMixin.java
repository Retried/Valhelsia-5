package io.github.retried.dryguyessentials.harvester.mixin;

import com.simibubi.create.content.contraptions.actors.harvester.HarvesterMovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.infrastructure.config.AllConfigs;
import io.github.retried.dryguyessentials.harvester.HarvestedCrops;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

/** Adds the crops from HarvestedCrops, unless the server turned replanting off in the config of Create. */
@Mixin(value = HarvesterMovementBehaviour.class, remap = false)
public abstract class HarvesterMovementBehaviourMixin implements MovementBehaviour {

    /**
     * Uses the block that Create has already read, not the one in the world: in a claim that the contraption may not
     * touch, Open Parties and Claims puts bedrock there.
     */
    @Inject(
            method = "visitNewPosition",
            at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/contraptions/actors/harvester/HarvesterMovementBehaviour;isValidCrop(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z"),
            locals = LocalCapture.CAPTURE_FAILSOFT,
            cancellable = true)
    private void dryguy$harvestCrop(MovementContext context, BlockPos pos, CallbackInfo ci, Level world, BlockState stateVisited) {
        if (AllConfigs.server().kinetics.harvesterReplants.get()
                && HarvestedCrops.harvest(context, pos, stateVisited, stack -> dropItem(context, stack))) {
            ci.cancel();
        }
    }
}
