package io.github.retried.entitydataorder.mixin;

import org.spongepowered.asm.mixin.Mixin;

/**
 * Adds nothing itself. It lists the classes that EntityDataOrderPlugin sorts: the common base classes and every
 * vanilla entity that a mod in the pack adds data to.
 */
@Mixin(targets = {
        "net.minecraft.world.entity.Entity",
        "net.minecraft.world.entity.LivingEntity",
        "net.minecraft.world.entity.Mob",
        "net.minecraft.world.entity.player.Player",
        "net.minecraft.world.entity.item.ItemEntity",
        "net.minecraft.world.entity.animal.Cat",
        "net.minecraft.world.entity.animal.Fox",
        "net.minecraft.world.entity.animal.Parrot",
        "net.minecraft.world.entity.animal.Rabbit",
        "net.minecraft.world.entity.animal.Wolf",
        "net.minecraft.world.entity.animal.axolotl.Axolotl",
        "net.minecraft.world.entity.animal.frog.Frog",
        "net.minecraft.world.entity.monster.Skeleton",
        "net.minecraft.world.entity.monster.Slime",
        "net.minecraft.world.entity.monster.Stray"
}, remap = false)
public abstract class EntityMarkerMixin {
}
