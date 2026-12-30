package vectorwing.farmersdelight.common.registry;

import net.minecraft.core.Registry;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.common.datamap.CraftRemainderOverride;
import vectorwing.farmersdelight.common.datamap.MushroomColony;
import jerrylu086.backporting_lib.data.map.DataMapType;

import static vectorwing.farmersdelight.lib.Mods.*;

public class ModDataMaps {
	public static final DataMapType<Block, MushroomColony> MUSHROOM_COLONIES = DataMapType.builder(
		FARMERS_DELIGHT.path("mushroom_colonies"), Registry.BLOCK_REGISTRY, MushroomColony.CODEC).synced(MushroomColony.MUSHROOM_COLONY_CODEC, true).build();
	public static final DataMapType<Item, CraftRemainderOverride> CRAFT_REMAINDER_OVERRIDES = DataMapType.builder(
		FARMERS_DELIGHT.path("craft_remainder_overrides"), Registry.ITEM_REGISTRY, CraftRemainderOverride.CODEC).synced(CraftRemainderOverride.CRAFT_REMAINDER_CODEC, true).build();
}