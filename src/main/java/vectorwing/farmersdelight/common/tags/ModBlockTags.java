package vectorwing.farmersdelight.common.tags;

import net.minecraft.core.Registry;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.lib.Mods;

import static vectorwing.farmersdelight.lib.Mods.*;

public class ModBlockTags {

	// Blocks which cause Campfires to emit signal smoke when placed underneath them.
	public static final TagKey<Block> CAMPFIRE_SIGNAL_SMOKE = create("campfire_signal_smoke");

	// Blocks which accelerate decomposition of Organic Compost if placed adjacent to it.
	public static final TagKey<Block> COMPOST_ACTIVATORS = create("compost_activators");

	// Blocks which should drop a Cake Slice when sliced by a knife. Populated by all candle cakes by default.
	public static final TagKey<Block> DROPS_CAKE_SLICE = create("drops_cake_slice");

	// Blocks which can transfer heat to cooking workstations, if directly above a heat source.
	public static final TagKey<Block> HEAT_CONDUCTORS = create("heat_conductors");

	// Blocks which can heat up cooking workstations.
	public static final TagKey<Block> HEAT_SOURCES = create("heat_sources");

	// Blocks which can heat up cooking workstations, while also rendering a tray to support such blocks. Included in HEAT_SOURCES.
	public static final TagKey<Block> TRAY_HEAT_SOURCES = create("tray_heat_sources");

	// Blocks in which Mushroom Colonies can keep growing on. These blocks cannot form new colonies.
	public static final TagKey<Block> MUSHROOM_COLONY_GROWABLE_ON = create("mushroom_colony_growable_on");

	// Blocks which are planted beneath a soil block. Used by Rich Soil to ensure such blocks can only be bonemealed if planted below it.
	public static final TagKey<Block> PLANTED_FROM_BELOW = create("planted_from_below");

	// Blocks which represent a feast: a larger, placeable meal which can serve many portions.
	public static final TagKey<Block> FEASTS = create("feasts");

	// Blocks which represent a pie: a placeable dessert which uses a Pie Crust, and usually provides 4 slices.
	public static final TagKey<Block> PIES = create("pies");

	// Blocks made mostly of straw. Populates MINEABLE_WITH_KNIFE.
	public static final TagKey<Block> STRAW_BLOCKS = create("straw_blocks");

	// Blocks commonly present in biome surfaces. Populated by "minecraft:dirt" and "minecraft:sand" by default.
	public static final TagKey<Block> TERRAIN = create("terrain");

	// Blocks which should not have their growth boosted by Rich Soil, if planted on it.
	public static final TagKey<Block> UNAFFECTED_BY_RICH_SOIL = create("unaffected_by_rich_soil");

	// Blocks that are considered as stoves that is mostly used for checking isLitStove, much similar to "minecraft:campfires".
	public static final TagKey<Block> STOVES = create("stoves");

	public static final TagKey<Block> CABINETS = create("cabinets");
	public static final TagKey<Block> CABINETS_WOODEN = create("cabinets/wooden");
	public static final TagKey<Block> MUSHROOM_COLONIES = create("mushroom_colonies");
	public static final TagKey<Block> MINEABLE_WITH_KNIFE = create("mineable/knife");
	public static final TagKey<Block> ROPES = create("ropes");
	public static final TagKey<Block> WILD_CROPS = create("wild_crops");

	// Create
	public static final TagKey<Block> BRITTLE = create(CREATE, "brittle");
	public static final TagKey<Block> FAN_TRANSPARENT = create(CREATE, "fan_transparent");
	public static final TagKey<Block> PASSIVE_BOILER_HEATERS = create(CREATE, "passive_boiler_heaters");

	public static TagKey<Block> create(String path) {
		return TagKey.create(Registry.BLOCK_REGISTRY, FARMERS_DELIGHT.path(path));
	}

	public static TagKey<Block> create(Mods namespace, String path) {
		return TagKey.create(Registry.BLOCK_REGISTRY, namespace.path(path));
	}
}
