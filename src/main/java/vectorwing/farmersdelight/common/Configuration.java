package vectorwing.farmersdelight.common;

import java.util.List;
import java.util.function.Supplier;

public class Configuration {

	// COMMON

	// Settings
	public static Supplier<Boolean> ENABLE_FARMERS_BUY_FD_CROPS = () -> ConfigObject.INSTANCE.common.settings.enableFarmerFDTrades;
	public static Supplier<Boolean> ENABLE_WANDERING_TRADER_SELLS_FD_ITEMS = () -> ConfigObject.INSTANCE.common.settings.enableWanderingTraderFDTrades;
	public static Supplier<Boolean> ENABLE_ROPE_REELING = () -> ConfigObject.INSTANCE.common.settings.enableRopeReeling;
	public static Supplier<List<String>> CANVAS_SIGN_DARK_BACKGROUND_LIST = () -> ConfigObject.INSTANCE.common.settings.canvasSignDarkBackgroundList;

	// Farming
	public static Supplier<Double> RICH_SOIL_BOOST_CHANCE = () -> ConfigObject.INSTANCE.common.farming.richSoilBoostChance;
	public static Supplier<Boolean> ENABLE_TOMATO_VINE_CLIMBING_TAGGED_ROPES = () -> ConfigObject.INSTANCE.common.farming.enableTomatoVineClimbingTaggedRopes;
	public static Supplier<String> DEFAULT_TOMATO_VINE_ROPE = () -> ConfigObject.INSTANCE.common.farming.defaultTomatoVineRope;

	// Crafting
	public static Supplier<Boolean> ENABLE_COOKING_POT_RECIPE_BOOK = () -> ConfigObject.INSTANCE.common.crafting.enableCookingPotRecipeBook;
	public static Supplier<Boolean> ENABLE_VANILLA_CROP_CRATES = () -> ConfigObject.INSTANCE.common.crafting.enableVanillaCropCrates;
	public static Supplier<Double> CUTTING_BOARD_FORTUNE_BONUS = () -> ConfigObject.INSTANCE.common.crafting.cuttingBoardFortuneBonus;

	// Overrides
	public static Supplier<Boolean> ENABLE_VANILLA_SOUP_EXTRA_EFFECTS = () -> ConfigObject.INSTANCE.common.overrides.enableVanillaSoupExtraEffects;
	public static Supplier<Boolean> ENABLE_RABBIT_STEW_BUFF = () -> ConfigObject.INSTANCE.common.overrides.enableRabbitStewBuff;
	public static Supplier<Boolean> ENABLE_PUMPKIN_PIE_SNEAK_TO_PLACE = () -> ConfigObject.INSTANCE.common.overrides.enablePumpkinPieSneakToPlace;
	public static Supplier<Boolean> ENABLE_DISPENSER_TOOLS_CUTTING_BOARD = () -> ConfigObject.INSTANCE.common.overrides.enableCuttingBoardDispenserBehavior;

	// Stack size
	public static Supplier<Boolean> ENABLE_STACKABLE_SOUP_ITEMS = () -> ConfigObject.INSTANCE.common.overrides.stackSize.enableStackableSoupItems;
	public static Supplier<List<String>> SOUP_ITEM_LIST = () -> ConfigObject.INSTANCE.common.overrides.stackSize.soupItemList;

	// World
	public static Supplier<Boolean> GENERATE_FD_CHEST_LOOT = () -> ConfigObject.INSTANCE.common.world.generateFDChestLoot;
	public static Supplier<Boolean> GENERATE_VILLAGE_COMPOST_HEAPS = () -> ConfigObject.INSTANCE.common.world.generateVillageCompostHeaps;
	public static Supplier<Boolean> GENERATE_VILLAGE_FARM_FD_CROPS = () -> ConfigObject.INSTANCE.common.world.generateFDCropsOnVillageFarms;

	// Debug
	public static Supplier<Boolean> ENABLE_TOMATO_ROPE_PERMANENCE = () -> ConfigObject.INSTANCE.common.debug.enableTomatoRopePermanence;

	// CLIENT

	public static Supplier<Boolean> ENABLE_NOURISHMENT_HUNGER_OVERLAY = () -> ConfigObject.INSTANCE.client.enableNourishmentHungerOverlay;
	public static Supplier<Boolean> ENABLE_FOOD_EFFECT_TOOLTIP = () -> ConfigObject.INSTANCE.client.enableFoodEffectTooltip;
}
