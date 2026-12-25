package net.minecraft.world.level;

import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.phys.AABB;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public abstract class Level {
    public Player m_45930_(Entity entity, double distance) { // getNearestPlayer
        return null;
    }

    public MinecraftServer m_7654_() { // getServer
        return null;
    }

    public ResourceKey<Level> m_46472_() { // dimension
        return null;
    }

    public <T extends Entity> List<T> m_6443_(Class<T> type, AABB area, Predicate<? super T> filter) { // getEntitiesOfClass
        return null;
    }

    public int m_141937_() { // getMinBuildHeight
        return 0;
    }

    public int m_151558_() { // getMaxBuildHeight
        return 0;
    }
}
