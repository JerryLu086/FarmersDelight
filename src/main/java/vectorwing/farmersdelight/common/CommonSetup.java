package vectorwing.farmersdelight.common;

import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.Item;
import vectorwing.farmersdelight.common.registry.ModItems;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.Set;

public class CommonSetup {

	public static void init() {
        registerItemSetAdditions();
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
