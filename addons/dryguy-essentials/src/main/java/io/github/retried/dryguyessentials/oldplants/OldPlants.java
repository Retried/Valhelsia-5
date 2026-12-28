package io.github.retried.dryguyessentials.oldplants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

/**
 * Rewrites block states of plants that Environmental removed. A plain rename is not enough: the old plants were two
 * blocks tall and kept water in the lower half, and their properties do not exist in the new blocks.
 */
public final class OldPlants {

    private static final int LIST = 9;
    private static final int COMPOUND = 10;

    private OldPlants() {
    }

    /** Changes the saved chunk in place, before the game turns it into blocks. */
    public static void convertChunk(CompoundTag chunk) {
        boolean removedTop = false;
        ListTag sections = chunk.getList("sections", COMPOUND);
        for (int i = 0; i < sections.size(); i++) {
            CompoundTag section = sections.getCompound(i);
            if (!section.contains("block_states", COMPOUND)) {
                continue;
            }
            CompoundTag states = section.getCompound("block_states");
            if (!states.contains("palette", LIST)) {
                continue;
            }
            ListTag palette = states.getList("palette", COMPOUND);
            for (int j = 0; j < palette.size(); j++) {
                removedTop |= convertState(palette.getCompound(j));
            }
        }
        if (removedTop) {
            // The highest block may be gone. The game recalculates a height map that is missing from the save.
            chunk.getCompound("Heightmaps").remove("WORLD_SURFACE");
        }
    }

    /** Returns true if the block became air. */
    private static boolean convertState(CompoundTag state) {
        switch (state.getString("Name")) {
            case "environmental:tall_cattail" -> {
                CompoundTag old = state.getCompound("Properties");
                CompoundTag properties = new CompoundTag();
                properties.putString("cattails", "1");
                properties.putString("waterlogged", "true".equals(old.getString("waterlogged")) ? "true" : "false");
                if ("lower".equals(old.getString("half"))) {
                    properties.putString("bottom", "true");
                    set(state, "environmental:cattail_stalk", properties);
                } else {
                    // Fully grown, so the converted plants do not all start growing taller.
                    properties.putString("top", "true");
                    properties.putString("age", "2");
                    properties.putString("fluffy", "1".equals(old.getString("age")) ? "true" : "false");
                    set(state, "environmental:cattail", properties);
                }
            }
            case "environmental:cattail_sprouts" -> {
                CompoundTag properties = new CompoundTag();
                properties.putString("cattails", "1");
                properties.putString("waterlogged",
                        "true".equals(state.getCompound("Properties").getString("waterlogged")) ? "true" : "false");
                set(state, "environmental:cattail_sprout", properties);
            }
            case "environmental:tall_dead_bush" -> {
                boolean top = "upper".equals(state.getCompound("Properties").getString("half"));
                state.remove("Properties");
                state.putString("Name", top ? "minecraft:air" : "minecraft:dead_bush");
                return top;
            }
            default -> {
            }
        }
        return false;
    }

    private static void set(CompoundTag state, String name, CompoundTag properties) {
        state.putString("Name", name);
        state.put("Properties", properties);
    }
}
