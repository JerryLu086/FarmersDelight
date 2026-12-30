package vectorwing.farmersdelight.common.registry;

import net.minecraft.core.Registry;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.common.datamap.CraftRemainderOverride;
import vectorwing.farmersdelight.common.datamap.MushroomColony;
import vectorwing.farmersdelight.lib.datamap.RefabricatedDataMapType;

import static vectorwing.farmersdelight.lib.Mods.*;

@Deprecated
public class LegacyModDataMaps {
	public static final RefabricatedDataMapType<Block, MushroomColony> MUSHROOM_COLONIES = new RefabricatedDataMapType<>(
		FARMERS_DELIGHT.path("mushroom_colonies"), Registry.BLOCK_REGISTRY, MushroomColony.CODEC, MushroomColony.MUSHROOM_COLONY_CODEC, false);
	public static final RefabricatedDataMapType<Item, CraftRemainderOverride> CRAFT_REMAINDER_OVERRIDES = new RefabricatedDataMapType<>(
		FARMERS_DELIGHT.path("craft_remainder_overrides"), Registry.ITEM_REGISTRY, CraftRemainderOverride.CODEC, CraftRemainderOverride.CRAFT_REMAINDER_CODEC, false);
}
