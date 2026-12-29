package us.figt.client.datagen.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import org.jspecify.annotations.NonNull;
import us.figt.blocks.GlassiasBlocks;

import java.util.concurrent.CompletableFuture;

public class GlassiasRecipeProvider extends FabricRecipeProvider {

    public GlassiasRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registries, @NonNull BootstrapContext<Recipe<?>> recipes, @NonNull BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {

                stairBuilder(
                        GlassiasBlocks.GLASS_STAIRS.asItem(),
                        Ingredient.of(Items.GLASS))
                        .unlockedBy(getHasName(Items.GLASS), has(Items.GLASS))
                        .save(output);

                slabBuilder(
                        RecipeCategory.BUILDING_BLOCKS,
                        GlassiasBlocks.GLASS_SLAB.asItem(), Ingredient.of(Items.GLASS))
                        .unlockedBy(getHasName(Items.GLASS), has(Items.GLASS))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, GlassiasBlocks.GLASS_VERTICAL_SLAB.asItem(), 6)
                        .pattern("g")
                        .pattern("g")
                        .pattern("g")
                        .define('g', Items.GLASS)
                        .unlockedBy(getHasName(Items.GLASS), has(Items.GLASS))
                        .save(output);
            }
        };
    }

    @Override
    public @NonNull String getName() {
        return "GlassiasRecipeProvider";
    }
}
