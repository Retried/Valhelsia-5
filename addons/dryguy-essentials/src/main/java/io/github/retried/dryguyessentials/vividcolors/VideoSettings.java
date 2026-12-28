package io.github.retried.dryguyessentials.vividcolors;

import io.github.retried.dryguyessentials.DryguyEssentials;
import me.jellysquid.mods.sodium.client.gui.options.OptionGroup;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpact;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpl;
import me.jellysquid.mods.sodium.client.gui.options.control.ControlValueFormatter;
import me.jellysquid.mods.sodium.client.gui.options.control.SliderControl;
import me.jellysquid.mods.sodium.client.gui.options.storage.OptionStorage;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.ForgeConfigSpec;
import org.embeddedt.embeddium.api.OptionPageConstructionEvent;
import org.embeddedt.embeddium.client.gui.options.StandardOptions;

/** Adds the strength slider to the Quality page of Embeddium's video settings. */
final class VideoSettings {
    private static final OptionStorage<ForgeConfigSpec.IntValue> STORAGE = new OptionStorage<>() {
        @Override
        public ForgeConfigSpec.IntValue getData() {
            return VividColors.STRENGTH;
        }

        @Override
        public void save() {
            VividColors.CONFIG.save();
        }
    };

    private VideoSettings() {
    }

    static void register() {
        OptionPageConstructionEvent.BUS.addListener(event -> {
            if (event.getId().matches(StandardOptions.Pages.QUALITY)) {
                event.addGroup(createGroup());
            }
        });
    }

    private static OptionGroup createGroup() {
        return OptionGroup.createBuilder()
            .setId(new ResourceLocation(DryguyEssentials.ID, "vivid_colors"))
            .add(OptionImpl.createBuilder(int.class, STORAGE)
                .setId(new ResourceLocation(DryguyEssentials.ID, "vivid_colors_strength"))
                .setName(Component.translatable("dryguy_essentials.options.vivid_colors"))
                .setTooltip(Component.translatable("dryguy_essentials.options.vivid_colors.tooltip"))
                .setControl(option -> new SliderControl(option, 0, 100, 5, ControlValueFormatter.percentage()))
                .setBinding((config, value) -> config.set(value), config -> config.get())
                .setImpact(OptionImpact.LOW)
                .build())
            .build();
    }
}
