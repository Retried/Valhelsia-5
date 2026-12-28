package io.github.retried.dryguyessentials.soulbound;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;

/** Keeps soulbound items in the data of a dead player, outside the inventory, until the respawn. */
public final class SoulboundItems {
    private static final String KEY = "dryguy_essentials:soulbound";
    /** The main inventory of the dead player, which the items go through on respawn, has this many slots. */
    private static final int LIMIT = 36;

    private SoulboundItems() {
    }

    public static boolean store(Player player, ItemStack stack) {
        CompoundTag data = player.getPersistentData();
        CompoundTag kept = data.getCompound(Player.PERSISTED_NBT_TAG);
        ListTag items = kept.getList(KEY, Tag.TAG_COMPOUND);
        if (items.size() >= LIMIT) {
            return false;
        }
        items.add(stack.save(new CompoundTag()));
        kept.put(KEY, items);
        data.put(Player.PERSISTED_NBT_TAG, kept);
        return true;
    }

    /** Runs before Ensorcellation moves soulbound items from the old player to the new one. */
    public static void restore(Player oldPlayer, Player newPlayer) {
        ListTag items = oldPlayer.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG).getList(KEY, Tag.TAG_COMPOUND);
        oldPlayer.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG).remove(KEY);
        newPlayer.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG).remove(KEY);
        // With keepInventory Ensorcellation does nothing, and the inventory was already copied.
        Player receiver = newPlayer.level.getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY) ? newPlayer : oldPlayer;
        for (int i = 0; i < items.size(); i++) {
            ItemStack stack = ItemStack.of(items.getCompound(i));
            if (!receiver.getInventory().add(stack)) {
                newPlayer.drop(stack, false);
            }
        }
    }
}
