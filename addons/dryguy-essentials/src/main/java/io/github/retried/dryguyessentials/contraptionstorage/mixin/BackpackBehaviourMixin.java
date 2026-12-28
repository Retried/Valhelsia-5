package io.github.retried.dryguyessentials.contraptionstorage.mixin;

import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.items.ItemHandlerHelper;
import net.smartercontraptionstorage.AddActor.BackpackBehaviour;
import net.smartercontraptionstorage.AddActor.ToolboxBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * When only a part of a stack fitted into the contraption, the magnet upgrade left the whole stack on the ground, so the
 * part that fitted was duplicated.
 */
@Mixin(value = BackpackBehaviour.class, remap = false)
public abstract class BackpackBehaviourMixin {
    @Inject(method = "magnetTick", at = @At("HEAD"), cancellable = true)
    private void dryguy$pickUp(MovementContext context, int radius, CallbackInfo ci) {
        ci.cancel();
        if (context.world.isClientSide) {
            return;
        }
        // The same area as in the mod.
        AABB area = new AABB(ToolboxBehaviour.getEntityPos(context)).contract(1, 1, 1).inflate(radius);
        for (ItemEntity entity : context.world.getEntitiesOfClass(ItemEntity.class, area)) {
            ItemStack stack = entity.getItem();
            ItemStack left = ItemHandlerHelper.insertItem(context.contraption.getSharedInventory(), stack.copy(), false);
            if (left.isEmpty()) {
                entity.discard();
            } else if (left.getCount() < stack.getCount()) {
                entity.setItem(left);
            }
        }
    }
}
