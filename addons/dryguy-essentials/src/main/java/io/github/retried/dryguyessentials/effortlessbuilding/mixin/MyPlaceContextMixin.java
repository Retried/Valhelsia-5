package io.github.retried.dryguyessentials.effortlessbuilding.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import nl.requios.effortlessbuilding.utilities.MyPlaceContext;
import org.spongepowered.asm.mixin.Mixin;

/**
 * In a build mode, the client asks the held block every tick how it would be placed and says that nobody is placing it.
 * Blocks that expect a player, such as Twilight Forest's spiral bricks, then crashed the game. Only the client does this,
 * always for its own player.
 */
@Mixin(MyPlaceContext.class)
public abstract class MyPlaceContextMixin extends BlockPlaceContext {
    private MyPlaceContextMixin(BlockPlaceContext context) {
        super(context);
    }

    @Override
    public Player getPlayer() {
        return Minecraft.getInstance().player;
    }
}
