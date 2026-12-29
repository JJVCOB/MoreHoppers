package net.jjvcob.morehoppers;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class MoreHoppersRecipeProvider extends FabricRecipeProvider {
    public MoreHoppersRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);
                shaped(RecipeCategory.REDSTONE, ModBlocks.DIRT_HOPPER, 1)
                        .pattern("g g")
                        .pattern("g g")
                        .pattern(" g ")
                        .define('g', Items.DIRT)
                        .group("multi_bench")
                        .unlockedBy(getHasName(ModBlocks.DIRT_HOPPER), has(ModBlocks.DIRT_HOPPER))
                        .save(output, recipeKey("dirt_hopper"));
                shaped(RecipeCategory.REDSTONE, ModBlocks.WOODEN_HOPPER, 1)
                        .pattern("g g")
                        .pattern("ghg")
                        .pattern(" g ")
                        .define('g', ItemTags.LOGS)
                        .define('h', Items.CHEST)
                        .group("multi_bench")
                        .unlockedBy(getHasName(ModBlocks.WOODEN_HOPPER), has(ModBlocks.WOODEN_HOPPER))
                        .save(output, recipeKey("wooden_hopper"));
                shaped(RecipeCategory.REDSTONE, ModBlocks.STONE_HOPPER, 1)
                        .pattern("g g")
                        .pattern("ghg")
                        .pattern(" g ")
                        .define('g', ItemTags.STONE_CRAFTING_MATERIALS)
                        .define('h', Items.CHEST)
                        .group("multi_bench")
                        .unlockedBy(getHasName(ModBlocks.STONE_HOPPER), has(ModBlocks.STONE_HOPPER))
                        .save(output, recipeKey("stone_hopper"));
                shaped(RecipeCategory.REDSTONE, ModBlocks.BRICK_HOPPER, 1)
                        .pattern("g g")
                        .pattern("ghg")
                        .pattern(" g ")
                        .define('g', Items.BRICK)
                        .define('h', Items.CHEST)
                        .group("multi_bench")
                        .unlockedBy(getHasName(ModBlocks.BRICK_HOPPER), has(ModBlocks.BRICK_HOPPER))
                        .save(output, recipeKey("brick_hopper"));
                shaped(RecipeCategory.REDSTONE, ModBlocks.COPPER_HOPPER, 1)
                        .pattern("g g")
                        .pattern("ghg")
                        .pattern(" g ")
                        .define('g', Items.COPPER_INGOT)
                        .define('h', Items.CHEST)
                        .group("multi_bench")
                        .unlockedBy(getHasName(ModBlocks.COPPER_HOPPER), has(ModBlocks.COPPER_HOPPER))
                        .save(output, recipeKey("copper_hopper"));
                shaped(RecipeCategory.REDSTONE, ModBlocks.GOLDEN_HOPPER, 1)
                        .pattern("g g")
                        .pattern("ghg")
                        .pattern(" g ")
                        .define('g', Items.GOLD_INGOT)
                        .define('h', Items.HOPPER)
                        .group("multi_bench")
                        .unlockedBy(getHasName(ModBlocks.GOLDEN_HOPPER), has(ModBlocks.GOLDEN_HOPPER))
                        .save(output, recipeKey("golden_hopper"));
                shaped(RecipeCategory.REDSTONE, ModBlocks.EMERALD_HOPPER, 1)
                        .pattern("g g")
                        .pattern("ghg")
                        .pattern(" g ")
                        .define('g', Items.EMERALD)
                        .define('h', ModBlocks.GOLDEN_HOPPER)
                        .group("multi_bench")
                        .unlockedBy(getHasName(ModBlocks.EMERALD_HOPPER), has(ModBlocks.EMERALD_HOPPER))
                        .save(output, recipeKey("emerald_hopper"));
                shaped(RecipeCategory.REDSTONE, ModBlocks.DIAMOND_HOPPER, 1)
                        .pattern("g g")
                        .pattern("ghg")
                        .pattern(" g ")
                        .define('g', Items.DIAMOND)
                        .define('h', ModBlocks.EMERALD_HOPPER)
                        .group("multi_bench")
                        .unlockedBy(getHasName(ModBlocks.DIAMOND_HOPPER), has(ModBlocks.DIAMOND_HOPPER))
                        .save(output, recipeKey("diamond_hopper"));
                netheriteSmithing(ModBlocks.DIAMOND_HOPPER.asItem(), RecipeCategory.REDSTONE, ModBlocks.NETHERITE_HOPPER.asItem());
                shapeless(RecipeCategory.REDSTONE, ModBlocks.END_HOPPER, 1)
                        .requires(ModBlocks.NETHERITE_HOPPER)
                        .requires(Items.NETHER_STAR)
                        .unlockedBy(getHasName(ModBlocks.END_HOPPER), has(ModBlocks.END_HOPPER))
                        .save(output, recipeKey("end_hopper"));
            }
        };
    }

    private static ResourceKey<Recipe<?>> recipeKey(String name) {
        return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath("more-hoppers", name));
    }

    @Override
    public String getName() {
        return "MoreHoppersRecipeProvider";
    }
}
