package io.github.retried.dryguyessentials.oldworld;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

/** Rewrites saved blocks whose format changed in a way that the updated mods do not handle. */
public final class OldBlocks {

    private static final int BLOCKS_IN_SECTION = 4096;
    private static final String CAULDRON = "irons_spellbooks:alchemist_cauldron";
    private static final Set<String> WISTERIA_LEAVES = Set.of(
            "environmental:blue_wisteria_leaves", "environmental:pink_wisteria_leaves",
            "environmental:purple_wisteria_leaves", "environmental:white_wisteria_leaves");

    private OldBlocks() {
    }

    /** Changes the saved chunk in place, before the game turns it into blocks. */
    public static void convertChunk(CompoundTag chunk) {
        // Block entities first: some of them need properties that the palette is about to lose.
        ListTag blockEntities = chunk.getList("block_entities", Tag.TAG_COMPOUND);
        Map<Integer, CompoundTag> sections = null;
        for (int i = 0; i < blockEntities.size(); i++) {
            CompoundTag blockEntity = blockEntities.getCompound(i);
            if (blockEntity.getString("id").equals(CAULDRON)) {
                if (sections == null) {
                    sections = sectionsByHeight(chunk);
                }
                convertCauldron(blockEntity, stateAt(sections, blockEntity));
            } else {
                convertBlockEntity(blockEntity);
            }
        }
        ListTag sectionList = chunk.getList("sections", Tag.TAG_COMPOUND);
        for (int i = 0; i < sectionList.size(); i++) {
            ListTag palette = sectionList.getCompound(i).getCompound("block_states").getList("palette", Tag.TAG_COMPOUND);
            for (int j = 0; j < palette.size(); j++) {
                convertState(palette.getCompound(j));
            }
        }
    }

    /** Also used for blocks on trains and other contraptions, and for schematics. */
    public static void convertState(CompoundTag state) {
        String name = state.getString("Name");
        if (name.equals("railways:smokestack_diesel")) {
            // The stack can be rotated now. The old one always pointed up, but the default is down.
            CompoundTag properties = state.getCompound("Properties");
            if (!properties.isEmpty() && !properties.contains("facing")) {
                properties.putString("facing", "up");
            }
        } else if (WISTERIA_LEAVES.contains(name)) {
            // Old leaves lived up to 7 blocks from a log and decayed at 8. Now they decay at 7.
            CompoundTag properties = state.getCompound("Properties");
            if (!properties.contains("half") && properties.getString("distance").equals("7")) {
                properties.putString("persistent", "true");
            }
        }
    }

    private static void convertBlockEntity(CompoundTag blockEntity) {
        switch (blockEntity.getString("id")) {
            case "create:backtank" -> {
                // Create 0.5.1.i saves the whole item tag instead of the enchantments alone.
                ListTag enchantments = blockEntity.getList("Enchantments", Tag.TAG_COMPOUND);
                if (!enchantments.isEmpty() && !blockEntity.contains("VanillaTag")) {
                    CompoundTag itemTag = new CompoundTag();
                    itemTag.put("Enchantments", enchantments.copy());
                    blockEntity.put("VanillaTag", itemTag);
                }
            }
            case "integratednbt:nbt_extractor" -> {
                // The variable cards. Slots have the same meaning and format under the new name.
                if (blockEntity.contains("Items", Tag.TAG_LIST) && !blockEntity.contains("inventory")) {
                    blockEntity.put("inventory", blockEntity.getList("Items", Tag.TAG_COMPOUND).copy());
                }
            }
            default -> {
            }
        }
    }

    /** The water level used to be a block property. Now the cauldron holds water bottles, one for each level. */
    private static void convertCauldron(CompoundTag cauldron, CompoundTag state) {
        String level = state.getCompound("Properties").getString("level");
        if (level.isEmpty() || level.equals("0") || !cauldron.getList("Results", Tag.TAG_COMPOUND).isEmpty()) {
            return;
        }
        ListTag bottles = new ListTag();
        for (int slot = 0; slot < Integer.parseInt(level); slot++) {
            CompoundTag potion = new CompoundTag();
            potion.putString("Potion", "minecraft:water");
            CompoundTag bottle = new CompoundTag();
            bottle.putByte("Slot", (byte) slot);
            bottle.putString("id", "minecraft:potion");
            bottle.putByte("Count", (byte) 1);
            bottle.put("tag", potion);
            bottles.add(bottle);
        }
        cauldron.put("Results", bottles);
    }

    private static Map<Integer, CompoundTag> sectionsByHeight(CompoundTag chunk) {
        Map<Integer, CompoundTag> sections = new HashMap<>();
        ListTag list = chunk.getList("sections", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            sections.put((int) list.getCompound(i).getByte("Y"), list.getCompound(i).getCompound("block_states"));
        }
        return sections;
    }

    private static CompoundTag stateAt(Map<Integer, CompoundTag> sections, CompoundTag blockEntity) {
        int y = blockEntity.getInt("y");
        CompoundTag states = sections.getOrDefault(y >> 4, new CompoundTag());
        ListTag palette = states.getList("palette", Tag.TAG_COMPOUND);
        long[] data = states.getLongArray("data");
        int bits = Math.max(4, Integer.SIZE - Integer.numberOfLeadingZeros(palette.size() - 1));
        int perLong = Long.SIZE / bits;
        if (data.length < (BLOCKS_IN_SECTION + perLong - 1) / perLong) {
            return palette.getCompound(0);
        }
        int index = (y & 15) << 8 | (blockEntity.getInt("z") & 15) << 4 | blockEntity.getInt("x") & 15;
        return palette.getCompound((int) (data[index / perLong] >>> index % perLong * bits & (1L << bits) - 1));
    }
}
