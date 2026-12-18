package vectorwing.farmersdelight.data.recipe;

import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.function.Consumer;

import static vectorwing.farmersdelight.lib.Mods.*;

public class SmeltingRecipes extends FabricRecipeProvider {

	public SmeltingRecipes(FabricDataGenerator dataGenerator) {
		super(dataGenerator);
	}

	@Override
	public void generateRecipes(Consumer<FinishedRecipe> output) {
		foodSmeltingRecipes("fried_egg", Items.EGG, ModItems.FRIED_EGG.get(), 0.35F, output);
		foodSmeltingRecipes("beef_patty", ModItems.MINCED_BEEF.get(), ModItems.BEEF_PATTY.get(), 0.35F, output);
		foodSmeltingRecipes("cooked_chicken_cuts", ModItems.CHICKEN_CUTS.get(), ModItems.COOKED_CHICKEN_CUTS.get(), 0.35F, output);
		foodSmeltingRecipes("cooked_cod_slice", ModItems.COD_SLICE.get(), ModItems.COOKED_COD_SLICE.get(), 0.35F, output);
		foodSmeltingRecipes("cooked_salmon_slice", ModItems.SALMON_SLICE.get(), ModItems.COOKED_SALMON_SLICE.get(), 0.35F, output);
		foodSmeltingRecipes("cooked_bacon", ModItems.BACON.get(), ModItems.COOKED_BACON.get(), 0.35F, output);
		foodSmeltingRecipes("cooked_mutton_chops", ModItems.MUTTON_CHOPS.get(), ModItems.COOKED_MUTTON_CHOPS.get(), 0.35F, output);
		foodSmeltingRecipes("cooked_meat_skewer", ModItems.MEAT_SKEWER.get(), ModItems.COOKED_MEAT_SKEWER.get(), 0.35F, output);
		foodSmeltingRecipes("cooked_vegetable_skewer", ModItems.VEGETABLE_SKEWER.get(), ModItems.COOKED_VEGETABLE_SKEWER.get(), 0.35F, output);

		SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.WHEAT_DOUGH.get()), 						Items.BREAD, 0.35F, 200)
				.unlockedBy("has_dough", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WHEAT_DOUGH.get()))
				.save(output, FARMERS_DELIGHT.path("bread") + "_from_smelting");
		SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.WHEAT_DOUGH.get()), 						Items.BREAD, 0.35F, 100)
				.unlockedBy("has_dough", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WHEAT_DOUGH.get()))
				.save(output, FARMERS_DELIGHT.path("bread") + "_from_smoking");

		SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.HAM.get()), 						ModItems.SMOKED_HAM.get(), 0.35F, 200)
				.unlockedBy("has_ham", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.HAM.get()))
				.save(output);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.IRON_KNIFE.get()), 						Items.IRON_NUGGET, 0.1F, 200)
				.unlockedBy("has_iron_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.IRON_KNIFE.get()))
				.save(output, FARMERS_DELIGHT.path("iron_nugget_from_smelting_knife"));
		SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.GOLDEN_KNIFE.get()), 						Items.GOLD_NUGGET, 0.1F, 200)
				.unlockedBy("has_golden_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.GOLDEN_KNIFE.get()))
				.save(output, FARMERS_DELIGHT.path("gold_nugget_from_smelting_knife"));
		SimpleCookingRecipeBuilder.blasting(Ingredient.of(ModItems.IRON_KNIFE.get()), 						Items.IRON_NUGGET, 0.1F, 100)
				.unlockedBy("has_iron_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.IRON_KNIFE.get()))
				.save(output, FARMERS_DELIGHT.path("iron_nugget_from_blasting_knife"));
		SimpleCookingRecipeBuilder.blasting(Ingredient.of(ModItems.GOLDEN_KNIFE.get()), 						Items.GOLD_NUGGET, 0.1F, 100)
				.unlockedBy("has_golden_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.GOLDEN_KNIFE.get()))
				.save(output, FARMERS_DELIGHT.path("gold_nugget_from_blasting_knife"));
	}

	private static void foodSmeltingRecipes(String name, ItemLike ingredient, ItemLike result, float experience, Consumer<FinishedRecipe> output) {
		String namePrefix = FARMERS_DELIGHT.path(name).toString();
		SimpleCookingRecipeBuilder.smelting(Ingredient.of(ingredient), result, experience, 200)
				.unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(ingredient))
				.save(output);
		SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(ingredient), result, experience, 600)
				.unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(ingredient))
				.save(output, namePrefix + "_from_campfire_cooking");
		SimpleCookingRecipeBuilder.smoking(Ingredient.of(ingredient), result, experience, 100)
				.unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(ingredient))
				.save(output, namePrefix + "_from_smoking");
	}
}
