package io.github.retried.dryguyessentials.milkcauldron.mixin;

import com.teamabnormals.neapolitan.core.other.NeapolitanCauldronInteractions;
import java.util.Map;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.world.item.Item;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Neapolitan 4.1 moved the list of what can be done with a cauldron of milk. */
@Pseudo
@Mixin(targets = "com.rosemods.windswept.integration.neapolitan.WindsweptMilkCauldronInteractions", remap = false)
public abstract class WindsweptMilkCauldronInteractionsMixin {

    @Redirect(
            method = "registerCauldronInteractions",
            at = @At(value = "FIELD", target = "Lcom/teamabnormals/neapolitan/common/block/MilkCauldronBlock;MILK:Ljava/util/Map;", opcode = Opcodes.GETSTATIC))
    private static Map<Item, CauldronInteraction> dryguy$milkInteractions() {
        return NeapolitanCauldronInteractions.MILK.map();
    }
}
