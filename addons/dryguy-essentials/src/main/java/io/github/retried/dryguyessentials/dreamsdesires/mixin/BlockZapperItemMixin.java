package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uwu.lopyluna.create_dd.content.items.equipment.block_zapper.BlockZapperItem;

@Mixin(BlockZapperItem.class)
public abstract class BlockZapperItemMixin {
    @Shadow(remap = false)
    public abstract int getSpeedModifier(CompoundTag nbt);

    @Shadow(remap = false)
    public abstract int getRangeModifier(CompoundTag nbt);

    @Shadow(remap = false)
    public abstract boolean getSizeModifier(CompoundTag nbt);

    @Shadow(remap = false)
    public abstract boolean getBreakerModifier(CompoundTag nbt);

    /**
     * The second hardness upgrade is a netherite ingot, but the zapper looked for obsidian in the other hand. Neither worked,
     * so the third upgrade was out of reach too.
     */
    @Redirect(method = "use", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC,
            target = "Lnet/minecraft/world/item/Items;OBSIDIAN:Lnet/minecraft/world/item/Item;"))
    private Item dryguy$acceptNetherite() {
        return Items.NETHERITE_INGOT;
    }

    /** The first hardness upgrade was applied for free before the zapper checked that it has all the other upgrades. */
    @Inject(method = "upgradeHardnessModifier", at = @At("HEAD"), cancellable = true, remap = false)
    private void dryguy$checkOtherUpgrades(CompoundTag nbt, int level, CallbackInfoReturnable<Boolean> cir) {
        if (level == 1 && !(getSpeedModifier(nbt) == 3 && getRangeModifier(nbt) == 3
                && getSizeModifier(nbt) && getBreakerModifier(nbt))) {
            cir.setReturnValue(false);
        }
    }
}
