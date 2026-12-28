package io.github.retried.dryguyessentials.twilightforest.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import twilightforest.entity.ChainBlock;

/** A thrown Block and Chain forgot its item when saved, and crashed on its next hit. Port of commit 6a285b997. */
@Mixin(ChainBlock.class)
public abstract class ChainBlockMixin extends ThrowableProjectile {
    @Shadow(remap = false)
    private ItemStack stack;

    private ChainBlockMixin(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        // Empty for a chain saved without this add-on.
        this.stack = ItemStack.of(tag.getCompound("BlockAndChainStack"));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (this.stack != null) {
            tag.put("BlockAndChainStack", this.stack.save(new CompoundTag()));
        }
    }
}
