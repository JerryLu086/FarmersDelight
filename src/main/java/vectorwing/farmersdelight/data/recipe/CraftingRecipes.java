package vectorwing.farmersdelight.data.recipe;

import net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.Registry;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.SimpleRecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.crafting.condition.VanillaCrateEnabledCondition;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.registry.ModRecipeSerializers;
import vectorwing.farmersdelight.common.tags.CommonTags;
import vectorwing.farmersdelight.common.tags.ConventionalTags;
import vectorwing.farmersdelight.common.tags.ModItemTags;

import java.util.function.Consumer;

import static vectorwing.farmersdelight.lib.Mods.*;

// Extend FabricRecipeProvider to allow conditional recipes.
public class CraftingRecipes extends FabricRecipeProvider {

	// I'm dead, this version lacks so many tags lol.
	public static Ingredient veggieFoods() {
		return Ingredient.of(ModItems.ONION.get(), ModItems.TOMATO.get(), Items.CARROT, Items.BEETROOT, Items.GOLDEN_CARROT, Items.POTATO);
	}

	public static Ingredient rawMeat() {
		return Ingredient.of(
			Items.BEEF, Items.CHICKEN, Items.CHICKEN, Items.MUTTON, Items.PORKCHOP,
			ModItems.BACON.get(), ModItems.MINCED_BEEF.get(), ModItems.CHICKEN_CUTS.get(), ModItems.MUTTON_CHOPS.get()
		);
	}

	public static Ingredient mushrooms() {
		return Ingredient.of(Items.RED_MUSHROOM, Items.BROWN_MUSHROOM);
	}

	public CraftingRecipes(FabricDataGenerator dataGenerator) {
		super(dataGenerator);
	}

	@Override
	public void generateRecipes(Consumer<FinishedRecipe> output) {
		recipesVanillaAlternatives(output);
		recipesBlocks(output);
		recipesStorageBlocks(output);
		recipesCanvasSigns(output);
		recipesTools(output);
		recipesMaterials(output);
		recipesFoodstuffs(output);
		recipesFoodBlocks(output);
		recipesCraftedMeals(output);
		SpecialRecipeBuilder.special((SimpleRecipeSerializer<?>) ModRecipeSerializers.FOOD_SERVING.get()).save(output, FarmersDelight.MOD_ID + ":food_serving");
		SpecialRecipeBuilder.special((SimpleRecipeSerializer<?>) ModRecipeSerializers.DOUGH.get()).save(output, FarmersDelight.MOD_ID + ":wheat_dough_from_water");
	}

