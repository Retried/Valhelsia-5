package io.github.retried.dryguyessentials.entitydata.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.Parrot;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.monster.Stray;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Adds nothing itself. It lists the classes that EntityDataOrderPlugin sorts: the common base classes and every
 * vanilla entity that a mod in the pack adds data to.
 */
@Mixin({
        Entity.class,
        LivingEntity.class,
        Mob.class,
        Player.class,
        ItemEntity.class,
        Cat.class,
        Fox.class,
        Parrot.class,
        Rabbit.class,
        Wolf.class,
        Axolotl.class,
        Frog.class,
        Skeleton.class,
        Slime.class,
        Stray.class
})
public abstract class EntityMarkerMixin {
}
