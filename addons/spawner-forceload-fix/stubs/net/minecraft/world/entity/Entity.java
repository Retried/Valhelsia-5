package net.minecraft.world.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;

public abstract class Entity {
    public int f_19797_; // tickCount
    public Level f_19853_; // level

    public ChunkPos m_146902_() { // chunkPosition
        return null;
    }

    public EntityType<?> m_6095_() { // getType
        return null;
    }

    public double m_20280_(Entity other) { // distanceToSqr
        return 0;
    }

    public Entity m_20201_() { // getRootVehicle
        return null;
    }

    public void m_8127_() { // stopRiding
    }

    public CompoundTag getPersistentData() {
        return null;
    }
}
