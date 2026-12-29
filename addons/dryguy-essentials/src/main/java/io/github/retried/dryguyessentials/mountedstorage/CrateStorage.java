package io.github.retried.dryguyessentials.mountedstorage;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import vazkii.quark.addons.oddities.capability.CrateItemHandler;

/** Recognizes the saved items of a Quark Crate. It does not save the number of slots, which all other inventories do. */
public final class CrateStorage {
    private CrateStorage() {
    }

    @Nullable
    public static ItemStackHandler read(CompoundTag tag) {
        if (!tag.contains("stacks", Tag.TAG_LIST) || tag.contains("Size") || !ModList.get().isLoaded("quark")) {
            return null;
        }
        return Quark.read(tag);
    }

    /** Separate, so that the class of Quark is not loaded without it. */
    private static final class Quark {
        static ItemStackHandler read(CompoundTag tag) {
            CrateItemHandler handler = new CrateItemHandler();
            handler.deserializeNBT(tag);
            return handler;
        }
    }
}
