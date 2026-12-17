package vectorwing.farmersdelight.common.registry;

import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.*;
import vectorwing.farmersdelight.common.utility.TextUtils;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

@SuppressWarnings("unused")
public class ModItems {

	// Helper methods
	public static Item.Properties basicItem() {
		return new Item.Properties().tab(FarmersDelight.CREATIVE_TAB);
	}

	public static Item.Properties foodItem(FoodProperties food) {
		return basicItem().food(food);
	}

	public static Item.Properties bowlFoodItem(FoodProperties food) {
		return foodItem(food).craftRemainder(Items.BOWL).stacksTo(16);
	}

	public static Item.Properties drinkItem() {
		return basicItem().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16);
	}

	// Blocks
	public static final Supplier<Item> STOVE = registerItem("stove",
		() -> new BlockItem(ModBlocks.STOVE.get(), basicItem()));
	public static final Supplier<Item> COOKING_POT = registerItem("cooking_pot",
		() -> new CookingPotItem(ModBlocks.COOKING_POT.get(), basicItem().stacksTo(1)));
	public static final Supplier<Item> SKILLET = registerItem("skillet",
		() -> new SkilletItem(ModBlocks.SKILLET.get(), basicItem().stacksTo(1)));
	public static final Supplier<Item> CUTTING_BOARD = registerItem("cutting_board",
		() -> new BlockItem(ModBlocks.CUTTING_BOARD.get(), basicItem()));
	public static final Supplier<Item> WOODEN_BASKET = registerItem("wooden_basket",
		() -> new BlockItem(ModBlocks.WOODEN_BASKET.get(), basicItem()));
	public static final Supplier<Item> BAMBOO_BASKET = registerItem("bamboo_basket",
		() -> new BlockItem(ModBlocks.BAMBOO_BASKET.get(), basicItem()));

	/**
	 * Deprecated reference added for backwards compatibility. Use BAMBOO_BASKET instead.
	 */
	@Deprecated(forRemoval = true)
	public static final Supplier<Item> BASKET = BAMBOO_BASKET;

	public static final Supplier<Item> CARROT_CRATE = registerItem("carrot_crate",
		() -> new BlockItem(ModBlocks.CARROT_CRATE.get(), basicItem()));
	public static final Supplier<Item> POTATO_CRATE = registerItem("potato_crate",
		() -> new BlockItem(ModBlocks.POTATO_CRATE.get(), basicItem()));
	public static final Supplier<Item> BEETROOT_CRATE = registerItem("beetroot_crate",
		() -> new BlockItem(ModBlocks.BEETROOT_CRATE.get(), basicItem()));
	public static final Supplier<Item> CABBAGE_CRATE = registerItem("cabbage_crate",
		() -> new BlockItem(ModBlocks.CABBAGE_CRATE.get(), basicItem()));
	public static final Supplier<Item> TOMATO_CRATE = registerItem("tomato_crate",
		() -> new BlockItem(ModBlocks.TOMATO_CRATE.get(), basicItem()));
	public static final Supplier<Item> ONION_CRATE = registerItem("onion_crate",
		() -> new BlockItem(ModBlocks.ONION_CRATE.get(), basicItem()));
	public static final Supplier<Item> APPLE_CRATE = registerItem("apple_crate",
		() -> new BlockItem(ModBlocks.APPLE_CRATE.get(), basicItem()));
	public static final Supplier<Item> GOLDEN_APPLE_CRATE = registerItem("golden_apple_crate",
		() -> new BlockItem(ModBlocks.GOLDEN_APPLE_CRATE.get(), basicItem()));
	public static final Supplier<Item> GOLDEN_CARROT_CRATE = registerItem("golden_carrot_crate",
		() -> new BlockItem(ModBlocks.GOLDEN_CARROT_CRATE.get(), basicItem()));
	public static final Supplier<Item> CHORUS_FRUIT_CRATE = registerItem("chorus_fruit_crate",
		() -> new BlockItem(ModBlocks.CHORUS_FRUIT_CRATE.get(), basicItem()));
	public static final Supplier<Item> BROWN_MUSHROOM_CRATE = registerItem("brown_mushroom_crate",
		() -> new BlockItem(ModBlocks.BROWN_MUSHROOM_CRATE.get(), basicItem()));
	public static final Supplier<Item> RED_MUSHROOM_CRATE = registerItem("red_mushroom_crate",
		() -> new BlockItem(ModBlocks.RED_MUSHROOM_CRATE.get(), basicItem()));
	public static final Supplier<Item> EGG_CARTON = registerItem("egg_carton",
		() -> new BlockItem(ModBlocks.EGG_CARTON.get(), basicItem()));
	public static final Supplier<Item> STRAW_BALE = registerItem("straw_bale",
		() -> new BlockItem(ModBlocks.STRAW_BALE.get(), basicItem()));
	public static final Supplier<Item> RICE_BALE = registerItem("rice_bale",
		() -> new BlockItem(ModBlocks.RICE_BALE.get(), basicItem()));
	public static final Supplier<Item> RICE_BAG = registerItem("rice_bag",
		() -> new BlockItem(ModBlocks.RICE_BAG.get(), basicItem()));
	public static final Supplier<Item> SWEET_BERRIES_BAG = registerItem("sweet_berries_bag",
		() -> new BlockItem(ModBlocks.SWEET_BERRIES_BAG.get(), basicItem()));
	public static final Supplier<Item> GLOW_BERRIES_BAG = registerItem("glow_berries_bag",
		() -> new BlockItem(ModBlocks.GLOW_BERRIES_BAG.get(), basicItem()));
	public static final Supplier<Item> COCOA_BEANS_BAG = registerItem("cocoa_beans_bag",
		() -> new BlockItem(ModBlocks.COCOA_BEANS_BAG.get(), basicItem()));

	public static final Supplier<Item> SAFETY_NET = registerItem("safety_net",
		() -> new BlockItem(ModBlocks.SAFETY_NET.get(), basicItem()));
	public static final Supplier<Item> OAK_CABINET = registerItem("oak_cabinet",
		() -> new BlockItem(ModBlocks.OAK_CABINET.get(), basicItem()));
	public static final Supplier<Item> SPRUCE_CABINET = registerItem("spruce_cabinet",
		() -> new BlockItem(ModBlocks.SPRUCE_CABINET.get(), basicItem()));
	public static final Supplier<Item> BIRCH_CABINET = registerItem("birch_cabinet",
		() -> new BlockItem(ModBlocks.BIRCH_CABINET.get(), basicItem()));
	public static final Supplier<Item> JUNGLE_CABINET = registerItem("jungle_cabinet",
		() -> new BlockItem(ModBlocks.JUNGLE_CABINET.get(), basicItem()));
	public static final Supplier<Item> ACACIA_CABINET = registerItem("acacia_cabinet",
		() -> new BlockItem(ModBlocks.ACACIA_CABINET.get(), basicItem()));
	public static final Supplier<Item> DARK_OAK_CABINET = registerItem("dark_oak_cabinet",
		() -> new BlockItem(ModBlocks.DARK_OAK_CABINET.get(), basicItem()));
	public static final Supplier<Item> CRIMSON_CABINET = registerItem("crimson_cabinet",
		() -> new BlockItem(ModBlocks.CRIMSON_CABINET.get(), basicItem()));
	public static final Supplier<Item> WARPED_CABINET = registerItem("warped_cabinet",
		() -> new BlockItem(ModBlocks.WARPED_CABINET.get(), basicItem()));
	public static final Supplier<Item> TATAMI = registerItem("tatami",
		() -> new BlockItem(ModBlocks.TATAMI.get(), basicItem()));
	public static final Supplier<Item> FULL_TATAMI_MAT = registerItem("full_tatami_mat",
		() -> new BlockItem(ModBlocks.FULL_TATAMI_MAT.get(), basicItem()));
	public static final Supplier<Item> HALF_TATAMI_MAT = registerItem("half_tatami_mat",
		() -> new BlockItem(ModBlocks.HALF_TATAMI_MAT.get(), basicItem()));
	public static final Supplier<Item> CANVAS_RUG = registerItem("canvas_rug",
		() -> new BlockItem(ModBlocks.CANVAS_RUG.get(), basicItem()));
	public static final Supplier<Item> ROPE_FENCE = registerItem("rope_fence",
		() -> new BlockItem(ModBlocks.ROPE_FENCE.get(), basicItem()));
	public static final Supplier<Item> ROPE_FENCE_GATE = registerItem("rope_fence_gate",
		() -> new BlockItem(ModBlocks.ROPE_FENCE_GATE.get(), basicItem()));
	public static final Supplier<Item> ORGANIC_COMPOST = registerItem("organic_compost",
		() -> new BlockItem(ModBlocks.ORGANIC_COMPOST.get(), basicItem()));
	public static final Supplier<Item> RICH_SOIL = registerItem("rich_soil",
		() -> new BlockItem(ModBlocks.RICH_SOIL.get(), basicItem()));
	public static final Supplier<Item> RICH_SOIL_FARMLAND = registerItem("rich_soil_farmland",
		() -> new BlockItem(ModBlocks.RICH_SOIL_FARMLAND.get(), basicItem()));
	public static final Supplier<Item> ROPE = registerItem("rope",
		() -> new RopeItem(ModBlocks.ROPE.get(), basicItem()));

	// Canvas Signs...
	public static final Supplier<Item> CANVAS_SIGN = registerItem("canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.CANVAS_SIGN.get(), ModBlocks.CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> WHITE_CANVAS_SIGN = registerItem("white_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.WHITE_CANVAS_SIGN.get(), ModBlocks.WHITE_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> LIGHT_GRAY_CANVAS_SIGN = registerItem("light_gray_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.LIGHT_GRAY_CANVAS_SIGN.get(), ModBlocks.LIGHT_GRAY_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> GRAY_CANVAS_SIGN = registerItem("gray_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.GRAY_CANVAS_SIGN.get(), ModBlocks.GRAY_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> BLACK_CANVAS_SIGN = registerItem("black_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.BLACK_CANVAS_SIGN.get(), ModBlocks.BLACK_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> BROWN_CANVAS_SIGN = registerItem("brown_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.BROWN_CANVAS_SIGN.get(), ModBlocks.BROWN_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> RED_CANVAS_SIGN = registerItem("red_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.RED_CANVAS_SIGN.get(), ModBlocks.RED_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> ORANGE_CANVAS_SIGN = registerItem("orange_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.ORANGE_CANVAS_SIGN.get(), ModBlocks.ORANGE_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> YELLOW_CANVAS_SIGN = registerItem("yellow_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.YELLOW_CANVAS_SIGN.get(), ModBlocks.YELLOW_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> LIME_CANVAS_SIGN = registerItem("lime_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.LIME_CANVAS_SIGN.get(), ModBlocks.LIME_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> GREEN_CANVAS_SIGN = registerItem("green_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.GREEN_CANVAS_SIGN.get(), ModBlocks.GREEN_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> CYAN_CANVAS_SIGN = registerItem("cyan_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.CYAN_CANVAS_SIGN.get(), ModBlocks.CYAN_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> LIGHT_BLUE_CANVAS_SIGN = registerItem("light_blue_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.LIGHT_BLUE_CANVAS_SIGN.get(), ModBlocks.LIGHT_BLUE_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> BLUE_CANVAS_SIGN = registerItem("blue_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.BLUE_CANVAS_SIGN.get(), ModBlocks.BLUE_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> PURPLE_CANVAS_SIGN = registerItem("purple_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.PURPLE_CANVAS_SIGN.get(), ModBlocks.PURPLE_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> MAGENTA_CANVAS_SIGN = registerItem("magenta_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.MAGENTA_CANVAS_SIGN.get(), ModBlocks.MAGENTA_CANVAS_WALL_SIGN.get()));
	public static final Supplier<Item> PINK_CANVAS_SIGN = registerItem("pink_canvas_sign",
		() -> new SignItem(basicItem(), ModBlocks.PINK_CANVAS_SIGN.get(), ModBlocks.PINK_CANVAS_WALL_SIGN.get()));

	// Tools
	public static final Supplier<Item> FLINT_KNIFE = registerItem("flint_knife",
		() -> new KnifeItem(ModMaterials.FLINT, 0.5F, -2.0F, basicItem()));
	public static final Supplier<Item> IRON_KNIFE = registerItem("iron_knife",
		() -> new KnifeItem(Tiers.IRON, 0.5F, -2.0F, basicItem()));
	public static final Supplier<Item> DIAMOND_KNIFE = registerItem("diamond_knife",
		() -> new KnifeItem(Tiers.DIAMOND, 0.5F, -2.0F, basicItem()));
	public static final Supplier<Item> NETHERITE_KNIFE = registerItem("netherite_knife",
		() -> new KnifeItem(Tiers.NETHERITE, 0.5F, -2.0F, basicItem().fireResistant()));
	public static final Supplier<Item> GOLDEN_KNIFE = registerItem("golden_knife",
		() -> new KnifeItem(Tiers.GOLD, 0.5F, -2.0F, basicItem()));

	public static final Supplier<Item> STRAW = registerItem("straw", () -> new Item(basicItem()));
	public static final Supplier<Item> CANVAS = registerItem("canvas", () -> new Item(basicItem()));
	public static final Supplier<Item> TREE_BARK = registerItem("tree_bark", () -> new Item(basicItem()));

	// Wild Crops
	public static final Supplier<Item> SANDY_SHRUB = registerItem("sandy_shrub",
		() -> new BlockItem(ModBlocks.SANDY_SHRUB.get(), basicItem()));
	public static final Supplier<Item> WILD_CABBAGES = registerItem("wild_cabbages",
		() -> new BlockItem(ModBlocks.WILD_CABBAGES.get(), basicItem()));
	public static final Supplier<Item> WILD_ONIONS = registerItem("wild_onions",
		() -> new BlockItem(ModBlocks.WILD_ONIONS.get(), basicItem()));
	public static final Supplier<Item> WILD_TOMATOES = registerItem("wild_tomatoes",
		() -> new BlockItem(ModBlocks.WILD_TOMATOES.get(), basicItem()));
	public static final Supplier<Item> WILD_CARROTS = registerItem("wild_carrots",
		() -> new BlockItem(ModBlocks.WILD_CARROTS.get(), basicItem()));
	public static final Supplier<Item> WILD_POTATOES = registerItem("wild_potatoes",
		() -> new BlockItem(ModBlocks.WILD_POTATOES.get(), basicItem()));
	public static final Supplier<Item> WILD_BEETROOTS = registerItem("wild_beetroots",
		() -> new BlockItem(ModBlocks.WILD_BEETROOTS.get(), basicItem()));
	public static final Supplier<Item> WILD_RICE = registerItem("wild_rice",
		() -> new DoubleHighBlockItem(ModBlocks.WILD_RICE.get(), basicItem()));

	public static final Supplier<Item> BROWN_MUSHROOM_COLONY = registerItem("brown_mushroom_colony",
		() -> new MushroomColonyItem(ModBlocks.BROWN_MUSHROOM_COLONY.get(), basicItem()));
	public static final Supplier<Item> RED_MUSHROOM_COLONY = registerItem("red_mushroom_colony",
		() -> new MushroomColonyItem(ModBlocks.RED_MUSHROOM_COLONY.get(), basicItem()));

	// Basic Crops
	public static final Supplier<Item> CABBAGE = registerItem("cabbage",
		() -> new Item(foodItem(FoodValues.CABBAGE)));
	public static final Supplier<Item> TOMATO = registerItem("tomato",
		() -> new Item(foodItem(FoodValues.TOMATO)));
	public static final Supplier<Item> ONION = registerItem("onion",
		() -> new ItemNameBlockItem(ModBlocks.ONION_CROP.get(), foodItem(FoodValues.ONION)));
	public static final Supplier<Item> RICE_PANICLE = registerItem("rice_panicle",
		() -> new Item(basicItem()));
	public static final Supplier<Item> RICE = registerItem("rice",
		() -> new RiceItem(ModBlocks.RICE_CROP.get(), basicItem()));
	public static final Supplier<Item> CABBAGE_SEEDS = registerItem("cabbage_seeds", () -> new ItemNameBlockItem(ModBlocks.CABBAGE_CROP.get(), basicItem()));
	public static final Supplier<Item> TOMATO_SEEDS = registerItem("tomato_seeds", () -> new ItemNameBlockItem(
            ModBlocks.BUDDING_TOMATO_CROP.get(), basicItem())
	{
		@Override
		public void registerBlocks(Map<Block, Item> blockToItemMap, Item item) {
			super.registerBlocks(blockToItemMap, item);
			blockToItemMap.put(ModBlocks.TOMATO_CROP.get(), item);
			blockToItemMap.put(ModBlocks.TOMATO_CROP_ON_ROPE.get(), item);
		}
	});
	public static final Supplier<Item> ROTTEN_TOMATO = registerItem("rotten_tomato",
		() -> new RottenTomatoItem(new Item.Properties().stacksTo(16).tab(FarmersDelight.CREATIVE_TAB)));

	// Foodstuffs
	public static final Supplier<Item> FRIED_EGG = registerItem("fried_egg",
		() -> new Item(foodItem(FoodValues.FRIED_EGG)));
	public static final Supplier<Item> MILK_BOTTLE = registerItem("milk_bottle",
		() -> new MilkBottleItem(drinkItem()));
	public static final Supplier<Item> HOT_COCOA = registerItem("hot_cocoa",
		() -> new HotCocoaItem(drinkItem().food(FoodValues.HOT_COCOA)));
	public static final Supplier<Item> APPLE_CIDER = registerItem("apple_cider",
		() -> new DrinkItem(drinkItem().food(FoodValues.APPLE_CIDER)));
	public static final Supplier<Item> MELON_JUICE = registerItem("melon_juice",
		() -> new MelonJuiceItem(drinkItem().food(FoodValues.MELON_JUICE)));
	public static final Supplier<Item> TOMATO_SAUCE = registerItem("tomato_sauce",
		() -> new Item(foodItem(FoodValues.TOMATO_SAUCE).craftRemainder(Items.BOWL)));
	public static final Supplier<Item> WHEAT_DOUGH = registerItem("wheat_dough",
		() -> new Item(foodItem(FoodValues.WHEAT_DOUGH)));
	public static final Supplier<Item> RAW_PASTA = registerItem("raw_pasta",
		() -> new Item(foodItem(FoodValues.RAW_PASTA)));
	public static final Supplier<Item> PUMPKIN_SLICE = registerItem("pumpkin_slice",
		() -> new Item(foodItem(FoodValues.PUMPKIN_SLICE)));
	public static final Supplier<Item> CABBAGE_LEAF = registerItem("cabbage_leaf",
		() -> new Item(foodItem(FoodValues.CABBAGE_LEAF)));
	public static final Supplier<Item> MINCED_BEEF = registerItem("minced_beef",
		() -> new Item(foodItem(FoodValues.MINCED_BEEF)));
	public static final Supplier<Item> BEEF_PATTY = registerItem("beef_patty",
		() -> new Item(foodItem(FoodValues.BEEF_PATTY)));
	public static final Supplier<Item> CHICKEN_CUTS = registerItem("chicken_cuts",
		() -> new Item(foodItem(FoodValues.CHICKEN_CUTS)));
	public static final Supplier<Item> COOKED_CHICKEN_CUTS = registerItem("cooked_chicken_cuts",
		() -> new Item(foodItem(FoodValues.COOKED_CHICKEN_CUTS)));
	public static final Supplier<Item> BACON = registerItem("bacon",
		() -> new Item(foodItem(FoodValues.BACON)));
	public static final Supplier<Item> COOKED_BACON = registerItem("cooked_bacon",
		() -> new Item(foodItem(FoodValues.COOKED_BACON)));
	public static final Supplier<Item> COD_SLICE = registerItem("cod_slice",
		() -> new Item(foodItem(FoodValues.COD_SLICE)));
	public static final Supplier<Item> COOKED_COD_SLICE = registerItem("cooked_cod_slice",
		() -> new Item(foodItem(FoodValues.COOKED_COD_SLICE)));
	public static final Supplier<Item> SALMON_SLICE = registerItem("salmon_slice",
		() -> new Item(foodItem(FoodValues.SALMON_SLICE)));
	public static final Supplier<Item> COOKED_SALMON_SLICE = registerItem("cooked_salmon_slice",
		() -> new Item(foodItem(FoodValues.COOKED_SALMON_SLICE)));
	public static final Supplier<Item> MUTTON_CHOPS = registerItem("mutton_chops",
		() -> new Item(foodItem(FoodValues.MUTTON_CHOPS)));
	public static final Supplier<Item> COOKED_MUTTON_CHOPS = registerItem("cooked_mutton_chops",
		() -> new Item(foodItem(FoodValues.COOKED_MUTTON_CHOPS)));
	public static final Supplier<Item> HAM = registerItem("ham",
		() -> new Item(foodItem(FoodValues.HAM)));
	public static final Supplier<Item> SMOKED_HAM = registerItem("smoked_ham",
		() -> new Item(foodItem(FoodValues.SMOKED_HAM)));
	public static final Supplier<Item> PIE_CRUST = registerItem("pie_crust",
		() -> new Item(foodItem(FoodValues.PIE_CRUST)));

	// Sweets
	public static final Supplier<Item> APPLE_PIE = registerItem("apple_pie",
		() -> new PlaceableItem(ModBlocks.APPLE_PIE.get(), basicItem()));
	public static final Supplier<Item> SWEET_BERRY_CHEESECAKE = registerItem("sweet_berry_cheesecake",
		() -> new PlaceableItem(ModBlocks.SWEET_BERRY_CHEESECAKE.get(), basicItem()));
	public static final Supplier<Item> CHOCOLATE_PIE = registerItem("chocolate_pie",
		() -> new PlaceableItem(ModBlocks.CHOCOLATE_PIE.get(), basicItem()));
	public static final Supplier<Item> CAKE_SLICE = registerItem("cake_slice",
		() -> new FoodItem(foodItem(FoodValues.CAKE_SLICE)));
	public static final Supplier<Item> APPLE_PIE_SLICE = registerItem("apple_pie_slice",
		() -> new FoodItem(foodItem(FoodValues.PIE_SLICE)));
	public static final Supplier<Item> SWEET_BERRY_CHEESECAKE_SLICE = registerItem("sweet_berry_cheesecake_slice",
		() -> new FoodItem(foodItem(FoodValues.PIE_SLICE)));
	public static final Supplier<Item> CHOCOLATE_PIE_SLICE = registerItem("chocolate_pie_slice",
		() -> new FoodItem(foodItem(FoodValues.PIE_SLICE)));
	public static final Supplier<Item> PUMPKIN_PIE_SLICE = registerItem("pumpkin_pie_slice",
		() -> new FoodItem(foodItem(FoodValues.PUMPKIN_PIE_SLICE)));
	public static final Supplier<Item> SWEET_BERRY_COOKIE = registerItem("sweet_berry_cookie",
		() -> new Item(foodItem(FoodValues.COOKIES)));
	public static final Supplier<Item> HONEY_COOKIE = registerItem("honey_cookie",
		() -> new Item(foodItem(FoodValues.COOKIES)));
	public static final Supplier<Item> MELON_POPSICLE = registerItem("melon_popsicle",
		() -> new PopsicleItem(foodItem(FoodValues.POPSICLE)));
	public static final Supplier<Item> GLOW_BERRY_CUSTARD = registerItem("glow_berry_custard",
		() -> new FoodItem(foodItem(FoodValues.GLOW_BERRY_CUSTARD).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));
	public static final Supplier<Item> FRUIT_SALAD = registerItem("fruit_salad",
		() -> new FoodItem(bowlFoodItem(FoodValues.FRUIT_SALAD)));

	// Basic Meals
	public static final Supplier<Item> MIXED_SALAD = registerItem("mixed_salad",
		() -> new FoodItem(bowlFoodItem(FoodValues.MIXED_SALAD)));
	public static final Supplier<Item> NETHER_SALAD = registerItem("nether_salad",
		() -> new FoodItem(bowlFoodItem(FoodValues.NETHER_SALAD), false));

	public static final Supplier<Item> MEAT_SKEWER = registerItem("meat_skewer",
		() -> new HandCookedItem(foodItem(FoodValues.RAW_SKEWER)));
	public static final Supplier<Item> COOKED_MEAT_SKEWER = registerItem("cooked_meat_skewer",
		() -> new Item(foodItem(FoodValues.COOKED_SKEWER)));
	public static final Supplier<Item> VEGETABLE_SKEWER = registerItem("vegetable_skewer",
		() -> new HandCookedItem(foodItem(FoodValues.RAW_SKEWER)));
	public static final Supplier<Item> COOKED_VEGETABLE_SKEWER = registerItem("cooked_vegetable_skewer",
		() -> new Item(foodItem(FoodValues.COOKED_SKEWER)));

	public static final Supplier<Item> EGG_SANDWICH = registerItem("egg_sandwich",
		() -> new Item(foodItem(FoodValues.EGG_SANDWICH)));
	public static final Supplier<Item> CHICKEN_SANDWICH = registerItem("chicken_sandwich",
		() -> new Item(foodItem(FoodValues.CHICKEN_SANDWICH)));
	public static final Supplier<Item> HAMBURGER = registerItem("hamburger",
		() -> new Item(foodItem(FoodValues.HAMBURGER)));
	public static final Supplier<Item> BACON_SANDWICH = registerItem("bacon_sandwich",
		() -> new Item(foodItem(FoodValues.BACON_SANDWICH)));
	public static final Supplier<Item> MUTTON_WRAP = registerItem("mutton_wrap",
		() -> new Item(foodItem(FoodValues.MUTTON_WRAP)));
	public static final Supplier<Item> DUMPLINGS = registerItem("dumplings",
		() -> new Item(foodItem(FoodValues.DUMPLINGS)));
	public static final Supplier<Item> STUFFED_POTATO = registerItem("stuffed_potato",
		() -> new Item(foodItem(FoodValues.STUFFED_POTATO)));
	public static final Supplier<Item> CABBAGE_ROLLS = registerItem("cabbage_rolls",
		() -> new Item(foodItem(FoodValues.CABBAGE_ROLLS)));
	public static final Supplier<Item> SALMON_ROLL = registerItem("salmon_roll",
		() -> new Item(foodItem(FoodValues.SALMON_ROLL)));
	public static final Supplier<Item> COD_ROLL = registerItem("cod_roll",
		() -> new Item(foodItem(FoodValues.COD_ROLL)));
	public static final Supplier<Item> KELP_ROLL = registerItem("kelp_roll",
		() -> new Item(foodItem(FoodValues.KELP_ROLL)));
	public static final Supplier<Item> KELP_ROLL_SLICE = registerItem("kelp_roll_slice",
		() -> new Item(foodItem(FoodValues.KELP_ROLL_SLICE)));

	// Soups and Stews
	public static final Supplier<Item> COOKED_RICE = registerItem("cooked_rice",
		() -> new FoodItem(bowlFoodItem(FoodValues.COOKED_RICE)));
	public static final Supplier<Item> BONE_BROTH = registerItem("bone_broth",
		() -> new FoodItem(bowlFoodItem(FoodValues.BONE_BROTH)));
	public static final Supplier<Item> BEEF_STEW = registerItem("beef_stew",
		() -> new FoodItem(bowlFoodItem(FoodValues.BEEF_STEW)));
	public static final Supplier<Item> CHICKEN_SOUP = registerItem("chicken_soup",
		() -> new FoodItem(bowlFoodItem(FoodValues.CHICKEN_SOUP)));
	public static final Supplier<Item> VEGETABLE_SOUP = registerItem("vegetable_soup",
		() -> new FoodItem(bowlFoodItem(FoodValues.VEGETABLE_SOUP)));
	public static final Supplier<Item> FISH_STEW = registerItem("fish_stew",
		() -> new FoodItem(bowlFoodItem(FoodValues.FISH_STEW)));
	public static final Supplier<Item> FRIED_RICE = registerItem("fried_rice",
		() -> new FoodItem(bowlFoodItem(FoodValues.FRIED_RICE)));
	public static final Supplier<Item> PUMPKIN_SOUP = registerItem("pumpkin_soup",
		() -> new FoodItem(bowlFoodItem(FoodValues.PUMPKIN_SOUP)));
	public static final Supplier<Item> BAKED_COD_STEW = registerItem("baked_cod_stew",
		() -> new FoodItem(bowlFoodItem(FoodValues.BAKED_COD_STEW)));
	public static final Supplier<Item> NOODLE_SOUP = registerItem("noodle_soup",
		() -> new FoodItem(bowlFoodItem(FoodValues.NOODLE_SOUP)));
	public static final Supplier<Item> ONION_SOUP = registerItem("onion_soup",
		() -> new FoodItem(bowlFoodItem(FoodValues.ONION_SOUP)));

	// Plated Meals
	public static final Supplier<Item> BACON_AND_EGGS = registerItem("bacon_and_eggs",
		() -> new FoodItem(bowlFoodItem(FoodValues.BACON_AND_EGGS)));
	public static final Supplier<Item> PASTA_WITH_MEATBALLS = registerItem("pasta_with_meatballs",
		() -> new FoodItem(bowlFoodItem(FoodValues.PASTA_WITH_MEATBALLS)));
	public static final Supplier<Item> PASTA_WITH_MUTTON_CHOP = registerItem("pasta_with_mutton_chop",
		() -> new FoodItem(bowlFoodItem(FoodValues.PASTA_WITH_MUTTON_CHOP)));
	public static final Supplier<Item> MUSHROOM_RICE = registerItem("mushroom_rice",
		() -> new FoodItem(bowlFoodItem(FoodValues.MUSHROOM_RICE)));
	public static final Supplier<Item> ROASTED_MUTTON_CHOPS = registerItem("roasted_mutton_chops",
		() -> new FoodItem(bowlFoodItem(FoodValues.ROASTED_MUTTON_CHOPS)));
	public static final Supplier<Item> VEGETABLE_NOODLES = registerItem("vegetable_noodles",
		() -> new FoodItem(bowlFoodItem(FoodValues.VEGETABLE_NOODLES)));
	public static final Supplier<Item> STEAK_AND_POTATOES = registerItem("steak_and_potatoes",
		() -> new FoodItem(bowlFoodItem(FoodValues.STEAK_AND_POTATOES)));
	public static final Supplier<Item> RATATOUILLE = registerItem("ratatouille",
		() -> new FoodItem(bowlFoodItem(FoodValues.RATATOUILLE)));
	public static final Supplier<Item> SQUID_INK_PASTA = registerItem("squid_ink_pasta",
		() -> new FoodItem(bowlFoodItem(FoodValues.SQUID_INK_PASTA)));
	public static final Supplier<Item> GRILLED_SALMON = registerItem("grilled_salmon",
		() -> new FoodItem(bowlFoodItem(FoodValues.GRILLED_SALMON)));

	// Feasts
	public static final Supplier<Item> ROAST_CHICKEN_BLOCK = registerItem("roast_chicken_block",
		() -> new PlaceableItem(ModBlocks.ROAST_CHICKEN_BLOCK.get(), basicItem().stacksTo(1)));
	public static final Supplier<Item> ROAST_CHICKEN = registerItem("roast_chicken",
		() -> new FoodItem(bowlFoodItem(FoodValues.ROAST_CHICKEN)));

	public static final Supplier<Item> STUFFED_PUMPKIN_BLOCK = registerItem("stuffed_pumpkin_block",
		() -> new PlaceableItem(ModBlocks.STUFFED_PUMPKIN_BLOCK.get(), basicItem().stacksTo(1)));
	public static final Supplier<Item> STUFFED_PUMPKIN = registerItem("stuffed_pumpkin",
		() -> new FoodItem(bowlFoodItem(FoodValues.STUFFED_PUMPKIN)));

	public static final Supplier<Item> HONEY_GLAZED_HAM_BLOCK = registerItem("honey_glazed_ham_block",
		() -> new PlaceableItem(ModBlocks.HONEY_GLAZED_HAM_BLOCK.get(), basicItem().stacksTo(1)));
	public static final Supplier<Item> HONEY_GLAZED_HAM = registerItem("honey_glazed_ham",
		() -> new FoodItem(bowlFoodItem(FoodValues.HONEY_GLAZED_HAM)));

	public static final Supplier<Item> SHEPHERDS_PIE_BLOCK = registerItem("shepherds_pie_block",
		() -> new PlaceableItem(ModBlocks.SHEPHERDS_PIE_BLOCK.get(), basicItem().stacksTo(1)));
	public static final Supplier<Item> SHEPHERDS_PIE = registerItem("shepherds_pie",
		() -> new FoodItem(bowlFoodItem(FoodValues.SHEPHERDS_PIE)));

	public static final Supplier<Item> GLEAMING_SALAD_BLOCK = registerItem("gleaming_salad_block",
		() -> new PlaceableItem(ModBlocks.GLEAMING_SALAD_BLOCK.get(), basicItem().stacksTo(1)));
	public static final Supplier<Item> GLEAMING_SALAD = registerItem("gleaming_salad",
		() -> new FoodItem(bowlFoodItem(FoodValues.GLEAMING_SALAD)));

	public static final Supplier<Item> RICE_ROLL_MEDLEY_BLOCK = registerItem("rice_roll_medley_block",
		() -> new PlaceableItem(ModBlocks.RICE_ROLL_MEDLEY_BLOCK.get(), basicItem().stacksTo(1)));

	// Pet Foods
	public static final Supplier<Item> DOG_FOOD = registerItem("dog_food",
		() -> new DogFoodItem(bowlFoodItem(FoodValues.DOG_FOOD)));
	public static final Supplier<Item> HORSE_FEED = registerItem("horse_feed",
		() -> new HorseFeedItem(basicItem().stacksTo(16)));

	// Hidden (Debug) Items
	public static final Supplier<Item> DEBUG_PUMPKIN_PIE = registerItem("debug_pumpkin_pie",
		() -> new BlockItem(ModBlocks.PUMPKIN_PIE.get(), new Item.Properties()) {
			@Override
			public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
				super.appendHoverText(stack, level, tooltipComponents, tooltipFlag);
				tooltipComponents.add(TextUtils.DEBUG_ITEM);
			}
		});

	public static void touch() {

	}
}
