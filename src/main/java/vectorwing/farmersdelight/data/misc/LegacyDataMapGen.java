package vectorwing.farmersdelight.data.misc;

import net.minecraft.core.Holder;
import net.minecraft.data.DataProvider;
import net.minecraft.data.HashCache;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import vectorwing.farmersdelight.common.datamap.CraftRemainderOverride;
import vectorwing.farmersdelight.common.datamap.MushroomColony;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.LegacyModDataMaps;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

@Deprecated
public class LegacyDataMapGen implements DataProvider {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private final FabricDataGenerator generator;

	public LegacyDataMapGen(FabricDataGenerator generator) {
		this.generator = generator;
	}

	private static final List<Consumer<BiConsumer<String, JsonElement>>> SUBMITTERS = List.of(
		LegacyDataMapGen::colonies,
		LegacyDataMapGen::craftRemainderOverrides
	);

	private static void colonies(BiConsumer<String, JsonElement> consumer) {
		var map = new LinkedHashMap<Holder<Block>, MushroomColony>();
		map.put(block(Blocks.BROWN_MUSHROOM), new MushroomColony(ModBlocks.BROWN_MUSHROOM_COLONY.get()));
		map.put(block(Blocks.RED_MUSHROOM), new MushroomColony(ModBlocks.RED_MUSHROOM_COLONY.get()));
		consumer.accept("block/" + LegacyModDataMaps.MUSHROOM_COLONIES.id().getPath(), LegacyModDataMaps.MUSHROOM_COLONIES.blockCodec().encodeStart(JsonOps.INSTANCE, map).getOrThrow(false, IllegalStateException::new));
	}

	private static void craftRemainderOverrides(BiConsumer<String, JsonElement> consumer) {
		var map = new LinkedHashMap<Holder<Item>, CraftRemainderOverride>();
		map.put(item(Items.AXOLOTL_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.BEETROOT_SOUP), new CraftRemainderOverride(Items.BOWL));
		map.put(item(Items.COD_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.EXPERIENCE_BOTTLE), new CraftRemainderOverride(Items.GLASS_BOTTLE));
		map.put(item(Items.LINGERING_POTION), new CraftRemainderOverride(Items.GLASS_BOTTLE));
		map.put(item(Items.MUSHROOM_STEW), new CraftRemainderOverride(Items.BOWL));
		map.put(item(Items.POTION), new CraftRemainderOverride(Items.GLASS_BOTTLE));
		map.put(item(Items.POWDER_SNOW_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.PUFFERFISH_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.RABBIT_STEW), new CraftRemainderOverride(Items.BOWL));
		map.put(item(Items.SALMON_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		map.put(item(Items.SPLASH_POTION), new CraftRemainderOverride(Items.GLASS_BOTTLE));
		map.put(item(Items.SUSPICIOUS_STEW), new CraftRemainderOverride(Items.BOWL));
		map.put(item(Items.TROPICAL_FISH_BUCKET), new CraftRemainderOverride(Items.BUCKET));
		consumer.accept("item/" + LegacyModDataMaps.CRAFT_REMAINDER_OVERRIDES.id().getPath(), LegacyModDataMaps.CRAFT_REMAINDER_OVERRIDES.itemCodec().encodeStart(JsonOps.INSTANCE, map).getOrThrow(false, IllegalStateException::new));
	}

	private static Holder<Item> item(Item item) {
		return item.builtInRegistryHolder();
	}

	private static Holder<Block> block(Block block) {
		return block.builtInRegistryHolder();
	}

	private static void collect(BiConsumer<String, JsonElement> consumer) {
		for (final var submitter : SUBMITTERS) {
			submitter.accept(consumer);
		}
	}

	@Override
	public void run(HashCache cache) {

		final var elements = new HashMap<String, JsonElement>();
		collect((name, elem) -> {
			if (elements.put(name, elem) != null) {
				throw new IllegalArgumentException("An element with name " + name + " has already been added.");
			}
		});

		elements.forEach((key, value) -> {
			try {
				DataProvider.save(GSON, cache, value, getOutputPath(new ResourceLocation("farmersdelight", key)));
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		});
	}

	private Path getOutputPath(ResourceLocation id) {
		return generator.getOutputFolder().resolve("data/%s/data_maps/%s.json".formatted(id.getNamespace(), id.getPath()));
	}

	@Override
	public String getName() {
		return "Farmer's Delight Data Maps";
	}
}
