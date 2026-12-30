package vectorwing.farmersdelight.data.map;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import vectorwing.farmersdelight.common.datamap.CraftRemainderOverride;
import vectorwing.farmersdelight.common.datamap.MushroomColony;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModDataMaps;
import jerrylu086.backporting_lib.data.map.gen.DataMapProvider;

public class DataMapGen extends DataMapProvider {

	public DataMapGen(FabricDataGenerator generator) {
		super(generator);
	}

	@Override
	protected void generateDataMaps() {
		builder(ModDataMaps.MUSHROOM_COLONIES)
			.add(block(Blocks.BROWN_MUSHROOM), new MushroomColony(ModBlocks.BROWN_MUSHROOM_COLONY.get()), false)
			.add(block(Blocks.RED_MUSHROOM), new MushroomColony(ModBlocks.RED_MUSHROOM_COLONY.get()), false);
		builder(ModDataMaps.CRAFT_REMAINDER_OVERRIDES)
			.add(item(Items.POWDER_SNOW_BUCKET), new CraftRemainderOverride(Items.BUCKET), false)
			.add(item(Items.AXOLOTL_BUCKET), new CraftRemainderOverride(Items.BUCKET), false)
			.add(item(Items.COD_BUCKET), new CraftRemainderOverride(Items.BUCKET), false)
			.add(item(Items.PUFFERFISH_BUCKET), new CraftRemainderOverride(Items.BUCKET), false)
			.add(item(Items.SALMON_BUCKET), new CraftRemainderOverride(Items.BUCKET), false)
			.add(item(Items.TROPICAL_FISH_BUCKET), new CraftRemainderOverride(Items.BUCKET), false)
			.add(item(Items.SUSPICIOUS_STEW), new CraftRemainderOverride(Items.BOWL), false)
			.add(item(Items.MUSHROOM_STEW), new CraftRemainderOverride(Items.BOWL), false)
			.add(item(Items.RABBIT_STEW), new CraftRemainderOverride(Items.BOWL), false)
			.add(item(Items.BEETROOT_SOUP), new CraftRemainderOverride(Items.BOWL), false)
			.add(item(Items.POTION), new CraftRemainderOverride(Items.GLASS_BOTTLE), false)
			.add(item(Items.SPLASH_POTION), new CraftRemainderOverride(Items.GLASS_BOTTLE), false)
			.add(item(Items.LINGERING_POTION), new CraftRemainderOverride(Items.GLASS_BOTTLE), false)
			.add(item(Items.EXPERIENCE_BOTTLE), new CraftRemainderOverride(Items.GLASS_BOTTLE), false);
	}

	private static ResourceKey<Item> item(Item item) {
		return Registry.ITEM.getResourceKey(item).orElseThrow();
	}

	private static ResourceKey<Block> block(Block block) {
		return Registry.BLOCK.getResourceKey(block).orElseThrow();
	}
}
