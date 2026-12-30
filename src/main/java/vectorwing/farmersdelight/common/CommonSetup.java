package vectorwing.farmersdelight.common;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import vectorwing.farmersdelight.common.registry.ModDataMaps;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.lib.ItemAbilityIngredient;
import jerrylu086.backporting_lib.data.map.DataMapManager;
import io.github.tropheusj.serialization_hooks.ingredient.IngredientDeserializer;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.Set;

import static vectorwing.farmersdelight.lib.Mods.*;

public class CommonSetup {

	public static void init() {
		registerDataMapTypes();
		registerResourceConditions();
		registerOverrides();
        registerItemSetAdditions();
		registerFuels();
		registerCompostables();
		// *cries*
		Registry.register(IngredientDeserializer.REGISTRY, ItemAbilityIngredient.Deserializer.ID, ItemAbilityIngredient.Deserializer.INSTANCE);
	}

	public static void registerDataMapTypes() {
		DataMapManager.registerDataMap(ModDataMaps.MUSHROOM_COLONIES);
		DataMapManager.registerDataMap(ModDataMaps.CRAFT_REMAINDER_OVERRIDES);
	}

	public static void registerResourceConditions() {
		ResourceConditions.register(FARMERS_DELIGHT.path("vanilla_crates_enabled"), o -> Configuration.ENABLE_VANILLA_CROP_CRATES.get());
	}

	public static void registerOverrides() {
		if (Configuration.ENABLE_STACKABLE_SOUP_ITEMS.get()) {
			Configuration.SOUP_ITEM_LIST.get().forEach((key) -> {
				Item item = Registry.ITEM.get(new ResourceLocation(key));
				if (item != Items.AIR) item.maxStackSize = 16;
			});
		}
		if (Configuration.ENABLE_RABBIT_STEW_BUFF.get()) {
			Items.RABBIT_STEW.foodProperties = FoodValues.RABBIT_STEW_BUFF;
		}
	}

	public static void registerItemSetAdditions() {
		Set<Item> newWantedItems = Sets.newHashSet(
				ModItems.CABBAGE.get(),
				ModItems.TOMATO.get(),
				ModItems.ONION.get(),
				ModItems.RICE.get(),
				ModItems.CABBAGE_SEEDS.get(),
				ModItems.TOMATO_SEEDS.get(),
				ModItems.RICE_PANICLE.get());
		newWantedItems.addAll(Villager.WANTED_ITEMS);
		Villager.WANTED_ITEMS = ImmutableSet.copyOf(newWantedItems);

		HashMap<Item, Integer> foodPoints = new HashMap<>(Villager.FOOD_POINTS);
		foodPoints.put(ModItems.CABBAGE.get(), 1);
		foodPoints.put(ModItems.TOMATO.get(), 1);
		foodPoints.put(ModItems.ONION.get(), 1);
		foodPoints.put(ModItems.RICE.get(), 2);
		Villager.FOOD_POINTS = foodPoints;
	}

	public static void registerFuels() {
		FuelRegistry.INSTANCE.add(ModItems.ACACIA_CABINET.get(), 300);
		FuelRegistry.INSTANCE.add(ModItems.BAMBOO_BASKET.get(), 300);
		FuelRegistry.INSTANCE.add(ModItems.BIRCH_CABINET.get(), 300);
		FuelRegistry.INSTANCE.add(ModItems.CANVAS.get(), 400);
		FuelRegistry.INSTANCE.add(ModItems.CANVAS_RUG.get(), 200);
		FuelRegistry.INSTANCE.add(ModItems.CUTTING_BOARD.get(), 100);
		FuelRegistry.INSTANCE.add(ModItems.DARK_OAK_CABINET.get(), 300);
		FuelRegistry.INSTANCE.add(ModItems.FULL_TATAMI_MAT.get(), 200);
		FuelRegistry.INSTANCE.add(ModItems.HALF_TATAMI_MAT.get(), 100);
		FuelRegistry.INSTANCE.add(ModItems.JUNGLE_CABINET.get(), 300);
		FuelRegistry.INSTANCE.add(ModItems.OAK_CABINET.get(), 300);
		FuelRegistry.INSTANCE.add(ModItems.ROPE.get(), 200);
		FuelRegistry.INSTANCE.add(ModItems.ROPE_FENCE.get(), 200);
		FuelRegistry.INSTANCE.add(ModItems.ROPE_FENCE_GATE.get(), 200);
		FuelRegistry.INSTANCE.add(ModItems.SAFETY_NET.get(), 200);
		FuelRegistry.INSTANCE.add(ModItems.SPRUCE_CABINET.get(), 300);
		FuelRegistry.INSTANCE.add(ModItems.STRAW.get(), 100);
		FuelRegistry.INSTANCE.add(ModItems.STRAW_BALE.get(), 1000);
		FuelRegistry.INSTANCE.add(ModItems.TATAMI.get(), 400);
		FuelRegistry.INSTANCE.add(ModItems.TREE_BARK.get(), 200);
		FuelRegistry.INSTANCE.add(ModItems.WOODEN_BASKET.get(), 300);
	}

	public static void registerCompostables() {
		CompostingChanceRegistry.INSTANCE.add(ModItems.APPLE_PIE.get(), 1.0f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.APPLE_PIE_SLICE.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.BROWN_MUSHROOM_COLONY.get(), 1.0f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.CABBAGE.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.CABBAGE_LEAF.get(), 0.5f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.CABBAGE_SEEDS.get(), 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.CAKE_SLICE.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.CHOCOLATE_PIE.get(), 1.0f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.CHOCOLATE_PIE_SLICE.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.DUMPLINGS.get(), 1.0f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.HONEY_COOKIE.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.KELP_ROLL.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.KELP_ROLL_SLICE.get(), 0.5f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.ONION.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.PIE_CRUST.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.PUMPKIN_SLICE.get(), 0.5f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.RAW_PASTA.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.RED_MUSHROOM_COLONY.get(), 1.0f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.RICE.get(), 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.RICE_BALE.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.RICE_PANICLE.get(), 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.ROTTEN_TOMATO.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.SANDY_SHRUB.get(), 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.STRAW.get(), 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.STUFFED_PUMPKIN_BLOCK.get(), 1.0f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.SWEET_BERRY_CHEESECAKE.get(), 1.0f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.SWEET_BERRY_COOKIE.get(), 0.85f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.TOMATO.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.TOMATO_SEEDS.get(), 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.TREE_BARK.get(), 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.WILD_BEETROOTS.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.WILD_CABBAGES.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.WILD_CARROTS.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.WILD_ONIONS.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.WILD_POTATOES.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.WILD_RICE.get(), 0.65f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.WILD_TOMATOES.get(), 0.65f);
	}
}
