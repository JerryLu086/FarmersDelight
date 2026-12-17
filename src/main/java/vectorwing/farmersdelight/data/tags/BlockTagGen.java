package vectorwing.farmersdelight.data.tags;

import net.minecraft.tags.BlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.BlockTagProvider;
import net.minecraft.world.level.block.Blocks;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import jerrylu086.backporting_lib.tags.LibraryBlockTags;
import vectorwing.farmersdelight.common.tags.ModBlockTags;

public class BlockTagGen extends BlockTagProvider {

    public BlockTagGen(FabricDataGenerator dataGenerator) {
        super(dataGenerator);
    }

    @Override
    protected void generateTags() {

		getOrCreateTagBuilder(BlockTags.DIRT)
			.add(ModBlocks.RICH_SOIL.get())

		;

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
	}

	@Override
	public String getName() {
		return "Farmer's Delight: Tags - Blocks";
	}
}