	public static void canvasSignDyeing(Consumer<FinishedRecipe> output, ItemLike canvasSign, TagKey<Item> dyeTag) {
		ShapelessRecipeBuilder.shapeless(canvasSign, 1)
			.requires(ModItemTags.CANVAS_SIGNS)
			.requires(dyeTag)
			.unlockedBy("has_canvas_sign", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS_SIGN.get()))
			.group("fd_canvas_sign")
			.save(output);
	}

	/**
	 * The following recipes should ALWAYS define a custom save location.
	 * If not, they fall on the minecraft namespace, overriding vanilla recipes instead of being alternatives.
	 */
	private static void recipesVanillaAlternatives(Consumer<FinishedRecipe> output) {
		ShapelessRecipeBuilder.shapeless(Items.PUMPKIN_SEEDS)
			.requires(ModItems.PUMPKIN_SLICE.get())
			.unlockedBy("has_pumpkin_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PUMPKIN_SLICE.get()))
			.save(output, FARMERS_DELIGHT.path("pumpkin_seeds_from_slice"));
		ShapedRecipeBuilder.shaped(Items.SCAFFOLDING, 6)
			.pattern("b#b")
			.pattern("b b")
			.pattern("b b")
			.define('b', Items.BAMBOO)
			.define('#', ModItems.CANVAS.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.save(output, FARMERS_DELIGHT.path("scaffolding_from_canvas"));
		ShapedRecipeBuilder.shaped(Items.LEAD)
			.pattern("ss ")
			.pattern("ss ")
			.pattern("  s")
			.define('s', ModItems.STRAW.get())
			.unlockedBy("has_straw", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.STRAW.get()))
			.save(output, FARMERS_DELIGHT.path("lead_from_straw"));
		ShapedRecipeBuilder.shaped(Items.PAINTING)
			.pattern("sss")
			.pattern("scs")
			.pattern("sss")
			.define('s', Items.STICK)
			.define('c', ModItems.CANVAS.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.save(output, FARMERS_DELIGHT.path("painting_from_canvas"));
		ShapedRecipeBuilder.shaped(Items.PUMPKIN)
			.pattern("##")
			.pattern("##")
			.define('#', ModItems.PUMPKIN_SLICE.get())
			.unlockedBy("has_pumpkin_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PUMPKIN_SLICE.get()))
			.save(output, FARMERS_DELIGHT.path("pumpkin_from_slices"));
		ShapedRecipeBuilder.shaped(Items.CAKE)
			.pattern("mmm")
			.pattern("ses")
			.pattern("www")
			.define('m', ConventionalTags.DRINKS_MILK)
			.define('s', Items.SUGAR)
			.define('e', Items.EGG) // Uhh
			.define('w', Items.WHEAT)
			.unlockedBy("has_milk_bottle", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.MILK_BOTTLE.get()))
			.group("cake")
			.save(output, FARMERS_DELIGHT.path("cake_from_milk_bottle"));
		ShapelessRecipeBuilder.shapeless(Items.CAKE)
			.requires(ModItems.CAKE_SLICE.get())
			.requires(ModItems.CAKE_SLICE.get())
			.requires(ModItems.CAKE_SLICE.get())
			.requires(ModItems.CAKE_SLICE.get())
			.requires(ModItems.CAKE_SLICE.get())
			.requires(ModItems.CAKE_SLICE.get())
			.requires(ModItems.CAKE_SLICE.get())
			.unlockedBy("has_cake_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CAKE_SLICE.get()))
			.group("cake")
			.save(output, FARMERS_DELIGHT.path("cake_from_slices"));
		ShapelessRecipeBuilder.shapeless(Items.BOOK)
			.requires(Items.PAPER)
			.requires(Items.PAPER)
			.requires(Items.PAPER)
			.requires(ModItems.CANVAS.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.save(output, FARMERS_DELIGHT.path("book_from_canvas"));
		ShapelessRecipeBuilder.shapeless(Items.MILK_BUCKET)
			.requires(Items.BUCKET)
			.requires(ModItems.MILK_BOTTLE.get())
			.requires(ModItems.MILK_BOTTLE.get())
			.requires(ModItems.MILK_BOTTLE.get())
			.requires(ModItems.MILK_BOTTLE.get())
			.unlockedBy("has_milk_bottle", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.MILK_BOTTLE.get()))
			.save(output, FARMERS_DELIGHT.path("milk_bucket_from_bottles"));
		ShapelessRecipeBuilder.shapeless(Items.PAPER)
			.requires(ModItems.TREE_BARK.get())
			.requires(ModItems.TREE_BARK.get())
			.requires(ModItems.TREE_BARK.get())
			.unlockedBy("has_tree_bark", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TREE_BARK.get()))
			.save(output, FARMERS_DELIGHT.path("paper_from_tree_bark"));
	}

	private static void recipesCanvasSigns(Consumer<FinishedRecipe> output) {
		ShapedRecipeBuilder.shaped(ModItems.CANVAS_SIGN.get(), 3)
			.pattern("w#w")
			.pattern("w#w")
			.pattern(" / ")
			.define('w', ItemTags.PLANKS)
			.define('#', ModItems.CANVAS.get())
			.define('/', Items.STICK)
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.save(output);

		canvasSignDyeing(output, ModItems.WHITE_CANVAS_SIGN.get(), ConventionalItemTags.WHITE_DYES);
		canvasSignDyeing(output, ModItems.ORANGE_CANVAS_SIGN.get(), ConventionalItemTags.ORANGE_DYES);
		canvasSignDyeing(output, ModItems.MAGENTA_CANVAS_SIGN.get(), ConventionalItemTags.MAGENTA_DYES);
		canvasSignDyeing(output, ModItems.LIGHT_BLUE_CANVAS_SIGN.get(), ConventionalItemTags.LIGHT_BLUE_DYES);
		canvasSignDyeing(output, ModItems.YELLOW_CANVAS_SIGN.get(), ConventionalItemTags.YELLOW_DYES);
		canvasSignDyeing(output, ModItems.LIME_CANVAS_SIGN.get(), ConventionalItemTags.LIME_DYES);
		canvasSignDyeing(output, ModItems.PINK_CANVAS_SIGN.get(), ConventionalItemTags.PINK_DYES);
		canvasSignDyeing(output, ModItems.GRAY_CANVAS_SIGN.get(), ConventionalItemTags.GRAY_DYES);
		canvasSignDyeing(output, ModItems.LIGHT_GRAY_CANVAS_SIGN.get(), ConventionalItemTags.LIGHT_GRAY_DYES);
		canvasSignDyeing(output, ModItems.CYAN_CANVAS_SIGN.get(), ConventionalItemTags.CYAN_DYES);
		canvasSignDyeing(output, ModItems.PURPLE_CANVAS_SIGN.get(), ConventionalItemTags.PURPLE_DYES);
		canvasSignDyeing(output, ModItems.BLUE_CANVAS_SIGN.get(), ConventionalItemTags.BLUE_DYES);
		canvasSignDyeing(output, ModItems.BROWN_CANVAS_SIGN.get(), ConventionalItemTags.BROWN_DYES);
		canvasSignDyeing(output, ModItems.GREEN_CANVAS_SIGN.get(), ConventionalItemTags.GREEN_DYES);
		canvasSignDyeing(output, ModItems.RED_CANVAS_SIGN.get(), ConventionalItemTags.RED_DYES);
		canvasSignDyeing(output, ModItems.BLACK_CANVAS_SIGN.get(), ConventionalItemTags.BLACK_DYES);
	}

	private void recipesBlocks(Consumer<FinishedRecipe> output) {
		ShapedRecipeBuilder.shaped(ModBlocks.STOVE.get())
			.pattern("iii")
			.pattern("B B")
			.pattern("BCB")
			.define('i', Items.IRON_INGOT)
			.define('B', Blocks.BRICKS)
			.define('C', Blocks.CAMPFIRE)
			.unlockedBy("has_campfire", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.CAMPFIRE))
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.COOKING_POT.get())
			.pattern("bSb")
			.pattern("iWi")
			.pattern("iii")
			.define('b', Items.BRICK)
			.define('i', Items.IRON_INGOT)
			.define('S', Items.WOODEN_SHOVEL)
			.define('W', ConventionalItemTags.WATER_BUCKETS)
			.unlockedBy("has_iron_ingot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.IRON_INGOT))
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.WOODEN_BASKET.get())
			.pattern("/ /")
			.pattern("# #")
			.pattern("/#/")
			.define('/', Items.STICK)
			.define('#', ModItems.CANVAS.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.BAMBOO_BASKET.get())
			.pattern("/ /")
			.pattern("# #")
			.pattern("/#/")
			.define('/', Items.BAMBOO)
			.define('#', ModItems.CANVAS.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.CUTTING_BOARD.get())
			.pattern("/##")
			.pattern("/##")
			.define('/', Items.STICK)
			.define('#', ItemTags.PLANKS)
			.unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.SKILLET.get())
			.pattern(" ##")
			.pattern(" ##")
			.pattern("/  ")
			.define('/', Items.BRICK)
			.define('#', Items.IRON_INGOT)
			.unlockedBy("has_brick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BRICK))
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.OAK_CABINET.get())
			.pattern("___")
			.pattern("D D")
			.pattern("___")
			.define('_', Items.OAK_SLAB)
			.define('D', Items.OAK_TRAPDOOR)
			.unlockedBy("has_oak_trapdoor", InventoryChangeTrigger.TriggerInstance.hasItems(Items.OAK_TRAPDOOR))
			.group("fd_cabinet")
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.BIRCH_CABINET.get())
			.pattern("___")
			.pattern("D D")
			.pattern("___")
			.define('_', Items.BIRCH_SLAB)
			.define('D', Items.BIRCH_TRAPDOOR)
			.unlockedBy("has_birch_trapdoor", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BIRCH_TRAPDOOR))
			.group("fd_cabinet")
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.SPRUCE_CABINET.get())
			.pattern("___")
			.pattern("D D")
			.pattern("___")
			.define('_', Items.SPRUCE_SLAB)
			.define('D', Items.SPRUCE_TRAPDOOR)
			.unlockedBy("has_spruce_trapdoor", InventoryChangeTrigger.TriggerInstance.hasItems(Items.SPRUCE_TRAPDOOR))
			.group("fd_cabinet")
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.JUNGLE_CABINET.get())
			.pattern("___")
			.pattern("D D")
			.pattern("___")
			.define('_', Items.JUNGLE_SLAB)
			.define('D', Items.JUNGLE_TRAPDOOR)
			.unlockedBy("has_jungle_trapdoor", InventoryChangeTrigger.TriggerInstance.hasItems(Items.JUNGLE_TRAPDOOR))
			.group("fd_cabinet")
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.ACACIA_CABINET.get())
			.pattern("___")
			.pattern("D D")
			.pattern("___")
			.define('_', Items.ACACIA_SLAB)
			.define('D', Items.ACACIA_TRAPDOOR)
			.unlockedBy("has_acacia_trapdoor", InventoryChangeTrigger.TriggerInstance.hasItems(Items.ACACIA_TRAPDOOR))
			.group("fd_cabinet")
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.DARK_OAK_CABINET.get())
			.pattern("___")
			.pattern("D D")
			.pattern("___")
			.define('_', Items.DARK_OAK_SLAB)
			.define('D', Items.DARK_OAK_TRAPDOOR)
			.unlockedBy("has_dark_oak_trapdoor", InventoryChangeTrigger.TriggerInstance.hasItems(Items.DARK_OAK_TRAPDOOR))
			.group("fd_cabinet")
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.CRIMSON_CABINET.get())
			.pattern("___")
			.pattern("D D")
			.pattern("___")
			.define('_', Items.CRIMSON_SLAB)
			.define('D', Items.CRIMSON_TRAPDOOR)
			.unlockedBy("has_crimson_trapdoor", InventoryChangeTrigger.TriggerInstance.hasItems(Items.CRIMSON_TRAPDOOR))
			.group("fd_cabinet")
			.save(output);
		ShapedRecipeBuilder.shaped(ModBlocks.WARPED_CABINET.get())
			.pattern("___")
			.pattern("D D")
			.pattern("___")
			.define('_', Items.WARPED_SLAB)
			.define('D', Items.WARPED_TRAPDOOR)
			.unlockedBy("has_warped_trapdoor", InventoryChangeTrigger.TriggerInstance.hasItems(Items.WARPED_TRAPDOOR))
			.group("fd_cabinet")
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.ROPE.get(), 4)
			.pattern("s")
			.pattern("s")
			.define('s', ModItems.STRAW.get())
			.unlockedBy("has_straw", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.STRAW.get()))
			.group("fd_rope")
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.ROPE.get(), 4)
			.requires(ModItems.SAFETY_NET.get())
			.unlockedBy("has_safety_net", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SAFETY_NET.get()))
			.group("fd_rope")
			.save(output, FARMERS_DELIGHT.path("rope_from_safety_net"));
		ShapedRecipeBuilder.shaped(ModItems.SAFETY_NET.get(), 1)
			.pattern("rr")
			.pattern("rr")
			.define('r', ModItems.ROPE.get())
			.unlockedBy("has_rope", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ROPE.get()))
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.ROPE_FENCE.get(), 3)
			.pattern("r/r")
			.pattern("r/r")
			.define('/', Items.STICK)
			.define('r', ModItems.ROPE.get())
			.unlockedBy("has_rope", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ROPE.get()))
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.ROPE_FENCE_GATE.get())
			.pattern("/r/")
			.pattern("/r/")
			.define('/', Items.STICK)
			.define('r', ModItems.ROPE.get())
			.unlockedBy("has_rope", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ROPE.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.CANVAS_RUG.get(), 2)
			.requires(ModItems.CANVAS.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.CANVAS.get(), 1)
			.requires(ModItems.CANVAS_RUG.get())
			.requires(ModItems.CANVAS_RUG.get())
			.unlockedBy("has_canvas_rug", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS_RUG.get()))
			.group("fd_canvas")
			.save(output, FARMERS_DELIGHT.path("canvas_from_canvas_rug"));
		ShapelessRecipeBuilder.shapeless(ModItems.ORGANIC_COMPOST.get(), 1)
			.requires(Items.DIRT)
			.requires(Items.ROTTEN_FLESH)
			.requires(Items.ROTTEN_FLESH)
			.requires(ModItems.STRAW.get())
			.requires(ModItems.STRAW.get())
			.requires(Items.BONE_MEAL)
			.requires(Items.BONE_MEAL)
			.requires(Items.BONE_MEAL)
			.requires(Items.BONE_MEAL)
			.unlockedBy("has_rotten_flesh", InventoryChangeTrigger.TriggerInstance.hasItems(Items.ROTTEN_FLESH))
			.unlockedBy("has_straw", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.STRAW.get()))
			.group("fd_organic_compost")
			.save(output, FARMERS_DELIGHT.path("organic_compost_from_rotten_flesh"));
		ShapelessRecipeBuilder.shapeless(ModItems.ORGANIC_COMPOST.get(), 1)
			.requires(Items.DIRT)
			.requires(ModItems.STRAW.get())
			.requires(ModItems.STRAW.get())
			.requires(Items.BONE_MEAL)
			.requires(Items.BONE_MEAL)
			.requires(ModItems.TREE_BARK.get())
			.requires(ModItems.TREE_BARK.get())
			.requires(ModItems.TREE_BARK.get())
			.requires(ModItems.TREE_BARK.get())
			.unlockedBy("has_tree_bark", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TREE_BARK.get()))
			.unlockedBy("has_straw", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.STRAW.get()))
			.group("fd_organic_compost")
			.save(output, FARMERS_DELIGHT.path("organic_compost_from_tree_bark"));
		ShapedRecipeBuilder.shaped(ModItems.TATAMI.get(), 2)
			.pattern("cs")
			.pattern("sc")
			.define('c', ModItems.CANVAS.get())
			.define('s', ModItems.STRAW.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.group("fd_tatami")
			.save(output);

		// BREAKING DOWN
		ShapelessRecipeBuilder.shapeless(ModItems.FULL_TATAMI_MAT.get(), 2)
			.requires(ModItems.TATAMI.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.group("fd_full_tatami_mat")
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.HALF_TATAMI_MAT.get(), 2)
			.requires(ModItems.FULL_TATAMI_MAT.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.save(output);

		// COMBINING BACK
		ShapelessRecipeBuilder.shapeless(ModItems.FULL_TATAMI_MAT.get(), 1)
			.requires(ModItems.HALF_TATAMI_MAT.get())
			.requires(ModItems.HALF_TATAMI_MAT.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.group("fd_full_tatami_mat")
			.save(output, FARMERS_DELIGHT.path("full_tatami_mat_from_halves"));
		ShapelessRecipeBuilder.shapeless(ModItems.TATAMI.get(), 1)
			.requires(ModItems.FULL_TATAMI_MAT.get())
			.requires(ModItems.FULL_TATAMI_MAT.get())
			.unlockedBy("has_canvas", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CANVAS.get()))
			.group("fd_tatami")
			.save(output, FARMERS_DELIGHT.path("tatami_block_from_full"));
	}

	private void recipesStorageBlocks(Consumer<FinishedRecipe> output) {
		// Items from Farmer's Delight
		crateBlock(output, ModItems.CABBAGE_CRATE.get(), ModItems.CABBAGE.get(), "fd_cabbage", false);
		crateBlock(output, ModItems.TOMATO_CRATE.get(), ModItems.TOMATO.get(), "", false);
		crateBlock(output, ModItems.ONION_CRATE.get(), ModItems.ONION.get(), "", false);
		baleBlock(output, ModItems.STRAW_BALE.get(), ModItems.STRAW.get(), "", false);
		baleBlock(output, ModItems.RICE_BALE.get(), ModItems.RICE_PANICLE.get(), "", false);
		bagBlock(output, ModItems.RICE_BAG.get(), ModItems.RICE.get(), "fd_rice", false);

		// Items from Minecraft
		crateBlock(output, ModItems.BEETROOT_CRATE.get(), Items.BEETROOT, "", true);
		crateBlock(output, ModItems.CARROT_CRATE.get(), Items.CARROT, "", true);
		crateBlock(output, ModItems.POTATO_CRATE.get(), Items.POTATO, "", true);
		crateBlock(output, ModItems.APPLE_CRATE.get(), Items.APPLE, "", true);
		crateBlock(output, ModItems.GOLDEN_APPLE_CRATE.get(), Items.GOLDEN_APPLE, "golden_apple", true);
		crateBlock(output, ModItems.GOLDEN_CARROT_CRATE.get(), Items.GOLDEN_CARROT, "golden_carrot", true);
		crateBlock(output, ModItems.CHORUS_FRUIT_CRATE.get(), Items.CHORUS_FRUIT, "", true);
		crateBlock(output, ModItems.BROWN_MUSHROOM_CRATE.get(), Items.BROWN_MUSHROOM, "", true);
		crateBlock(output, ModItems.RED_MUSHROOM_CRATE.get(), Items.RED_MUSHROOM, "", true);
		cartonBlock(output, ModItems.EGG_CARTON.get(), Items.EGG, "", true);
		bagBlock(output, ModItems.SWEET_BERRIES_BAG.get(), Items.SWEET_BERRIES, "", true);
		bagBlock(output, ModItems.GLOW_BERRIES_BAG.get(), Items.GLOW_BERRIES, "", true);
		bagBlock(output, ModItems.COCOA_BEANS_BAG.get(), Items.COCOA_BEANS, "", true);
	}

	private static void recipesTools(Consumer<FinishedRecipe> output) {
		ShapedRecipeBuilder.shaped(ModItems.FLINT_KNIFE.get())
			.pattern("m")
			.pattern("s")
			.define('m', Items.FLINT)
			.define('s', Items.STICK)
			.unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.IRON_KNIFE.get())
			.pattern("m")
			.pattern("s")
			.define('m', Items.IRON_INGOT)
			.define('s', Items.STICK)
			.unlockedBy("has_iron_ingot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.IRON_INGOT))
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.DIAMOND_KNIFE.get())
			.pattern("m")
			.pattern("s")
			.define('m', Items.DIAMOND)
			.define('s', Items.STICK)
			.unlockedBy("has_diamond", InventoryChangeTrigger.TriggerInstance.hasItems(Items.DIAMOND))
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.GOLDEN_KNIFE.get())
			.pattern("m")
			.pattern("s")
			.define('m', Items.GOLD_INGOT)
			.define('s', Items.STICK)
			.unlockedBy("has_gold_ingot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GOLD_INGOT))
			.save(output);
		UpgradeRecipeBuilder.smithing(Ingredient.of(ModItems.DIAMOND_KNIFE.get()), Ingredient.of(Items.NETHERITE_INGOT), ModItems.NETHERITE_KNIFE.get())
			.unlocks("has_netherite_ingot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_INGOT))
			.save(output, FarmersDelight.MOD_ID + ":netherite_knife_smithing");
	}

	private static void recipesMaterials(Consumer<FinishedRecipe> output) {
		ShapedRecipeBuilder.shaped(ModItems.CANVAS.get())
			.pattern("##")
			.pattern("##")
			.define('#', ModItems.STRAW.get())
			.unlockedBy("has_straw", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.STRAW.get()))
			.group("fd_canvas")
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.RICE.get())
			.requires(ModItems.RICE_PANICLE.get())
			.unlockedBy("has_rice_panicle", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.RICE_PANICLE.get()))
			.group("fd_rice")
			.save(output);
	}

	private static void recipesFoodstuffs(Consumer<FinishedRecipe> output) {
		ShapelessRecipeBuilder.shapeless(ModItems.TOMATO_SEEDS.get())
			.requires(Ingredient.of(ModItems.TOMATO.get(), ModItems.ROTTEN_TOMATO.get()))
			.unlockedBy("has_tomato", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TOMATO.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.MILK_BOTTLE.get(), 4)
			.requires(Items.MILK_BUCKET)
			.requires(Items.GLASS_BOTTLE)
			.requires(Items.GLASS_BOTTLE)
			.requires(Items.GLASS_BOTTLE)
			.requires(Items.GLASS_BOTTLE)
			.unlockedBy("has_milk_bucket", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MILK_BUCKET))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.MELON_JUICE.get(), 1)
			.requires(Items.MELON_SLICE)
			.requires(Items.MELON_SLICE)
			.requires(Items.SUGAR)
			.requires(Items.MELON_SLICE)
			.requires(Items.MELON_SLICE)
			.requires(Items.GLASS_BOTTLE)
			.unlockedBy("has_melon_slice", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MELON_SLICE))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.WHEAT_DOUGH.get(), 3)
			.requires(Items.WHEAT)
			.requires(Items.WHEAT)
			.requires(Items.WHEAT)
			.requires(Items.EGG)
			.group("fd_dough")
			.unlockedBy("has_wheat", InventoryChangeTrigger.TriggerInstance.hasItems(Items.WHEAT))
			.save(output, FARMERS_DELIGHT.path("wheat_dough_from_egg"));
		ShapedRecipeBuilder.shaped(ModItems.PIE_CRUST.get(), 1)
			.pattern("wMw")
			.pattern(" w ")
			.define('w', Items.WHEAT)
			.define('M', ConventionalTags.DRINKS_MILK)
			.unlockedBy("has_wheat", InventoryChangeTrigger.TriggerInstance.hasItems(Items.WHEAT))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.SWEET_BERRY_COOKIE.get(), 8)
			.requires(Items.SWEET_BERRIES)
			.requires(Items.WHEAT)
			.requires(Items.WHEAT)

			.unlockedBy("has_sweet_berries", InventoryChangeTrigger.TriggerInstance.hasItems(Items.SWEET_BERRIES))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.HONEY_COOKIE.get(), 8)
			.requires(Items.HONEY_BOTTLE)
			.requires(Items.WHEAT)
			.requires(Items.WHEAT)
			.unlockedBy("has_honey_bottle", InventoryChangeTrigger.TriggerInstance.hasItems(Items.HONEY_BOTTLE))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.CABBAGE.get())
			.requires(ModItems.CABBAGE_LEAF.get())
			.requires(ModItems.CABBAGE_LEAF.get())
			.unlockedBy("has_cabbage_leaf", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CABBAGE_LEAF.get()))
			.group("fd_cabbage")
			.save(output, FARMERS_DELIGHT.path("cabbage_from_leaves"));
		ShapelessRecipeBuilder.shapeless(ModItems.HORSE_FEED.get(), 1)
			.requires(Ingredient.of(Items.HAY_BLOCK, ModItems.RICE_BALE.get()))
			.requires(Items.APPLE)
			.requires(Items.APPLE)
			.requires(Items.GOLDEN_CARROT)
			.unlockedBy("has_golden_carrot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GOLDEN_CARROT))
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.MELON_POPSICLE.get(), 1)
			.pattern(" mm")
			.pattern("imm")
			.pattern("-i ")
			.define('m', Items.MELON_SLICE)
			.define('i', Items.ICE)
			.define('-', Items.STICK)
			.unlockedBy("has_melon", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MELON_SLICE))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.FRUIT_SALAD.get(), 1)
			.requires(Items.APPLE)
			.requires(Items.MELON_SLICE)
			.requires(Items.MELON_SLICE)
			.requires(Items.SWEET_BERRIES)
			.requires(Items.SWEET_BERRIES)
			.requires(ModItems.PUMPKIN_SLICE.get())
			.requires(Items.BOWL)
			.unlockedBy("has_fruits", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MELON_SLICE, Items.SWEET_BERRIES, Items.APPLE, ModItems.PUMPKIN_SLICE.get()))
			.save(output);
	}

	private static void recipesFoodBlocks(Consumer<FinishedRecipe> output) {
		ShapedRecipeBuilder.shaped(ModItems.APPLE_PIE.get(), 1)
			.pattern("###")
			.pattern("aaa")
			.pattern("xOx")
			.define('#', Items.WHEAT)
			.define('a', Items.APPLE)
			.define('x', Items.SUGAR)
			.define('O', ModItems.PIE_CRUST.get())
			.unlockedBy("has_pie_crust", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PIE_CRUST.get()))
			.group("fd_apple_pie")
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.APPLE_PIE.get(), 1)
			.pattern("##")
			.pattern("##")
			.define('#', ModItems.APPLE_PIE_SLICE.get())
			.unlockedBy("has_apple_pie_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.APPLE_PIE_SLICE.get()))
			.group("fd_apple_pie")
			.save(output, FARMERS_DELIGHT.path("apple_pie_from_slices"));
		ShapedRecipeBuilder.shaped(ModItems.SWEET_BERRY_CHEESECAKE.get(), 1)
			.pattern("sss")
			.pattern("sss")
			.pattern("mOm")
			.define('s', Items.SWEET_BERRIES)
			.define('m', ConventionalTags.DRINKS_MILK)
			.define('O', ModItems.PIE_CRUST.get())
			.unlockedBy("has_pie_crust", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PIE_CRUST.get()))
			.group("fd_sweet_berry_cheesecake")
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.SWEET_BERRY_CHEESECAKE.get(), 1)
			.pattern("##")
			.pattern("##")
			.define('#', ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get())
			.unlockedBy("has_sweet_berry_cheesecake_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get()))
			.group("fd_sweet_berry_cheesecake")
			.save(output, FARMERS_DELIGHT.path("sweet_berry_cheesecake_from_slices"));
		ShapedRecipeBuilder.shaped(ModItems.CHOCOLATE_PIE.get(), 1)
			.pattern("ccc")
			.pattern("mmm")
			.pattern("xOx")
			.define('c', Items.COCOA_BEANS)
			.define('m', ConventionalTags.DRINKS_MILK)
			.define('x', Items.SUGAR)
			.define('O', ModItems.PIE_CRUST.get())
			.unlockedBy("has_pie_crust", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PIE_CRUST.get()))
			.group("fd_chocolate_pie")
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.CHOCOLATE_PIE.get(), 1)
			.pattern("##")
			.pattern("##")
			.define('#', ModItems.CHOCOLATE_PIE_SLICE.get())
			.unlockedBy("has_chocolate_pie_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CHOCOLATE_PIE_SLICE.get()))
			.group("fd_chocolate_pie")
			.save(output, FARMERS_DELIGHT.path("chocolate_pie_from_slices"));
		ShapedRecipeBuilder.shaped(Items.PUMPKIN_PIE, 2)
			.pattern("cec")
			.pattern("csc")
			.pattern(" O ")
			.define('c', ModItems.PUMPKIN_SLICE.get())
			.define('e', Items.EGG)
			.define('s', Items.SUGAR)
			.define('O', ModItems.PIE_CRUST.get())
			.unlockedBy("has_pie_crust", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PIE_CRUST.get()))
			.group("fd_pumpkin_pie")
			.save(output, FARMERS_DELIGHT.path("pumpkin_pie_from_pie_crust"));
		ShapedRecipeBuilder.shaped(Items.PUMPKIN_PIE, 1)
			.pattern("##")
			.pattern("##")
			.define('#', ModItems.PUMPKIN_PIE_SLICE.get())
			.unlockedBy("has_pumpkin_pie_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PUMPKIN_PIE_SLICE.get()))
			.group("fd_pumpkin_pie")
			.save(output, FARMERS_DELIGHT.path("pumpkin_pie_from_slices"));
	}

	private static void recipesCraftedMeals(Consumer<FinishedRecipe> output) {
		ShapelessRecipeBuilder.shapeless(ModItems.MIXED_SALAD.get())
			.requires(CommonTags.Items.FOODS_LEAFY_GREEN)
			.requires(CommonTags.Items.CROPS_TOMATO)
			.requires(Items.BEETROOT)
			.requires(Items.BOWL)
			.unlockedBy("has_bowl", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BOWL))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.NETHER_SALAD.get())
			.requires(Items.CRIMSON_FUNGUS)
			.requires(Items.WARPED_FUNGUS)
			.requires(Items.BOWL)
			.unlockedBy("has_bowl", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BOWL))
			.save(output);

		ShapelessRecipeBuilder.shapeless(ModItems.MEAT_SKEWER.get())
			.requires(Items.STICK)
			.requires(rawMeat())
			.requires(rawMeat())
			.unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
			.save(output, "meat_skewer_from_meat");
		ShapelessRecipeBuilder.shapeless(ModItems.MEAT_SKEWER.get())
			.requires(Items.STICK)
			.requires(Ingredient.of(CommonTags.Items.FOODS_SAFE_RAW_FISH))
			.requires(Ingredient.of(CommonTags.Items.FOODS_SAFE_RAW_FISH))
			.unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
			.save(output, "meat_skewer_from_fish");

		// I don't even think this is what it's supposed to be, let me open an issue and ask
		// ShapelessRecipeBuilder.shapeless(ModItems.COOKED_MEAT_SKEWER.get())
		// 	.requires(Items.STICK)
		// 	.requires(DefaultCustomIngredients.any(
		// 		Ingredient.of(ConventionalItemTags.RAW_MEAT_FOODS),
		// 		Ingredient.of(ConventionalItemTags.COOKED_FISH_FOODS)
		// 	))
		// 	.requires(DefaultCustomIngredients.any(
		// 		Ingredient.of(ConventionalItemTags.RAW_MEAT_FOODS),
		// 		Ingredient.of(ConventionalItemTags.COOKED_FISH_FOODS)
		// 	))
		// 	.unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
		// 	.save(output, FARMERS_DELIGHT.path("cooked_meat_skewer_from_crafting"));

		ShapelessRecipeBuilder.shapeless(ModItems.VEGETABLE_SKEWER.get())
			.requires(Items.STICK)
			.requires(mushrooms())
			.requires(mushrooms())
			.unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
			.save(output, "vegetable_skewer_from_mushroom");
		ShapelessRecipeBuilder.shapeless(ModItems.VEGETABLE_SKEWER.get())
			.requires(Items.STICK)
			.requires(veggieFoods())
			.requires(veggieFoods())
			.unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
			.save(output, "vegetable_skewer_from_vegetable");

		ShapelessRecipeBuilder.shapeless(ModItems.EGG_SANDWICH.get())
			.requires(Items.BREAD)
			.requires(CommonTags.Items.FOODS_COOKED_EGG)
			.requires(CommonTags.Items.FOODS_COOKED_EGG)
			.unlockedBy("has_fried_egg", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.FRIED_EGG.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.CHICKEN_SANDWICH.get())
			.requires(Items.BREAD)
			.requires(CommonTags.Items.FOODS_COOKED_CHICKEN)
			.requires(CommonTags.Items.FOODS_LEAFY_GREEN)
			.requires(Items.CARROT)
			.unlockedBy("has_cooked_chicken", InventoryChangeTrigger.TriggerInstance.hasItems(Items.COOKED_CHICKEN))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.HAMBURGER.get())
			.requires(Items.BREAD)
			.requires(ModItems.BEEF_PATTY.get())
			.requires(CommonTags.Items.FOODS_LEAFY_GREEN)
			.requires(CommonTags.Items.CROPS_TOMATO)
			.requires(CommonTags.Items.CROPS_ONION)
			.unlockedBy("has_beef_patty", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BEEF_PATTY.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.BACON_SANDWICH.get())
			.requires(Items.BREAD)
			.requires(CommonTags.Items.FOODS_COOKED_BACON)
			.requires(CommonTags.Items.FOODS_LEAFY_GREEN)
			.requires(CommonTags.Items.CROPS_TOMATO)
			.unlockedBy("has_bacon", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COOKED_BACON.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.MUTTON_WRAP.get())
			.requires(Items.BREAD)
			.requires(CommonTags.Items.FOODS_COOKED_MUTTON)
			.requires(CommonTags.Items.FOODS_LEAFY_GREEN)
			.requires(CommonTags.Items.CROPS_ONION)
			.unlockedBy("has_mutton", InventoryChangeTrigger.TriggerInstance.hasItems(Items.COOKED_MUTTON))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.STUFFED_POTATO.get())
			.requires(Items.BAKED_POTATO)
			.requires(CommonTags.Items.FOODS_COOKED_BEEF)
			.requires(ConventionalTags.DRINKS_MILK)
			.unlockedBy("has_baked_potato", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BAKED_POTATO))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.SALMON_ROLL.get(), 2)
			.requires(ModItems.SALMON_SLICE.get())
			.requires(ModItems.SALMON_SLICE.get())
			.requires(ModItems.COOKED_RICE.get())
			.unlockedBy("has_salmon_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SALMON_SLICE.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.COD_ROLL.get(), 2)
			.requires(ModItems.COD_SLICE.get())
			.requires(ModItems.COD_SLICE.get())
			.requires(ModItems.COOKED_RICE.get())
			.unlockedBy("has_cod_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COD_SLICE.get()))
			.save(output);
		ShapedRecipeBuilder.shaped(ModItems.KELP_ROLL.get(), 1)
			.pattern("RXR")
			.pattern("###")
			.define('#', Items.DRIED_KELP)
			.define('R', ModItems.COOKED_RICE.get())
			.define('X', veggieFoods())
			.unlockedBy("has_dried_kelp", InventoryChangeTrigger.TriggerInstance.hasItems(Items.DRIED_KELP))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.GRILLED_SALMON.get())
			.requires(CommonTags.Items.FOODS_COOKED_SALMON)
			.requires(Items.SWEET_BERRIES)
			.requires(Items.BOWL)
			.requires(CommonTags.Items.CROPS_CABBAGE)
			.requires(CommonTags.Items.CROPS_ONION)
			.unlockedBy("has_salmon", InventoryChangeTrigger.TriggerInstance.hasItems(Items.SALMON))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.STEAK_AND_POTATOES.get())
			.requires(Items.BAKED_POTATO)
			.requires(Items.COOKED_BEEF)
			.requires(Items.BOWL)
			.requires(CommonTags.Items.CROPS_ONION)
			.requires(ModItems.COOKED_RICE.get())
			.unlockedBy("has_baked_potato", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BAKED_POTATO))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.ROASTED_MUTTON_CHOPS.get())
			.requires(ModItems.COOKED_MUTTON_CHOPS.get())
			.requires(Items.BEETROOT)
			.requires(Items.BOWL)
			.requires(ModItems.COOKED_RICE.get())
			.requires(CommonTags.Items.CROPS_TOMATO)
			.unlockedBy("has_mutton", InventoryChangeTrigger.TriggerInstance.hasItems(Items.COOKED_MUTTON))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.BACON_AND_EGGS.get())
			.requires(CommonTags.Items.FOODS_COOKED_BACON)
			.requires(CommonTags.Items.FOODS_COOKED_BACON)
			.requires(Items.BOWL)
			.requires(CommonTags.Items.FOODS_COOKED_EGG)
			.requires(CommonTags.Items.FOODS_COOKED_EGG)
			.unlockedBy("has_bacon", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COOKED_BACON.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.ROAST_CHICKEN_BLOCK.get())
			.requires(CommonTags.Items.CROPS_ONION)
			.requires(Items.EGG)
			.requires(Items.BREAD)
			.requires(Items.CARROT)
			.requires(Items.COOKED_CHICKEN)
			.requires(Items.BAKED_POTATO)
			.requires(Items.CARROT)
			.requires(Items.BOWL)
			.requires(Items.BAKED_POTATO)
			.unlockedBy("has_cooked_chicken", InventoryChangeTrigger.TriggerInstance.hasItems(Items.COOKED_CHICKEN))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.SHEPHERDS_PIE_BLOCK.get())
			.requires(Items.BAKED_POTATO)
			.requires(ConventionalTags.DRINKS_MILK)
			.requires(Items.BAKED_POTATO)
			.requires(CommonTags.Items.FOODS_COOKED_MUTTON)
			.requires(CommonTags.Items.FOODS_COOKED_MUTTON)
			.requires(CommonTags.Items.FOODS_COOKED_MUTTON)
			.requires(CommonTags.Items.CROPS_ONION)
			.requires(Items.BOWL)
			.requires(CommonTags.Items.CROPS_ONION)
			.unlockedBy("has_cooked_mutton", InventoryChangeTrigger.TriggerInstance.hasItems(Items.COOKED_MUTTON))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.HONEY_GLAZED_HAM_BLOCK.get())
			.requires(Items.SWEET_BERRIES)
			.requires(Items.HONEY_BOTTLE)
			.requires(Items.SWEET_BERRIES)
			.requires(Items.SWEET_BERRIES)
			.requires(ModItems.SMOKED_HAM.get())
			.requires(Items.SWEET_BERRIES)
			.requires(ModItems.COOKED_RICE.get())
			.requires(Items.BOWL)
			.requires(ModItems.COOKED_RICE.get())
			.unlockedBy("has_smoked_ham", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SMOKED_HAM.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.GLEAMING_SALAD_BLOCK.get())
			.requires(Items.GLOW_BERRIES)
			.requires(Items.HONEY_BOTTLE)
			.requires(Items.GLOW_BERRIES)
			.requires(CommonTags.Items.CROPS_TOMATO)
			.requires(Items.GOLDEN_CARROT)
			.requires(Items.BEETROOT)
			.requires(ModItems.CABBAGE.get())
			.requires(Items.BOWL)
			.requires(ModItems.CABBAGE.get())
			.unlockedBy("has_glow_berries", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.GLOW_BERRY_CUSTARD.get()))
			.save(output);
		ShapelessRecipeBuilder.shapeless(ModItems.RICE_ROLL_MEDLEY_BLOCK.get())
			.requires(ModItems.KELP_ROLL_SLICE.get())
			.requires(ModItems.KELP_ROLL_SLICE.get())
			.requires(ModItems.KELP_ROLL_SLICE.get())
			.requires(ModItems.SALMON_ROLL.get())
			.requires(ModItems.SALMON_ROLL.get())
			.requires(ModItems.SALMON_ROLL.get())
			.requires(ModItems.COD_ROLL.get())
			.requires(Items.BOWL)
			.requires(ModItems.COD_ROLL.get())
			.unlockedBy("has_rice_roll", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SALMON_ROLL.get(), ModItems.COD_ROLL.get(), ModItems.KELP_ROLL_SLICE.get()))
			.save(output);
	}

	/**
	 * Adds recipes for converting between a storage block (3x3) and the item it stores.
	 * If "group" is empty, no group will be added to the block-to-item recipe.
	 */
	public void storageBlock(Consumer<FinishedRecipe> output, ItemLike storageBlock, ItemLike storedItem, String storageType, String group, boolean usesConfig) {
		String blockName = Registry.ITEM.getKey(storageBlock.asItem()).getPath();
		String itemName = Registry.ITEM.getKey(storedItem.asItem()).getPath();

		ShapedRecipeBuilder.shaped(storageBlock)
			.pattern("###")
			.pattern("###")
			.pattern("###")
			.define('#', storedItem)
			.unlockedBy("has_" + itemName, InventoryChangeTrigger.TriggerInstance.hasItems(storedItem))
			.save(usesConfig ? withConditions(output, VanillaCrateEnabledCondition.provider()) : output, FARMERS_DELIGHT.path(blockName));
		ShapelessRecipeBuilder blockToItem = ShapelessRecipeBuilder.shapeless(storedItem, 9)
			.requires(storageBlock)
			.unlockedBy("has_" + blockName, InventoryChangeTrigger.TriggerInstance.hasItems(storageBlock));

		if (!group.isEmpty()) {
			blockToItem.group(group);
		}

		blockToItem.save(output, FARMERS_DELIGHT.path(itemName + "_from_" + storageType));
	}

	public void crateBlock(Consumer<FinishedRecipe> output, ItemLike storageBlock, ItemLike storedItem, String group, boolean usesConfig) {
		storageBlock(output, storageBlock, storedItem, "crate", group, usesConfig);
	}

	public void cartonBlock(Consumer<FinishedRecipe> output, ItemLike storageBlock, ItemLike storedItem, String group, boolean usesConfig) {
		storageBlock(output, storageBlock, storedItem, "carton", group, usesConfig);
	}

	public void bagBlock(Consumer<FinishedRecipe> output, ItemLike storageBlock, ItemLike storedItem, String group, boolean usesConfig) {
		storageBlock(output, storageBlock, storedItem, "bag", group, usesConfig);
	}

	public void baleBlock(Consumer<FinishedRecipe> output, ItemLike storageBlock, ItemLike storedItem, String group, boolean usesConfig) {
		storageBlock(output, storageBlock, storedItem, "bale", group, usesConfig);
	}
}
