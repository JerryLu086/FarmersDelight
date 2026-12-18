package vectorwing.farmersdelight.data.tags;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.DynamicRegistryTagProvider;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalBiomeTags;
import vectorwing.farmersdelight.lib.FDRefabricatedTags;

import java.nio.file.Path;

public class BiomeTagGen extends DynamicRegistryTagProvider<Biome> {
	private static final ResourceKey<Registry<Biome>> REGISTRY = Registry.BIOME_REGISTRY;

	public BiomeTagGen(FabricDataGenerator dataGenerator) {
		super(dataGenerator, REGISTRY, REGISTRY.location().getPath(), "Biome Tags");
	}

	@Override
	protected void generateTags() {

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.HAS_BROWN_MUSHROOM_COLONY)
			.forceAddTag(ConventionalBiomeTags.MUSHROOM)
			.add(Biomes.MUSHROOM_FIELDS)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.HAS_RED_MUSHROOM_COLONY)
			.forceAddTag(ConventionalBiomeTags.MUSHROOM)
			.add(Biomes.MUSHROOM_FIELDS)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.HAS_WILD_BEETROOTS)
			.forceAddTag(ConventionalBiomeTags.BEACH)
			.add(Biomes.BEACH)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.HAS_WILD_CABBAGE)
			.forceAddTag(ConventionalBiomeTags.BEACH)
			.add(Biomes.BEACH)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_CARROTS_BLACKLIST)
			.forceAddTag(ConventionalBiomeTags.MUSHROOM)
			.add(Biomes.MUSHROOM_FIELDS)
			.add(Biomes.LUSH_CAVES)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_CARROTS_WHITELIST)
			.forceAddTag(ConventionalBiomeTags.IN_OVERWORLD)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_ONIONS_BLACKLIST)
			.forceAddTag(ConventionalBiomeTags.MUSHROOM)
			.add(Biomes.MUSHROOM_FIELDS)
			.add(Biomes.LUSH_CAVES)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_ONIONS_WHITELIST)
			.forceAddTag(ConventionalBiomeTags.IN_OVERWORLD)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_POTATOES_BLACKLIST)
			.forceAddTag(ConventionalBiomeTags.UNDERGROUND)
			.add(Biomes.LUSH_CAVES)
			.add(Biomes.DRIPSTONE_CAVES)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_POTATOES_WHITELIST)
			.forceAddTag(ConventionalBiomeTags.IN_OVERWORLD)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_RICE_BLACKLIST)
			.forceAddTag(ConventionalBiomeTags.UNDERGROUND)
			.add(Biomes.LUSH_CAVES)
			.add(Biomes.DRIPSTONE_CAVES)

		;

		// No #c:is_wet/overworld?
		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_RICE_WHITELIST)
			.add(Biomes.SWAMP)
			.add(Biomes.JUNGLE)
			.add(Biomes.SPARSE_JUNGLE)
			.add(Biomes.BEACH)
			.add(Biomes.BAMBOO_JUNGLE)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_TOMATOES_BLACKLIST)
			.forceAddTag(ConventionalBiomeTags.UNDERGROUND)
			.add(Biomes.LUSH_CAVES)
			.add(Biomes.DRIPSTONE_CAVES)

		;

		getOrCreateTagBuilder(FDRefabricatedTags.Biomes.WILD_TOMATOES_WHITELIST)
			.add(Biomes.DESERT)
			.add(Biomes.JUNGLE)
			.add(Biomes.SPARSE_JUNGLE)
			.add(Biomes.SAVANNA)
			.add(Biomes.SAVANNA_PLATEAU)
			.add(Biomes.WINDSWEPT_SAVANNA)
			.add(Biomes.STONY_PEAKS)
			.add(Biomes.WARM_OCEAN)
			.add(Biomes.ERODED_BADLANDS)
			.add(Biomes.BAMBOO_JUNGLE)

		;
	}

	@Override
	protected Path getPath(ResourceLocation id) {
		return this.generator.getOutputFolder().resolve("data/" + id.getNamespace() + "/" + TagManager.getTagDir(REGISTRY) + "/" + id.getPath() + ".json");
	}

	@Override
	public String getName() {
		return "Farmer's Delight: Tags - Biomes";
	}
}
