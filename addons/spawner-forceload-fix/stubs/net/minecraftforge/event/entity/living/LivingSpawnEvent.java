package net.minecraftforge.event.entity.living;

import net.minecraft.world.entity.Mob;
import net.minecraftforge.eventbus.api.Event;

public class LivingSpawnEvent extends Event {
    public Mob getEntity() {
        return null;
    }

    public static class AllowDespawn extends LivingSpawnEvent {
    }
}
