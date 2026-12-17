package vectorwing.farmersdelight.common;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import vectorwing.farmersdelight.common.registry.ModItems;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.Set;

import static vectorwing.farmersdelight.lib.Mods.*;

public class CommonSetup {

	public static void init() {
		registerResourceConditions();
		registerOverrides();
        registerItemSetAdditions();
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
}
