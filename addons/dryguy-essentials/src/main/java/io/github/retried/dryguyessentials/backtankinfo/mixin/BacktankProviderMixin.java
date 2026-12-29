package io.github.retried.dryguyessentials.backtankinfo.mixin;

import com.simibubi.create.content.equipment.armor.BacktankBlockEntity;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Create 0.5.1 keeps only the level of the Capacity enchantment, not the whole list that Jade Addons asks for. */
@Pseudo
@Mixin(targets = "snownee.jade.addon.create.BacktankProvider", remap = false)
public abstract class BacktankProviderMixin {

    @Redirect(
            method = "appendServerData",
            at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/equipment/armor/BacktankBlockEntity;getEnchantmentTag()Lnet/minecraft/nbt/ListTag;"))
    private ListTag dryguy$enchantments(BacktankBlockEntity backtank) {
        ListTag enchantments = new ListTag();
        int level = ((BacktankBlockEntityAccessor) backtank).dryguy$capacityEnchantLevel();
        if (level > 0) {
            enchantments.add(EnchantmentHelper.storeEnchantment(new ResourceLocation("create", "capacity"), level));
        }
        return enchantments;
    }
}
