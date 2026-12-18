package vectorwing.farmersdelight.data.map;

import net.minecraft.core.Holder;
import net.minecraft.data.DataProvider;
import net.minecraft.data.HashCache;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import vectorwing.farmersdelight.common.datamap.CraftRemainderOverride;
import vectorwing.farmersdelight.common.datamap.MushroomColony;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModDataMaps;

import com.google.gson.JsonElement;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class DatamapGen implements DataProvider {
	private final FabricDataGenerator generator;

	public DatamapGen(FabricDataGenerator generator) {
		this.generator = generator;
	}

	private static final List<Consumer<BiConsumer<String, JsonElement>>> SUBMITTERS = List.of(
		DatamapGen::colonies,
		DatamapGen::craftRemainderOverrides
	);

	private static void colonies(BiConsumer<String, JsonElement> consumer) {
		var map = new HashMap<Holder<Block>, MushroomColony>();
		map.put(Blocks.BROWN_MUSHROOM.builtInRegistryHolder(), new MushroomColony(ModBlocks.BROWN_MUSHROOM_COLONY.get()));
		map.put(Blocks.RED_MUSHROOM.builtInRegistryHolder(), new MushroomColony(ModBlocks.RED_MUSHROOM_COLONY.get()));
		// consumer.accept("block/" + ModDataMaps.MUSHROOM_COLONIES.id().getPath(), ModDataMaps.MUSHROOM_COLONIES.blockCodec().encodeStart(JsonOps.INSTANCE, map).getOrThrow());
	}

	private static void craftRemainderOverrides(BiConsumer<String, JsonElement> consumer) {
		var map = new HashMap<Holder<Item>, CraftRemainderOverride>();
		map.put(item(Items.POWDER_SNOW_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.AXOLOTL_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.COD_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.PUFFERFISH_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.SALMON_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.TROPICAL_FISH_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.SUSPICIOUS_STEW), new CraftRemainderOverride(Items.BOWL));
		map.put(item(Items.MUSHROOM_STEW), new CraftRemainderOverride(Items.BOWL));
		map.put(item(Items.RABBIT_STEW), new CraftRemainderOverride(Items.BOWL));
		map.put(item(Items.BEETROOT_SOUP), new CraftRemainderOverride(Items.BOWL));
		map.put(item(Items.POTION), new CraftRemainderOverride(Items.GLASS_BOTTLE));
		map.put(item(Items.SPLASH_POTION), new CraftRemainderOverride(Items.GLASS_BOTTLE));
		map.put(item(Items.LINGERING_POTION), new CraftRemainderOverride(Items.GLASS_BOTTLE));
		map.put(item(Items.EXPERIENCE_BOTTLE), new CraftRemainderOverride(Items.GLASS_BOTTLE));
		// consumer.accept("item/" + ModDataMaps.CRAFT_REMAINDER_OVERRIDES.id().getPath(), ModDataMaps.CRAFT_REMAINDER_OVERRIDES.itemCodec().encodeStart(JsonOps.INSTANCE, map).getOrThrow());
	}

	private static Holder<Item> item(Item item) {
		return item.builtInRegistryHolder();
	}

	private static void collect(BiConsumer<String, JsonElement> consumer) {
		for (final var submitter : SUBMITTERS) {
			submitter.accept(consumer);
		}
	}

	@Override
	public void run(HashCache cache) throws IOException {

		final var elements = new HashMap<String, JsonElement>();

		collect((name, elem) -> {
			if (elements.put(name, elem) != null) {
				throw new IllegalArgumentException("An element with name " + name + " has already been added.");
			}
		});

		Path path = this.generator.getOutputFolder();

		// final var paths = this.output.createPathProvider(PackOutput.Target.DATA_PACK, "data_maps");
		// 	elements.entrySet().stream().map(x ->
		// 				DataProvider.save(
		// 					cache,
		// 					x.getValue(),
		// 					paths.json(new ResourceLocation("farmersdelight", x.getKey()))
		// 				)
		// 			)
		// 			.toArray(CompletableFuture[]::new);
	}

	@Override
	public String getName() {
		return "Farmer's Delight Data Maps";
	}
}
