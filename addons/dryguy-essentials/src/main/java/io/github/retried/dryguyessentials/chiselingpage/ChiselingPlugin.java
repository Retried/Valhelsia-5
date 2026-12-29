package io.github.retried.dryguyessentials.chiselingpage;

import com.supermartijn642.rechiseled.api.chiseling.ChiselingRecipe;
import com.supermartijn642.rechiseled.api.chiseling.ChiselingRecipeManager;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiStack;
import io.github.retried.dryguyessentials.Fix;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Rechiseled has a page only for JEI, and it needs an older inside of JEI to show the variants. With the current JEI the
 * page breaks off after the first slot. EMI does not take a page from JEI if there already is one with the same name, so this page replaces it.
 */
@EmiEntrypoint
public class ChiselingPlugin implements EmiPlugin {

    @Override
    public void register(EmiRegistry registry) {
        if (Fix.CHISELING_PAGE.isActive()) {
            Pages.add(registry);
        }
    }

    /** Separate, so that the classes of Rechiseled are not loaded without it. */
    private static final class Pages {
        static void add(EmiRegistry registry) {
            EmiStack chisel = EmiStack.of(ForgeRegistries.ITEMS.getValue(new ResourceLocation("rechiseled", "chisel")));
            EmiRecipeCategory category = new EmiRecipeCategory(new ResourceLocation("rechiseled", "chiseling"), chisel) {
                @Override
                public Component getName() {
                    return Component.translatable("rechiseled.recipe_category.title");
                }
            };
            registry.addCategory(category);
            registry.addWorkstation(category, chisel);
            // From Rechiseled: Create.
            ResourceLocation machine = new ResourceLocation("rechiseledcreate", "mechanical_chisel");
            if (ForgeRegistries.ITEMS.containsKey(machine)) {
                registry.addWorkstation(category, EmiStack.of(ForgeRegistries.ITEMS.getValue(machine)));
            }
            for (ChiselingRecipe recipe : ChiselingRecipeManager.get(true).getAllRecipes()) {
                ChiselingPage.split(category, recipe).forEach(registry::addRecipe);
            }
        }
    }
}
