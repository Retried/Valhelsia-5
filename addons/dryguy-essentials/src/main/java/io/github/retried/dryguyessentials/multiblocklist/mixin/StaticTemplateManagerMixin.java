package io.github.retried.dryguyessentials.multiblocklist.mixin;

import blusunrize.immersiveengineering.common.blocks.multiblocks.StaticTemplateManager;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.IModFileInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * On a server, the multiblock shapes arrive after JEI has already built its recipe list. Until they arrive, asking for
 * one throws, and JEI drops the recipe. This reads the shape from the mod's own file instead.
 */
@Mixin(value = StaticTemplateManager.class, remap = false)
public abstract class StaticTemplateManagerMixin {

    @Shadow
    public static ExistingFileHelper EXISTING_HELPER;

    @Shadow
    public static Map<ResourceLocation, StructureTemplate> SYNCED_CLIENT_TEMPLATES;

    @Shadow
    private static StructureTemplate loadTemplate(InputStream stream) throws IOException {
        throw new AssertionError();
    }

    @Inject(method = "loadStaticTemplate", at = @At("HEAD"), cancellable = true, remap = false)
    private static void multiblocklistfix$loadBeforeSync(
            ResourceLocation name, MinecraftServer server, CallbackInfoReturnable<StructureTemplate> cir) throws IOException {
        if (server != null || EXISTING_HELPER != null || SYNCED_CLIENT_TEMPLATES.containsKey(name)) {
            return;
        }
        IModFileInfo mod = ModList.get().getModFileById(name.getNamespace());
        if (mod == null) {
            return;
        }
        Path file = mod.getFile().findResource("data", name.getNamespace(), "structures", name.getPath() + ".nbt");
        if (Files.exists(file)) {
            try (InputStream stream = Files.newInputStream(file)) {
                cir.setReturnValue(loadTemplate(stream));
            }
        }
    }
}
