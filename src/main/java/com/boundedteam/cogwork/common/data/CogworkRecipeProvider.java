package com.boundedteam.cogwork.common.data;

import com.boundedteam.cogwork.common.item.registry.CogworkItems;
import com.boundedteam.cogwork.common.utility.CogworkTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CogworkRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public CogworkRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        List<ItemLike> COPPER_NUGGET_MELTABLES = List.of(
                CogworkItems.COPPER_PICKAXE,
                CogworkItems.COPPER_SHOVEL,
                CogworkItems.COPPER_AXE,
                CogworkItems.COPPER_HOE,
                CogworkItems.COPPER_SWORD,
                CogworkItems.COPPER_HELMET,
                CogworkItems.COPPER_CHESTPLATE,
                CogworkItems.COPPER_LEGGINGS,
                CogworkItems.COPPER_BOOTS);

//        smeltingResultFromBase(recipeOutput, CogworkItems.COPPER_SWORD, CogworkItems.COPPER_NUGGET);

        simpleSmelting(RecipeType.SMELTING ,recipeOutput, COPPER_NUGGET_MELTABLES, RecipeCategory.MISC, CogworkItems.COPPER_NUGGET,
                0.1f, 200, "copper_nugget");
        simpleBlasting(RecipeType.BLASTING ,recipeOutput, COPPER_NUGGET_MELTABLES, RecipeCategory.MISC, CogworkItems.COPPER_NUGGET,
                0.1f, 200, "copper_nugget");


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CogworkItems.COPPER_NUGGET, 9)
                .requires(Items.COPPER_INGOT)
                .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.COPPER_INGOT)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', CogworkItems.COPPER_NUGGET.get())
                .unlockedBy("has_copper_nugget", has(CogworkItems.COPPER_NUGGET))
                .save(recipeOutput, "copper_ingot_from_nuggets");
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CogworkItems.COPPER_SWORD.get())
                .pattern(" X ")
                .pattern(" X ")
                .pattern(" # ")
                .define('X', CogworkTags.Items.COPPER_TOOL_MATERIALS)
                .define('#', Items.STICK)
                .unlockedBy("has_copper_tool_materials", has(CogworkTags.Items.COPPER_TOOL_MATERIALS))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CogworkItems.COPPER_SHOVEL.get())
                .pattern(" X ")
                .pattern(" # ")
                .pattern(" # ")
                .define('X', CogworkTags.Items.COPPER_TOOL_MATERIALS)
                .define('#', Items.STICK)
                .unlockedBy("has_copper_tool_materials", has(CogworkTags.Items.COPPER_TOOL_MATERIALS))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CogworkItems.COPPER_PICKAXE.get())
                .pattern("XXX")
                .pattern(" # ")
                .pattern(" # ")
                .define('X', CogworkTags.Items.COPPER_TOOL_MATERIALS)
                .define('#', Items.STICK)
                .unlockedBy("has_copper_tool_materials", has(CogworkTags.Items.COPPER_TOOL_MATERIALS))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CogworkItems.COPPER_AXE.get())
                .pattern("XX ")
                .pattern("X# ")
                .pattern(" # ")
                .define('X', CogworkTags.Items.COPPER_TOOL_MATERIALS)
                .define('#', Items.STICK)
                .unlockedBy("has_copper_tool_materials", has(CogworkTags.Items.COPPER_TOOL_MATERIALS))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CogworkItems.COPPER_HOE.get())
                .pattern("XX ")
                .pattern(" # ")
                .pattern(" # ")
                .define('X', CogworkTags.Items.COPPER_TOOL_MATERIALS)
                .define('#', Items.STICK)
                .unlockedBy("has_copper_tool_materials", has(CogworkTags.Items.COPPER_TOOL_MATERIALS))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CogworkItems.COPPER_HELMET.get())
                .pattern("XXX")
                .pattern("X X")
                .pattern("   ")
                .define('X', Items.COPPER_INGOT)
                .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CogworkItems.COPPER_CHESTPLATE.get())
                .pattern("X X")
                .pattern("XXX")
                .pattern("XXX")
                .define('X', Items.COPPER_INGOT)
                .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CogworkItems.COPPER_LEGGINGS.get())
                .pattern("XXX")
                .pattern("X X")
                .pattern("X X")
                .define('X', Items.COPPER_INGOT)
                .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CogworkItems.COPPER_BOOTS.get())
                .pattern("   ")
                .pattern("X X")
                .pattern("X X")
                .define('X', Items.COPPER_INGOT)
                .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
                .save(recipeOutput);
    }

    protected static void simpleSmelting(RecipeType recipeType, RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                        float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTIme, pGroup, "_from_smelting");
    }
    protected static void simpleBlasting(RecipeType recipeType, RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                        float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTIme, pGroup, "_from_blasting");
    }
}
