package io.github.retried.dryguyessentials.tradelist;

import java.lang.ref.WeakReference;
import jeresources.compatibility.CompatBase;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** A villager that exists only so that trades can read its level and position. It is never added to the world. */
public final class TradeEntity {
    private static WeakReference<Level> level = new WeakReference<>(null);
    private static WeakReference<Entity> villager = new WeakReference<>(null);

    private TradeEntity() {
    }

    public static synchronized Entity get() {
        Level current = CompatBase.getLevel();
        Entity entity = villager.get();
        if (entity == null || level.get() != current) {
            entity = EntityType.VILLAGER.create(current);
            level = new WeakReference<>(current);
            villager = new WeakReference<>(entity);
        }
        return entity;
    }
}
