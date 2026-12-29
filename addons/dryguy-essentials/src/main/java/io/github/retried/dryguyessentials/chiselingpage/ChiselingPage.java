package io.github.retried.dryguyessentials.chiselingpage;

import com.supermartijn642.rechiseled.api.chiseling.ChiselingBlockShape;
import com.supermartijn642.rechiseled.api.chiseling.ChiselingEntry;
import com.supermartijn642.rechiseled.api.chiseling.ChiselingRecipe;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.SlotWidget;
import dev.emi.emi.api.widget.WidgetHolder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/** One page of the variants of a block. Any of them can be turned into any other. */
final class ChiselingPage implements EmiRecipe {
    private static final int COLUMNS = 9;
    private static final int ROWS = 4;
    private static final int SLOT = 18;
    private static final int TOP = 22;

    private final EmiRecipeCategory category;
    private final ResourceLocation id;
    private final ChiselingRecipe recipe;
    private final EmiIngredient input;
    private final List<EmiIngredient> variants;

    private ChiselingPage(EmiRecipeCategory category, ResourceLocation id, ChiselingRecipe recipe, EmiIngredient input, List<EmiIngredient> variants) {
        this.category = category;
        this.id = id;
        this.recipe = recipe;
        this.input = input;
        this.variants = variants;
    }

    static List<EmiRecipe> split(EmiRecipeCategory category, ChiselingRecipe recipe) {
        List<EmiIngredient> variants = new ArrayList<>();
        for (ChiselingBlockShape shape : ChiselingBlockShape.values()) {
            for (ChiselingEntry entry : recipe.entries()) {
                List<EmiStack> stacks = new ArrayList<>();
                if (entry.hasRegularItem(shape)) {
                    stacks.add(EmiStack.of(entry.getRegularItem(shape).item()));
                }
                if (entry.hasConnectingItem(shape)) {
                    stacks.add(EmiStack.of(entry.getConnectingItem(shape).item()));
                }
                if (!stacks.isEmpty()) {
                    variants.add(EmiIngredient.of(stacks));
                }
            }
        }
        if (variants.isEmpty()) {
            return List.of();
        }
        List<EmiStack> all = variants.stream().flatMap(variant -> variant.getEmiStacks().stream()).toList();
        EmiIngredient input = EmiIngredient.of(all);
        ResourceLocation first = all.get(0).getId();
        List<EmiRecipe> pages = new ArrayList<>();
        for (int start = 0; start < variants.size(); start += COLUMNS * ROWS) {
            // The slash marks an ID that does not belong to a recipe file.
            ResourceLocation id = new ResourceLocation("dryguy_essentials", "/chiseling/" + first.getNamespace() + "/" + first.getPath() + "/" + pages.size());
            pages.add(new ChiselingPage(category, id, recipe, input, variants.subList(start, Math.min(start + COLUMNS * ROWS, variants.size()))));
        }
        return pages;
    }

    @Override
    public EmiRecipeCategory getCategory() {
        return category;
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public List<EmiIngredient> getInputs() {
        return List.of(input);
    }

    @Override
    public List<EmiStack> getOutputs() {
        return variants.stream().flatMap(variant -> variant.getEmiStacks().stream()).toList();
    }

    @Override
    public int getDisplayWidth() {
        return COLUMNS * SLOT;
    }

    @Override
    public int getDisplayHeight() {
        return TOP + (variants.size() + COLUMNS - 1) / COLUMNS * SLOT;
    }

    /** The variants turn into each other in circles, which makes no sense in a recipe tree. */
    @Override
    public boolean supportsRecipeTree() {
        return false;
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {
        widgets.addSlot(input, 50, 0);
        widgets.addTexture(EmiTexture.EMPTY_ARROW, 76, 1);
        for (int i = 0; i < variants.size(); i++) {
            EmiIngredient variant = variants.get(i);
            SlotWidget slot = widgets.addSlot(variant, i % COLUMNS * SLOT, TOP + i / COLUMNS * SLOT).recipeContext(this);
            float worth = recipe.getWorth(variant.getEmiStacks().get(0).getItemStack().getItem()).worth();
            if (worth != 1) {
                Component number = Component.literal(String.valueOf(Math.round(worth * 1000) / 1000F)).withStyle(ChatFormatting.GOLD);
                slot.appendTooltip(Component.translatable("rechiseled.recipe_category.conversion_value", number).withStyle(ChatFormatting.GRAY));
            }
        }
    }
}
