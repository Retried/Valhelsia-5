package io.github.retried.dryguyessentials.vividcolors;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import com.mojang.math.Matrix4f;
import io.github.retried.dryguyessentials.DryguyEssentials;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PostPass;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import org.slf4j.Logger;

/** Recolors the finished picture of the world. Runs before the interface is drawn and in every graphics mode. */
public final class VividEffect {
    private static final Logger LOGGER = LogUtils.getLogger();

    private static RenderTarget copy;
    private static PostPass recolor;
    private static PostPass copyBack;
    private static boolean failed;

    private VividEffect() {
    }

    static void registerReloadListener(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((ResourceManagerReloadListener) manager -> {
            close();
            failed = false;
        });
    }

    public static void apply(float partialTick) {
        int strength = VividColors.STRENGTH.get();
        if (strength == 0 || failed) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        RenderTarget screen = minecraft.getMainRenderTarget();
        if (recolor == null && !load(minecraft.getResourceManager(), screen)) {
            return;
        }
        if (copy.width != screen.width || copy.height != screen.height) {
            copy.resize(screen.width, screen.height, Minecraft.ON_OSX);
            updateProjection(screen);
        }

        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.enableTexture();
        RenderSystem.resetTextureMatrix();
        recolor.getEffect().safeGetUniform("Strength").set(strength / 100.0F);
        recolor.process(partialTick);
        copyBack.process(partialTick);
        screen.bindWrite(true);
    }

    private static boolean load(ResourceManager manager, RenderTarget screen) {
        try {
            copy = new TextureTarget(screen.width, screen.height, false, Minecraft.ON_OSX);
            recolor = new PostPass(manager, DryguyEssentials.ID + ":vivid", screen, copy);
            copyBack = new PostPass(manager, "blit", copy, screen);
            updateProjection(screen);
            return true;
        } catch (IOException | RuntimeException e) {
            LOGGER.error("Could not load the color effect, it stays off until the next resource reload", e);
            close();
            failed = true;
            return false;
        }
    }

    private static void updateProjection(RenderTarget screen) {
        Matrix4f projection = Matrix4f.orthographic(0.0F, screen.width, screen.height, 0.0F, 0.1F, 1000.0F);
        recolor.setOrthoMatrix(projection);
        copyBack.setOrthoMatrix(projection);
    }

    private static void close() {
        if (recolor != null) {
            recolor.close();
            recolor = null;
        }
        if (copyBack != null) {
            copyBack.close();
            copyBack = null;
        }
        if (copy != null) {
            copy.destroyBuffers();
            copy = null;
        }
    }
}
