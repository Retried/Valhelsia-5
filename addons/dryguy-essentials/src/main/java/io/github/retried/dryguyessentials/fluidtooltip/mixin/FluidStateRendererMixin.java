package io.github.retried.dryguyessentials.fluidtooltip.mixin;

import java.util.ArrayList;
import java.util.List;
import mezz.jei.common.platform.IPlatformFluidHelperInternal;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** The library of The Aether calls a method that newer JEI replaced with one that fills a list given to it. */
@Mixin(targets = "com.aetherteam.nitrogen.integration.jei.FluidStateRenderer", remap = false)
public class FluidStateRendererMixin {
    @Redirect(
            method = "getTooltip(Ljava/lang/Object;Lnet/minecraft/world/item/TooltipFlag;)Ljava/util/List;",
            at = @At(value = "INVOKE", target = "Lmezz/jei/common/platform/IPlatformFluidHelperInternal;getTooltip(Ljava/lang/Object;Lnet/minecraft/world/item/TooltipFlag;)Ljava/util/List;"))
    private List<Component> fluidtooltip$useCurrentMethod(IPlatformFluidHelperInternal<Object> helper, Object fluid, TooltipFlag flag) {
        List<Component> tooltip = new ArrayList<>();
        helper.getTooltip(tooltip, fluid, flag);
        return tooltip;
    }
}
