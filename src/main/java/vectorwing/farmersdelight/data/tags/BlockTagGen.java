package vectorwing.farmersdelight.data.tags;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.BlockTagProvider;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.tags.CommonTags;
import vectorwing.farmersdelight.common.tags.ModBlockTags;
import jerrylu086.backporting_lib.tags.LibraryBlockTags;

import static vectorwing.farmersdelight.lib.Mods.*;

public class BlockTagGen extends BlockTagProvider {

    public BlockTagGen(FabricDataGenerator dataGenerator) {
        super(dataGenerator);
    }

    @Override
    protected void generateTags() {
		generateMineables();
		generateVanilla();
		generateCommon();
		generateModded();
		generateCompat();
		generateLibrary();
	}

	private void generateMineables() {

		getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_AXE)
			.add(
				ModBlocks.WOODEN_BASKET.get(),
				ModBlocks.BAMBOO_BASKET.get(),
				ModBlocks.ROPE_FENCE.get(),
				ModBlocks.ROPE_FENCE_GATE.get(),
				ModBlocks.CUTTING_BOARD.get(),
				ModBlocks.CARROT_CRATE.get(),
				ModBlocks.POTATO_CRATE.get(),
				ModBlocks.BEETROOT_CRATE.get(),
				ModBlocks.CABBAGE_CRATE.get(),
				ModBlocks.TOMATO_CRATE.get(),
				ModBlocks.ONION_CRATE.get(),
				ModBlocks.APPLE_CRATE.get(),
				ModBlocks.GOLDEN_APPLE_CRATE.get(),
				ModBlocks.GOLDEN_CARROT_CRATE.get(),
				ModBlocks.CHORUS_FRUIT_CRATE.get(),
				ModBlocks.BROWN_MUSHROOM_CRATE.get(),
				ModBlocks.RED_MUSHROOM_CRATE.get(),
				ModBlocks.EGG_CARTON.get(),
				ModBlocks.OAK_CABINET.get(),
				ModBlocks.BIRCH_CABINET.get(),
				ModBlocks.SPRUCE_CABINET.get(),
				ModBlocks.JUNGLE_CABINET.get(),
				ModBlocks.ACACIA_CABINET.get(),
				ModBlocks.DARK_OAK_CABINET.get(),
				ModBlocks.CRIMSON_CABINET.get(),
				ModBlocks.WARPED_CABINET.get(),
				ModBlocks.SANDY_SHRUB.get(),
				ModBlocks.ROAST_CHICKEN_BLOCK.get(),
				ModBlocks.STUFFED_PUMPKIN_BLOCK.get(),
				ModBlocks.SHEPHERDS_PIE_BLOCK.get(),
				ModBlocks.HONEY_GLAZED_HAM_BLOCK.get(),
				ModBlocks.GLEAMING_SALAD_BLOCK.get(),
				ModBlocks.RICE_ROLL_MEDLEY_BLOCK.get()
			)
		;

		getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_HOE)
			.add(
				ModBlocks.RICE_BALE.get(),
				ModBlocks.STRAW_BALE.get()
			)

		;

		getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_SHOVEL)
			.add(
				ModBlocks.STOVE.get(),
				ModBlocks.COOKING_POT.get(),
				ModBlocks.SKILLET.get()
			)

		;

		getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
			.add(
				ModBlocks.ORGANIC_COMPOST.get(),
				ModBlocks.RICH_SOIL.get(),
				ModBlocks.RICH_SOIL_FARMLAND.get()
			)

		;

		getOrCreateTagBuilder(ModBlockTags.MINEABLE_WITH_KNIFE)
			.add(
				Blocks.CACTUS,
				Blocks.MELON,
				Blocks.PUMPKIN,
				Blocks.CARVED_PUMPKIN,
				Blocks.JACK_O_LANTERN,
				Blocks.COBWEB,
				Blocks.CAKE,
				ModBlocks.RICE_BAG.get(),
				ModBlocks.SWEET_BERRIES_BAG.get(),
				ModBlocks.GLOW_BERRIES_BAG.get(),
				ModBlocks.COCOA_BEANS_BAG.get(),
				ModBlocks.APPLE_PIE.get(),
				ModBlocks.SWEET_BERRY_CHEESECAKE.get(),
				ModBlocks.CHOCOLATE_PIE.get(),
				ModBlocks.PUMPKIN_PIE.get()
			)
			.forceAddTag(BlockTags.CARPETS)
			.forceAddTag(BlockTags.WOOL)
			.forceAddTag(BlockTags.CANDLE_CAKES)
			.forceAddTag(ModBlockTags.STRAW_BLOCKS)
			.forceAddTag(CommonTags.Blocks.MINEABLE_WITH_KNIFE)

		;
	}

	private void generateVanilla() {

		getOrCreateTagBuilder(BlockTags.CLIMBABLE)
			.add(
				ModBlocks.ROPE.get(),
				ModBlocks.TOMATO_CROP_ON_ROPE.get()
			)
		;

		getOrCreateTagBuilder(BlockTags.FENCES)
			.add(ModBlocks.ROPE_FENCE.get())

		;

		getOrCreateTagBuilder(BlockTags.FENCE_GATES)
			.add(ModBlocks.ROPE_FENCE_GATE.get())

		;

		getOrCreateTagBuilder(BlockTags.REPLACEABLE_PLANTS)
			.add(ModBlocks.SANDY_SHRUB.get());

		getOrCreateTagBuilder(BlockTags.BAMBOO_PLANTABLE_ON)
			.add(ModBlocks.RICH_SOIL.get());

		getOrCreateTagBuilder(BlockTags.MUSHROOM_GROW_BLOCK)
			.add(
				ModBlocks.ORGANIC_COMPOST.get(),
				ModBlocks.RICH_SOIL.get()
			)
		;
		getOrCreateTagBuilder(BlockTags.CROPS)
			.add(
				ModBlocks.CABBAGE_CROP.get(),
				ModBlocks.ONION_CROP.get(),
				ModBlocks.RICE_CROP_PANICLES.get(),
				ModBlocks.BUDDING_TOMATO_CROP.get(),
				ModBlocks.TOMATO_CROP.get(),
				ModBlocks.TOMATO_CROP_ON_ROPE.get()
			)
		;

		getOrCreateTagBuilder(BlockTags.STANDING_SIGNS)
			.add(
				ModBlocks.CANVAS_SIGN.get(),
				ModBlocks.WHITE_CANVAS_SIGN.get(),
				ModBlocks.ORANGE_CANVAS_SIGN.get(),
				ModBlocks.MAGENTA_CANVAS_SIGN.get(),
				ModBlocks.LIGHT_BLUE_CANVAS_SIGN.get(),
				ModBlocks.YELLOW_CANVAS_SIGN.get(),
				ModBlocks.LIME_CANVAS_SIGN.get(),
				ModBlocks.PINK_CANVAS_SIGN.get(),
				ModBlocks.GRAY_CANVAS_SIGN.get(),
				ModBlocks.LIGHT_GRAY_CANVAS_SIGN.get(),
				ModBlocks.CYAN_CANVAS_SIGN.get(),
				ModBlocks.PURPLE_CANVAS_SIGN.get(),
				ModBlocks.BLUE_CANVAS_SIGN.get(),
				ModBlocks.BROWN_CANVAS_SIGN.get(),
				ModBlocks.GREEN_CANVAS_SIGN.get(),
				ModBlocks.RED_CANVAS_SIGN.get(),
				ModBlocks.BLACK_CANVAS_SIGN.get()
			)
		;

		getOrCreateTagBuilder(BlockTags.WALL_SIGNS)
			.add(
				ModBlocks.CANVAS_WALL_SIGN.get(),
				ModBlocks.WHITE_CANVAS_WALL_SIGN.get(),
				ModBlocks.ORANGE_CANVAS_WALL_SIGN.get(),
				ModBlocks.MAGENTA_CANVAS_WALL_SIGN.get(),
				ModBlocks.LIGHT_BLUE_CANVAS_WALL_SIGN.get(),
				ModBlocks.YELLOW_CANVAS_WALL_SIGN.get(),
				ModBlocks.LIME_CANVAS_WALL_SIGN.get(),
				ModBlocks.PINK_CANVAS_WALL_SIGN.get(),
				ModBlocks.GRAY_CANVAS_WALL_SIGN.get(),
				ModBlocks.LIGHT_GRAY_CANVAS_WALL_SIGN.get(),
				ModBlocks.CYAN_CANVAS_WALL_SIGN.get(),
				ModBlocks.PURPLE_CANVAS_WALL_SIGN.get(),
				ModBlocks.BLUE_CANVAS_WALL_SIGN.get(),
				ModBlocks.BROWN_CANVAS_WALL_SIGN.get(),
				ModBlocks.GREEN_CANVAS_WALL_SIGN.get(),
				ModBlocks.RED_CANVAS_WALL_SIGN.get(),
				ModBlocks.BLACK_CANVAS_WALL_SIGN.get()
			)
		;

		getOrCreateTagBuilder(BlockTags.SMALL_FLOWERS)
			.add(
				ModBlocks.WILD_CARROTS.get(),
				ModBlocks.WILD_POTATOES.get(),
				ModBlocks.WILD_BEETROOTS.get(),
				ModBlocks.WILD_CABBAGES.get(),
				ModBlocks.WILD_TOMATOES.get(),
				ModBlocks.WILD_ONIONS.get()
			)
		;

		getOrCreateTagBuilder(BlockTags.TALL_FLOWERS)
			.add(ModBlocks.WILD_RICE.get())

		;

		getOrCreateTagBuilder(BlockTags.DIRT)
			.add(ModBlocks.RICH_SOIL.get())

		;
	}

	private void generateCommon() {
		getOrCreateTagBuilder(CommonTags.Blocks.MINEABLE_WITH_KNIFE);
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_CARROT).add(ModBlocks.CARROT_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_POTATO).add(ModBlocks.POTATO_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_BEETROOT).add(ModBlocks.BEETROOT_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_CABBAGE).add(ModBlocks.CABBAGE_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_TOMATO).add(ModBlocks.TOMATO_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_ONION).add(ModBlocks.ONION_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_APPLE).add(ModBlocks.APPLE_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_GOLDEN_APPLE).add(ModBlocks.GOLDEN_APPLE_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_GOLDEN_CARROT).add(ModBlocks.GOLDEN_CARROT_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_CHORUS_FRUIT).add(ModBlocks.CHORUS_FRUIT_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_BROWN_MUSHROOM).add(ModBlocks.BROWN_MUSHROOM_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_RED_MUSHROOM).add(ModBlocks.RED_MUSHROOM_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_EGG).add(ModBlocks.EGG_CARTON.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_STRAW).add(ModBlocks.STRAW_BALE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_RICE_PANICLE).add(ModBlocks.RICE_BALE.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_RICE).add(ModBlocks.RICE_BAG.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_SWEET_BERRIES).add(ModBlocks.SWEET_BERRIES_BAG.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_GLOW_BERRIES).add(ModBlocks.GLOW_BERRIES_BAG.get());
		getOrCreateTagBuilder(CommonTags.Blocks.STORAGE_BLOCKS_COCOA_BEANS).add(ModBlocks.COCOA_BEANS_BAG.get());
	}

	private void generateNeo() {
		// getOrCreateTagBuilder(ConventionalBlockTags.ROPES).add(ModBlocks.ROPE.get());
		// getOrCreateTagBuilder(ConventionalBlockTags.FENCES).add(ModBlocks.ROPE_FENCE.get());
		// getOrCreateTagBuilder(ConventionalBlockTags.FENCE_GATES).add(ModBlocks.ROPE_FENCE_GATE.get());
		//
		// getOrCreateTagBuilder(ConventionalBlockTags.STORAGE_BLOCKS).addTags(
		// 	CommonTags.Blocks.STORAGE_BLOCKS_CARROT,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_POTATO,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_BEETROOT,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_CABBAGE,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_TOMATO,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_ONION,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_APPLE,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_CHORUS_FRUIT,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_BROWN_MUSHROOM,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_RED_MUSHROOM,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_STRAW,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_RICE_PANICLE,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_RICE,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_SWEET_BERRIES,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_GLOW_BERRIES,
		// 	CommonTags.Blocks.STORAGE_BLOCKS_COCOA_BEANS
		// );
	}

	private void generateModded() {

		getOrCreateTagBuilder(ModBlockTags.FEASTS)
			.add(
				ModBlocks.ROAST_CHICKEN_BLOCK.get(),
				ModBlocks.STUFFED_PUMPKIN_BLOCK.get(),
				ModBlocks.SHEPHERDS_PIE_BLOCK.get(),
				ModBlocks.HONEY_GLAZED_HAM_BLOCK.get(),
				ModBlocks.GLEAMING_SALAD_BLOCK.get(),
				ModBlocks.RICE_ROLL_MEDLEY_BLOCK.get()
			)
		;

		getOrCreateTagBuilder(ModBlockTags.PIES)
			.add(
				ModBlocks.APPLE_PIE.get(),
				ModBlocks.SWEET_BERRY_CHEESECAKE.get(),
				ModBlocks.CHOCOLATE_PIE.get(),
				ModBlocks.PUMPKIN_PIE.get()
			)
		;

		getOrCreateTagBuilder(ModBlockTags.PIES)
			.add(
				ModBlocks.APPLE_PIE.get(),
				ModBlocks.SWEET_BERRY_CHEESECAKE.get(),
				ModBlocks.CHOCOLATE_PIE.get(),
				ModBlocks.PUMPKIN_PIE.get()
			)
		;

		getOrCreateTagBuilder(ModBlockTags.TERRAIN)
			.forceAddTag(BlockTags.DIRT)
			.forceAddTag(BlockTags.SAND)

		;

		getOrCreateTagBuilder(ModBlockTags.STRAW_BLOCKS)
			.add(
				ModBlocks.ROPE.get(),
				ModBlocks.SAFETY_NET.get(),
				ModBlocks.CANVAS_RUG.get(),
				ModBlocks.TATAMI.get(),
				ModBlocks.FULL_TATAMI_MAT.get(),
				ModBlocks.HALF_TATAMI_MAT.get()
			)
		;

		getOrCreateTagBuilder(ModBlockTags.WILD_CROPS)
			.add(
				ModBlocks.WILD_CARROTS.get(),
				ModBlocks.WILD_POTATOES.get(),
				ModBlocks.WILD_BEETROOTS.get(),
				ModBlocks.WILD_CABBAGES.get(),
				ModBlocks.WILD_TOMATOES.get(),
				ModBlocks.WILD_ONIONS.get(),
				ModBlocks.WILD_RICE.get()
			)
		;

		getOrCreateTagBuilder(ModBlockTags.CABINETS_WOODEN)
			.add(
				ModBlocks.OAK_CABINET.get(),
				ModBlocks.BIRCH_CABINET.get(),
				ModBlocks.SPRUCE_CABINET.get(),
				ModBlocks.JUNGLE_CABINET.get(),
				ModBlocks.ACACIA_CABINET.get(),
				ModBlocks.DARK_OAK_CABINET.get(),
				ModBlocks.CRIMSON_CABINET.get(),
				ModBlocks.WARPED_CABINET.get()
			)
		;

		getOrCreateTagBuilder(ModBlockTags.CABINETS)
			.forceAddTag(ModBlockTags.CABINETS_WOODEN)

		;

		getOrCreateTagBuilder(ModBlockTags.MUSHROOM_COLONIES)
			.add(
				ModBlocks.BROWN_MUSHROOM_COLONY.get(),
				ModBlocks.RED_MUSHROOM_COLONY.get()
			)
		;

		getOrCreateTagBuilder(ModBlockTags.ROPES)
			.add(ModBlocks.ROPE.get())
			.addOptional(QUARK.path("rope"))
			.addOptional(SUPPLEMENTARIES.path("rope"))

		;

		getOrCreateTagBuilder(ModBlockTags.TRAY_HEAT_SOURCES)
			.add(Blocks.LAVA)
			.forceAddTag(BlockTags.CAMPFIRES)
			.forceAddTag(BlockTags.FIRE);

		getOrCreateTagBuilder(ModBlockTags.HEAT_SOURCES)
			.add(
				Blocks.MAGMA_BLOCK,
				Blocks.LAVA_CAULDRON,
				ModBlocks.STOVE.get()
			)
			.forceAddTag(ModBlockTags.TRAY_HEAT_SOURCES)

		;

		getOrCreateTagBuilder(ModBlockTags.HEAT_CONDUCTORS)
			.add(Blocks.HOPPER)
			.addOptional(CREATE.path("chute"))

		;

		getOrCreateTagBuilder(ModBlockTags.COMPOST_ACTIVATORS)
			.add(
				Blocks.BROWN_MUSHROOM,
				Blocks.RED_MUSHROOM,
				Blocks.PODZOL,
				Blocks.MYCELIUM,
				ModBlocks.ORGANIC_COMPOST.get(),
				ModBlocks.RICH_SOIL.get(),
				ModBlocks.RICH_SOIL_FARMLAND.get()
			)
			.forceAddTag(ModBlockTags.MUSHROOM_COLONIES)

		;

		getOrCreateTagBuilder(ModBlockTags.UNAFFECTED_BY_RICH_SOIL)
			.add(
				Blocks.GRASS_BLOCK,
				Blocks.MOSS_BLOCK,
				Blocks.CRIMSON_NYLIUM,
				Blocks.WARPED_NYLIUM,
				Blocks.FERN,
				Blocks.TWISTING_VINES,
				Blocks.TWISTING_VINES_PLANT,
				Blocks.BIG_DRIPLEAF,
				Blocks.BIG_DRIPLEAF_STEM,
				ModBlocks.SANDY_SHRUB.get()
			)
			.addTag(ModBlockTags.MUSHROOM_COLONIES)
			.addTag(ModBlockTags.WILD_CROPS)
			.addTag(net.minecraft.tags.BlockTags.TALL_FLOWERS)

		;

		getOrCreateTagBuilder(ModBlockTags.MUSHROOM_COLONY_GROWABLE_ON)
			.add(ModBlocks.RICH_SOIL.get())

		;

		getOrCreateTagBuilder(ModBlockTags.DROPS_CAKE_SLICE)
			.add(
				Blocks.CANDLE_CAKE,
				Blocks.WHITE_CANDLE_CAKE,
				Blocks.ORANGE_CANDLE_CAKE,
				Blocks.MAGENTA_CANDLE_CAKE,
				Blocks.LIGHT_BLUE_CANDLE_CAKE,
				Blocks.YELLOW_CANDLE_CAKE,
				Blocks.LIME_CANDLE_CAKE,
				Blocks.PINK_CANDLE_CAKE,
				Blocks.GRAY_CANDLE_CAKE,
				Blocks.LIGHT_GRAY_CANDLE_CAKE,
				Blocks.CYAN_CANDLE_CAKE,
				Blocks.PURPLE_CANDLE_CAKE,
				Blocks.BLUE_CANDLE_CAKE,
				Blocks.BROWN_CANDLE_CAKE,
				Blocks.GREEN_CANDLE_CAKE,
				Blocks.RED_CANDLE_CAKE,
				Blocks.BLACK_CANDLE_CAKE
			)

		;

		getOrCreateTagBuilder(ModBlockTags.CAMPFIRE_SIGNAL_SMOKE)
			.add(ModBlocks.STRAW_BALE.get())
			.add(ModBlocks.RICE_BALE.get())

		;

		getOrCreateTagBuilder(ModBlockTags.PLANTED_FROM_BELOW)
			.add(Blocks.CAVE_VINES)
			.add(Blocks.CAVE_VINES_PLANT)

		;
	}

	private void generateCompat() {

		getOrCreateTagBuilder(ModBlockTags.FAN_TRANSPARENT)
			.add(ModBlocks.SAFETY_NET.get())

		;

		getOrCreateTagBuilder(ModBlockTags.PASSIVE_BOILER_HEATERS)
			.add(ModBlocks.STOVE.get())

		;

		getOrCreateTagBuilder(ModBlockTags.BRITTLE)
			.add(
				ModBlocks.CUTTING_BOARD.get(),
				ModBlocks.FULL_TATAMI_MAT.get(),
				ModBlocks.HALF_TATAMI_MAT.get()
			)
			.forceAddTag(ModBlockTags.FEASTS)
			.forceAddTag(ModBlockTags.PIES)

		;
	}

	private void generateLibrary() {

		getOrCreateTagBuilder(LibraryBlockTags.SUPPORTS_VEGETATION)
			.add(ModBlocks.RICH_SOIL.get())
			.add(ModBlocks.RICH_SOIL_FARMLAND.get())

		;

		getOrCreateTagBuilder(LibraryBlockTags.SUPPORTS_CROPS)
			.add(ModBlocks.RICH_SOIL_FARMLAND.get())

		;

		getOrCreateTagBuilder(LibraryBlockTags.SUPPORTS_SUGAR_CANE)
			.add(ModBlocks.RICH_SOIL.get())

		;

		getOrCreateTagBuilder(LibraryBlockTags.SUPPORTS_BAMBOO)
			.add(ModBlocks.RICH_SOIL.get())

		;

		getOrCreateTagBuilder(LibraryBlockTags.SUPPORTS_SMALL_DRIPLEAF)
			.add(ModBlocks.RICH_SOIL.get())

		;

		getOrCreateTagBuilder(LibraryBlockTags.SUPPORTS_BIG_DRIPLEAF)
			.add(ModBlocks.RICH_SOIL.get())
			.add(ModBlocks.RICH_SOIL_FARMLAND.get())

		;

		getOrCreateTagBuilder(LibraryBlockTags.SUPPORTS_AZALEA)
			.add(ModBlocks.RICH_SOIL.get())
			.add(ModBlocks.RICH_SOIL_FARMLAND.get())

		;

		getOrCreateTagBuilder(LibraryBlockTags.MAINTAINS_FARMLAND)
			.add(ModBlocks.CABBAGE_CROP.get())
			.add(ModBlocks.BUDDING_TOMATO_CROP.get())
			.add(ModBlocks.TOMATO_CROP.get())
			.add(ModBlocks.ONION_CROP.get())
			.add(ModBlocks.RICE_CROP.get())

		;

		getOrCreateTagBuilder(LibraryBlockTags.BREAKING_BOUNDED)
			.add(ModBlocks.CANVAS_RUG.get())

		;
	}

	@Override
	public String getName() {
		return "Farmer's Delight: Tags - Blocks";
	}
}