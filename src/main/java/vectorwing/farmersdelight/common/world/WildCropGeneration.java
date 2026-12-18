package vectorwing.farmersdelight.common.world;

import net.fabricmc.fabric.api.tag.convention.v1.ConventionalBiomeTags;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.Vec3i;
import net.minecraft.data.BuiltinRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RandomizedIntStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.placement.*;
import vectorwing.farmersdelight.common.block.MushroomColonyBlock;
import vectorwing.farmersdelight.common.registry.ModBiomeFeatures;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.tags.ModBlockTags;
import vectorwing.farmersdelight.common.world.configuration.WildCropConfiguration;

import org.jetbrains.annotations.Nullable;

import vectorwing.farmersdelight.common.world.filter.BiomeTagFilter;

import java.util.List;

import static vectorwing.farmersdelight.lib.Mods.*;

@SuppressWarnings("SameParameterValue")
public class WildCropGeneration {

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_SANDY_SHRUB =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_sandy_shrub").location(),
			new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(32, 2, 3,
				plantPlacedFeature(ModBlocks.SANDY_SHRUB.get(), BlockTags.SAND))));

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_WILD_CABBAGES =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_wild_cabbages").location(),
			wildCropConfiguredFeature(ModBlocks.WILD_CABBAGES.get(), ModBlocks.SANDY_SHRUB.get(), BlockTags.SAND));

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_WILD_ONIONS =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_wild_onions").location(),
			wildCropConfiguredFeature(ModBlocks.WILD_ONIONS.get(), Blocks.ALLIUM, BlockTags.DIRT));

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_WILD_TOMATOES =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_wild_tomatoes").location(),
			wildCropConfiguredFeature(ModBlocks.WILD_TOMATOES.get(), Blocks.DEAD_BUSH, ModBlockTags.TERRAIN));

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_WILD_CARROTS =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_wild_carrots").location(),
			wildCropConfiguredFeature(ModBlocks.WILD_CARROTS.get(), Blocks.GRASS, Blocks.COARSE_DIRT, BlockTags.DIRT));

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_WILD_POTATOES =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_wild_potatoes").location(),
			wildCropConfiguredFeature(ModBlocks.WILD_POTATOES.get(), Blocks.FERN, BlockTags.DIRT));

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_WILD_BEETROOTS =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_wild_beetroots").location(),
			wildCropConfiguredFeature(ModBlocks.WILD_BEETROOTS.get(), ModBlocks.SANDY_SHRUB.get(), BlockTags.SAND));

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_WILD_RICE =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_wild_rice").location(),
			new ConfiguredFeature<>(ModBiomeFeatures.WILD_RICE.get(), new RandomPatchConfiguration(96, 7, 3,
				plantPlacedFeature(ModBlocks.WILD_RICE.get(), BlockTags.DIRT))));

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_BROWN_MUSHROOM_COLONIES =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_brown_mushroom_colony").location(),
			mushroomColonyConfiguredFeature(ModBlocks.BROWN_MUSHROOM_COLONY.get(), Blocks.BROWN_MUSHROOM));

	public static Holder<ConfiguredFeature<?, ?>> FEATURE_PATCH_RED_MUSHROOM_COLONIES =
		registerConfiguredFeature(registerConfiguredFeatureKey("patch_red_mushroom_colony").location(),
			mushroomColonyConfiguredFeature(ModBlocks.RED_MUSHROOM_COLONY.get(), Blocks.RED_MUSHROOM));

	public static ResourceKey<PlacedFeature> PATCH_WILD_CABBAGES = registerPlacedFeatureKey("patch_wild_cabbages");
	public static ResourceKey<PlacedFeature> PATCH_WILD_ONIONS = registerPlacedFeatureKey("patch_wild_onions");
	public static ResourceKey<PlacedFeature> PATCH_WILD_TOMATOES = registerPlacedFeatureKey("patch_wild_tomatoes");
	public static ResourceKey<PlacedFeature> PATCH_WILD_CARROTS = registerPlacedFeatureKey("patch_wild_carrots");
	public static ResourceKey<PlacedFeature> PATCH_WILD_POTATOES = registerPlacedFeatureKey("patch_wild_potatoes");
	public static ResourceKey<PlacedFeature> PATCH_WILD_BEETROOTS = registerPlacedFeatureKey("patch_wild_beetroots");
	public static ResourceKey<PlacedFeature> PATCH_WILD_RICE = registerPlacedFeatureKey("patch_wild_rice");
	public static ResourceKey<PlacedFeature> PATCH_BROWN_MUSHROOM_COLONIES = registerPlacedFeatureKey("patch_brown_mushroom_colony");
	public static ResourceKey<PlacedFeature> PATCH_RED_MUSHROOM_COLONIES = registerPlacedFeatureKey("patch_red_mushroom_colony");

	private static ResourceKey<ConfiguredFeature<?, ?>> registerConfiguredFeatureKey(String name) {
		return ResourceKey.create(Registry.CONFIGURED_FEATURE_REGISTRY, FARMERS_DELIGHT.path(name));
	}

	private static ResourceKey<PlacedFeature> registerPlacedFeatureKey(String name) {
		return ResourceKey.create(Registry.PLACED_FEATURE_REGISTRY, FARMERS_DELIGHT.path(name));
	}

	public static void init() {

		registerPlacedFeature(PATCH_WILD_CABBAGES.location(), createPlacedFeature(FEATURE_PATCH_WILD_CABBAGES, 30).feature());
		registerPlacedFeature(PATCH_WILD_ONIONS.location(), createPlacedFeature(FEATURE_PATCH_WILD_ONIONS, 120).feature());
		registerPlacedFeature(PATCH_WILD_TOMATOES.location(), createPlacedFeature(FEATURE_PATCH_WILD_TOMATOES, 100).feature());
		registerPlacedFeature(PATCH_WILD_CARROTS.location(), createPlacedFeature(FEATURE_PATCH_WILD_CARROTS, 120).feature());
		registerPlacedFeature(PATCH_WILD_POTATOES.location(), createPlacedFeature(FEATURE_PATCH_WILD_POTATOES, 100).feature());
		registerPlacedFeature(PATCH_WILD_BEETROOTS.location(), createPlacedFeature(FEATURE_PATCH_WILD_BEETROOTS, 30).feature());
		registerPlacedFeature(PATCH_WILD_RICE.location(), createPlacedFeature(FEATURE_PATCH_WILD_RICE, 20).feature());
		registerPlacedFeature(PATCH_BROWN_MUSHROOM_COLONIES.location(), createPlacedFeature(FEATURE_PATCH_BROWN_MUSHROOM_COLONIES, 15).feature());
		registerPlacedFeature(PATCH_RED_MUSHROOM_COLONIES.location(), createPlacedFeature(FEATURE_PATCH_RED_MUSHROOM_COLONIES, 15).feature());

	}

	private static ConfiguredFeature<?, ?> wildCropConfiguredFeature(Block primaryBlock, Block secondaryBlock, TagKey<Block> blocksToTarget) {
		return defaultWildCropConfiguredFeature(
				plantPlacedFeature(primaryBlock, blocksToTarget),
				plantPlacedFeature(secondaryBlock, blocksToTarget),
				null
		);
	}

	private static ConfiguredFeature<?, ?> wildCropConfiguredFeature(Block primaryBlock, Block secondaryBlock, Block floorBlock, TagKey<Block> blocksToTarget) {
		return defaultWildCropConfiguredFeature(
				plantPlacedFeature(primaryBlock, blocksToTarget),
				plantPlacedFeature(secondaryBlock, blocksToTarget),
				floorPlacedFeature(floorBlock, blocksToTarget)
		);
	}

	private static ConfiguredFeature<?, ?> mushroomColonyConfiguredFeature(Block colonyBlock, Block mushroomBlock) {
		return defaultWildCropConfiguredFeature(
				Holder.direct(new PlacedFeature(
						Holder.direct(new ConfiguredFeature<>(
								Feature.SIMPLE_BLOCK,
								new SimpleBlockConfiguration(new RandomizedIntStateProvider(
										BlockStateProvider.simple(colonyBlock),
										MushroomColonyBlock.COLONY_AGE,
										UniformInt.of(0, 3)
								))
						)),
						placeOnTopOfModifier(Blocks.MYCELIUM)
				)),
				plantPlacedFeature(mushroomBlock, Blocks.MYCELIUM),
				null
		);
	}

	private static ConfiguredFeature<?, ?> defaultWildCropConfiguredFeature(Holder<PlacedFeature> primaryFeature, Holder<PlacedFeature> secondaryFeature, @Nullable Holder<PlacedFeature> floorFeature) {
		return new ConfiguredFeature<>(
				ModBiomeFeatures.WILD_CROP.get(),
				new WildCropConfiguration(64, 6, 3, primaryFeature, secondaryFeature, floorFeature)
		);
	}

	private static Holder<PlacedFeature> plantPlacedFeature(Block block, Block blocksToPlaceOn) {
		return Holder.direct(new PlacedFeature(
				Holder.direct(new ConfiguredFeature<>(
						Feature.SIMPLE_BLOCK,
						new SimpleBlockConfiguration(SimpleStateProvider.simple(block))
				)),
				placeOnTopOfModifier(blocksToPlaceOn)
		));
	}

	private static Holder<PlacedFeature> plantPlacedFeature(Block block, TagKey<Block> blocksToPlaceOn) {
		return Holder.direct(new PlacedFeature(
				Holder.direct(new ConfiguredFeature<>(
						Feature.SIMPLE_BLOCK,
						new SimpleBlockConfiguration(SimpleStateProvider.simple(block))
				)),
				placeOnTopOfModifier(blocksToPlaceOn)
		));
	}

	private static Holder<PlacedFeature> floorPlacedFeature(Block block, TagKey<Block> blocksToReplace) {
		return Holder.direct(new PlacedFeature(
				Holder.direct(new ConfiguredFeature<>(
						Feature.SIMPLE_BLOCK,
						new SimpleBlockConfiguration(SimpleStateProvider.simple(block))
				)),
				replaceBlockModifier(blocksToReplace)
		));
	}

	private static List<PlacementModifier> placeOnTopOfModifier(Block blockToPlaceOn) {
		return List.of(BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
			BlockPredicate.matchesBlocks(List.of(Blocks.AIR)),
				BlockPredicate.matchesBlocks(List.of(blockToPlaceOn), new Vec3i(0, -1, 0))
		)));
	}

	private static List<PlacementModifier> placeOnTopOfModifier(TagKey<Block> blocksToPlaceOn) {
		return List.of(BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
				BlockPredicate.matchesBlocks(List.of(Blocks.AIR)),
				BlockPredicate.matchesTag(blocksToPlaceOn, new Vec3i(0, -1, 0))
		)));
	}

	private static List<PlacementModifier> replaceBlockModifier(TagKey<Block> blocksToReplace) {
		return List.of(BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
				BlockPredicate.replaceable(new Vec3i(0, 1, 0)),
				BlockPredicate.matchesTag(blocksToReplace)
		)));
	}

	static Holder<PlacedFeature> registerPlacedFeature(ResourceLocation id, Holder<? extends ConfiguredFeature<?, ?>> feature, PlacementModifier... modifiers) {
		return BuiltinRegistries.register(BuiltinRegistries.PLACED_FEATURE, id, new PlacedFeature(Holder.hackyErase(feature), List.of(modifiers)));
	}

	public static <FC extends FeatureConfiguration, F extends Feature<FC>> Holder<ConfiguredFeature<?, ?>> registerConfiguredFeature(ResourceLocation id, ConfiguredFeature<FC, F> feature) {
		return BuiltinRegistries.register(BuiltinRegistries.CONFIGURED_FEATURE, id, feature);
	}

	private static PlacedFeature createPlacedFeature(Holder<ConfiguredFeature<?, ?>> feature, int rarity) {
		return new PlacedFeature(feature, List.of(
				RarityFilter.onAverageOnceEvery(rarity),
				InSquarePlacement.spread(),
				HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),
				BiomeFilter.biome(),
				BiomeTagFilter.create(ConventionalBiomeTags.IN_OVERWORLD)
		));
	}
}
