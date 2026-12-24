package io.github.retried.effortlessbuildingfix.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/**
 * While a build mode is active, Effortless Building asks the held block every tick which state it would be placed in,
 * and says that nobody is placing it (player = null). Blocks that look at the player without a null check, such as
 * Twilight Forest's SpiralBrickBlock, then crash the game. This code only runs on the client, for the local player,
 * so return that player.
 */
@Pseudo
@Mixin(targets = "nl.requios.effortlessbuilding.utilities.MyPlaceContext", remap = false)
public abstract class MyPlaceContextMixin {

    /** Overrides UseOnContext.getPlayer (SRG name). */
    public Player m_43723_() {
        return Minecraft.m_91087_().f_91074_;
    }
}
