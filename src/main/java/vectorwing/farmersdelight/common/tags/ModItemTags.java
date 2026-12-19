package vectorwing.farmersdelight.common.tags;

import net.minecraft.core.Registry;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import vectorwing.farmersdelight.lib.Mods;

import static vectorwing.farmersdelight.lib.Mods.*;

public class ModItemTags {

	// Items which are compatible with the Backstabbing enchantment. Populated by #tools/knives.
	public static final TagKey<Item> KNIFE_ENCHANTABLE = create("enchantable/knife");

	// Items that represent a multi-ingredient food which isn't contained in a bowl or plate.
	public static final TagKey<Item> SNACKS = create("snacks");

	// Items which represent a meal: prepared food contained in a bowl or plate.
	public static final TagKey<Item> MEALS = create("meals");

	// Items which represent a drink: a bottled consumable that isn't a potion.
	public static final TagKey<Item> DRINKS = create("drinks");

	// Items which represent sweets: prepared foods made with sugar and/or sweet ingredients. Usually classified as desserts.
	public static final TagKey<Item> SWEETS = create("sweets");

	// Items which represent a feast: a larger, placeable meal which can serve many portions.
	// The feast servings exist in the MEALS tag.
	public static final TagKey<Item> FEASTS = create("feasts");

	// Items which represent a pie: a placeable dessert which uses a Pie Crust, and usually provides 4 slices.
	public static final TagKey<Item> PIES = create("pies");

	// Items which should render in 2D, laying down flat, when placed on the Cutting Board.
	public static final TagKey<Item> FLAT_ON_CUTTING_BOARD = create("flat_on_cutting_board");

	// Whitelist and blacklist for items to be carved onto a Cutting Board, defaults to the fallback check if none are tagged to an item.
	public static final TagKey<Item> CUTTING_BOARD_CARVABLE = create("cutting_board_carvable");
	public static final TagKey<Item> CUTTING_BOARD_NON_CARVABLE = create("cutting_board_non_carvable");

	// Items commonly used to contain products. Used by the Cooking Pot for sneak-clicking actions.
	public static final TagKey<Item> SERVING_CONTAINERS = create("serving_containers");

	// Items (ideally tools) which can obtain straw when harvesting grassy plants. Populated by all knives by default.
	public static final TagKey<Item> STRAW_HARVESTERS = create("straw_harvesters");

	public static final TagKey<Item> CABINETS = create("cabinets");
	public static final TagKey<Item> CABINETS_WOODEN = create("cabinets/wooden");
	public static final TagKey<Item> CANVAS_SIGNS = create("canvas_signs");
	public static final TagKey<Item> KNIVES = create("tools/knives");
	public static final TagKey<Item> MUSHROOM_COLONIES = create("mushroom_colonies");
	public static final TagKey<Item> WILD_CROPS = create("wild_crops");

	// Create
	public static final TagKey<Item> UPRIGHT_ON_BELT = create(CREATE, "upright_on_belt");

	// CCAA
	public static final TagKey<Item> CCAA_PLANT_FOODS = create(CCAA, "plant_foods");
	public static final TagKey<Item> CCAA_PLANTS = create(CCAA, "plants");

	// Hephaestus
	public static final TagKey<Item> HEPHAESTUS_SEEDS = create(HEPHAESTUS, "seeds");

	public static TagKey<Item> create(String path) {
		return TagKey.create(Registry.ITEM_REGISTRY, FARMERS_DELIGHT.path(path));
	}

	public static TagKey<Item> create(Mods namespace, String path) {
		return TagKey.create(Registry.ITEM_REGISTRY, namespace.path(path));
	}
}
