package io.github.retried.dryguyessentials.shipclaims.mixin;

import io.github.retried.dryguyessentials.shipclaims.ShipClaims;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xaero.pac.common.server.IServerData;
import xaero.pac.common.server.claims.protection.ChunkProtection;

/** Protects ships in claims from players, mobs and explosions. */
@Mixin(value = ChunkProtection.class, remap = false)
public abstract class ChunkProtectionMixin {

    /**
     * Only the checks of a single block, entity or item. The checks that compare two places, such as those for Create and
     * for pistons, stay as they were: a ship with drills over a claim must still count as something from outside.
     */
    @ModifyArg(
            method = {
                    "onBlockInteraction(Lxaero/pac/common/server/IServerData;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;ZZ)Z",
                    "onEntityPlaceBlock(Lxaero/pac/common/server/IServerData;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lxaero/pac/common/server/player/config/api/v2/IPlayerConfigOptionSpecAPI;)Z",
                    "onEntityInteraction(Lxaero/pac/common/server/IServerData;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/InteractionHand;ZZZ)Z",
                    "onExplosionDetonate",
                    "applyItemAccessCheck",
                    "isOptionalItemException"
            },
            at = @At(value = "INVOKE", target = "Lxaero/pac/common/server/claims/IServerClaimsManager;get(Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/world/level/ChunkPos;)Lxaero/pac/common/claims/player/IPlayerChunkClaim;"),
            index = 1)
    private ChunkPos dryguy$chunkUnderShip(ResourceLocation dimension, ChunkPos chunk) {
        return ShipClaims.claimedChunk(dimension, chunk);
    }

    /** Not while sneaking, because that opens the menu that takes the ship apart. */
    @Inject(
            method = "onBlockInteraction(Lxaero/pac/common/server/IServerData;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;ZZ)Z",
            at = @At("HEAD"),
            cancellable = true)
    private void dryguy$allowSteering(IServerData<?, ?> serverData, BlockState state, Entity entity, InteractionHand hand, ItemStack heldItem,
            ServerLevel level, BlockPos pos, Direction direction, boolean breaking, boolean messages, CallbackInfoReturnable<Boolean> cir) {
        if (!breaking && state != null && state.is(ShipClaims.CONTROLS) && entity instanceof Player player && !player.isShiftKeyDown()
                && player.getMainHandItem().isEmpty() && ShipClaims.isOnShip(level, pos)) {
            cir.setReturnValue(false);
        }
    }
}
