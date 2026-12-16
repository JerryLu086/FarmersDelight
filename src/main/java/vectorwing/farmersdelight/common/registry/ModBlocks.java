package vectorwing.farmersdelight.common.registry;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Material;
import vectorwing.farmersdelight.common.BlockShapes;
import vectorwing.farmersdelight.common.block.*;

import org.jetbrains.annotations.NotNull;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModBlocks
{
	private static ToIntFunction<BlockState> litBlockEmission(int lightValue) {
		return (state) -> state.getValue(BlockStateProperties.LIT) ? lightValue : 0;
	}

	private static ToIntFunction<BlockState> glowingFeastBlockEmission() {
		return (state) -> state.getValue(FeastBlock.SERVINGS) * 3;
	}

	private static Block.Properties feastProperties() {
		return Block.Properties.of(Material.WOOD).strength(0.5F).sound(SoundType.WOOD);
	}

	// Workstations
	public static final Supplier<Block> STOVE = registerBlock("stove",
			() -> new StoveBlock(Block.Properties.copy(Blocks.BRICKS).lightLevel(litBlockEmission(13))));
	public static final Supplier<Block> COOKING_POT = registerBlock("cooking_pot",
			() -> new CookingPotBlock(Block.Properties.of(Material.METAL).strength(0.5F, 6.0F).sound(SoundType.LANTERN)));
	public static final Supplier<Block> SKILLET = registerBlock("skillet",
			() -> new SkilletBlock(Block.Properties.of(Material.METAL).strength(0.5F, 6.0F).sound(SoundType.LANTERN)));
	public static final Supplier<Block> WOODEN_BASKET = registerBlock("wooden_basket",
			() -> new BasketBlock(Block.Properties.of(Material.WOOD).strength(1.5F).sound(SoundType.WOOD)));
	public static final Supplier<Block> BAMBOO_BASKET = registerBlock("bamboo_basket",
			() -> new BasketBlock(Block.Properties.of(Material.WOOD).strength(1.5F).sound(SoundType.WOOD)));
	public static final Supplier<Block> CUTTING_BOARD = registerBlock("cutting_board",
			() -> new CuttingBoardBlock(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F).sound(SoundType.WOOD)));

	// Crop Storage
	public static final Supplier<Block> CARROT_CRATE = registerBlock("carrot_crate",
			() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> POTATO_CRATE = registerBlock("potato_crate",
			() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> BEETROOT_CRATE = registerBlock("beetroot_crate",
			() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> CABBAGE_CRATE = registerBlock("cabbage_crate",
			() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> TOMATO_CRATE = registerBlock("tomato_crate",
			() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> ONION_CRATE = registerBlock("onion_crate",
			() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> APPLE_CRATE = registerBlock("apple_crate",
		() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> GOLDEN_APPLE_CRATE = registerBlock("golden_apple_crate",
		() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> GOLDEN_CARROT_CRATE = registerBlock("golden_carrot_crate",
		() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> CHORUS_FRUIT_CRATE = registerBlock("chorus_fruit_crate",
		() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> BROWN_MUSHROOM_CRATE = registerBlock("brown_mushroom_crate",
		() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> RED_MUSHROOM_CRATE = registerBlock("red_mushroom_crate",
		() -> new Block(Block.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> EGG_CARTON = registerBlock("egg_carton",
		() -> new SlabBlock(Block.Properties.copy(Blocks.OAK_SLAB).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
	public static final Supplier<Block> STRAW_BALE = registerBlock("straw_bale",
			() -> new StrawBaleBlock(Block.Properties.copy(Blocks.HAY_BLOCK)));
	public static final Supplier<Block> RICE_BALE = registerBlock("rice_bale",
			() -> new RiceBaleBlock(Block.Properties.copy(Blocks.HAY_BLOCK)));
	public static final Supplier<Block> RICE_BAG = registerBlock("rice_bag",
			() -> new Block(Block.Properties.copy(Blocks.WHITE_WOOL)));
	public static final Supplier<Block> SWEET_BERRIES_BAG = registerBlock("sweet_berries_bag",
		() -> new Block(Block.Properties.copy(Blocks.WHITE_WOOL)));
	public static final Supplier<Block> GLOW_BERRIES_BAG = registerBlock("glow_berries_bag",
		() -> new Block(Block.Properties.copy(Blocks.WHITE_WOOL).lightLevel((state) -> 10)));
	public static final Supplier<Block> COCOA_BEANS_BAG = registerBlock("cocoa_beans_bag",
		() -> new Block(Block.Properties.copy(Blocks.WHITE_WOOL)));

	// Building
	public static final Supplier<Block> ROPE = registerBlock("rope",
			() -> new RopeBlock(Block.Properties.copy(Blocks.BROWN_CARPET).noCollission().noOcclusion().strength(0.2F).sound(SoundType.WOOL)));
	public static final Supplier<Block> SAFETY_NET = registerBlock("safety_net",
			() -> new SafetyNetBlock(Block.Properties.copy(Blocks.BROWN_CARPET).strength(0.2F).sound(SoundType.WOOL)));
	public static final Supplier<Block> ROPE_FENCE = registerBlock("rope_fence",
			() -> new RopeFenceBlock(Block.Properties.copy(Blocks.OAK_FENCE).strength(1.0F)));
	public static final Supplier<Block> ROPE_FENCE_GATE = registerBlock("rope_fence_gate",
			() -> new RopeFenceGateBlock(Block.Properties.copy(Blocks.OAK_FENCE).strength(1.0F)));
	public static final Supplier<Block> OAK_CABINET = registerBlock("oak_cabinet",
			() -> new CabinetBlock(Block.Properties.copy(Blocks.BARREL)));
	public static final Supplier<Block> SPRUCE_CABINET = registerBlock("spruce_cabinet",
			() -> new CabinetBlock(Block.Properties.copy(Blocks.BARREL)));
	public static final Supplier<Block> BIRCH_CABINET = registerBlock("birch_cabinet",
			() -> new CabinetBlock(Block.Properties.copy(Blocks.BARREL)));
	public static final Supplier<Block> JUNGLE_CABINET = registerBlock("jungle_cabinet",
			() -> new CabinetBlock(Block.Properties.copy(Blocks.BARREL)));
	public static final Supplier<Block> ACACIA_CABINET = registerBlock("acacia_cabinet",
			() -> new CabinetBlock(Block.Properties.copy(Blocks.BARREL)));
	public static final Supplier<Block> DARK_OAK_CABINET = registerBlock("dark_oak_cabinet",
			() -> new CabinetBlock(Block.Properties.copy(Blocks.BARREL)));
	public static final Supplier<Block> MANGROVE_CABINET = registerBlock("mangrove_cabinet",
			() -> new CabinetBlock(Block.Properties.copy(Blocks.BARREL)));
	public static final Supplier<Block> CRIMSON_CABINET = registerBlock("crimson_cabinet",
			() -> new CabinetBlock(Block.Properties.copy(Blocks.BARREL)));
	public static final Supplier<Block> WARPED_CABINET = registerBlock("warped_cabinet",
			() -> new CabinetBlock(Block.Properties.copy(Blocks.BARREL)));
	public static final Supplier<Block> CANVAS_RUG = registerBlock("canvas_rug",
			() -> new CanvasRugBlock(Block.Properties.copy(Blocks.WHITE_CARPET).sound(SoundType.GRASS).strength(0.2F)));
	public static final Supplier<Block> TATAMI = registerBlock("tatami",
			() -> new TatamiBlock(Block.Properties.copy(Blocks.WHITE_WOOL)));
	public static final Supplier<Block> FULL_TATAMI_MAT = registerBlock("full_tatami_mat",
			() -> new TatamiMatBlock(Block.Properties.copy(Blocks.WHITE_WOOL).strength(0.3F)));
	public static final Supplier<Block> HALF_TATAMI_MAT = registerBlock("half_tatami_mat",
			() -> new TatamiHalfMatBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).strength(0.3F)));

	public static final Supplier<Block> CANVAS_SIGN = registerBlock("canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), null));
	public static final Supplier<Block> WHITE_CANVAS_SIGN = registerBlock("white_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.WHITE));
	public static final Supplier<Block> ORANGE_CANVAS_SIGN = registerBlock("orange_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.ORANGE));
	public static final Supplier<Block> MAGENTA_CANVAS_SIGN = registerBlock("magenta_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.MAGENTA));
	public static final Supplier<Block> LIGHT_BLUE_CANVAS_SIGN = registerBlock("light_blue_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.LIGHT_BLUE));
	public static final Supplier<Block> YELLOW_CANVAS_SIGN = registerBlock("yellow_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.YELLOW));
	public static final Supplier<Block> LIME_CANVAS_SIGN = registerBlock("lime_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.LIME));
	public static final Supplier<Block> PINK_CANVAS_SIGN = registerBlock("pink_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.PINK));
	public static final Supplier<Block> GRAY_CANVAS_SIGN = registerBlock("gray_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.GRAY));
	public static final Supplier<Block> LIGHT_GRAY_CANVAS_SIGN = registerBlock("light_gray_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.LIGHT_GRAY));
	public static final Supplier<Block> CYAN_CANVAS_SIGN = registerBlock("cyan_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.CYAN));
	public static final Supplier<Block> PURPLE_CANVAS_SIGN = registerBlock("purple_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.PURPLE));
	public static final Supplier<Block> BLUE_CANVAS_SIGN = registerBlock("blue_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.BLUE));
	public static final Supplier<Block> BROWN_CANVAS_SIGN = registerBlock("brown_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.BROWN));
	public static final Supplier<Block> GREEN_CANVAS_SIGN = registerBlock("green_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.GREEN));
	public static final Supplier<Block> RED_CANVAS_SIGN = registerBlock("red_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.RED));
	public static final Supplier<Block> BLACK_CANVAS_SIGN = registerBlock("black_canvas_sign",
			() -> new StandingCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_SIGN), DyeColor.BLACK));

	public static final Supplier<Block> CANVAS_WALL_SIGN = registerBlock("canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(CANVAS_SIGN.get()), null));
	public static final Supplier<Block> WHITE_CANVAS_WALL_SIGN = registerBlock("white_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(WHITE_CANVAS_SIGN.get()), DyeColor.WHITE));
	public static final Supplier<Block> ORANGE_CANVAS_WALL_SIGN = registerBlock("orange_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(ORANGE_CANVAS_SIGN.get()), DyeColor.ORANGE));
	public static final Supplier<Block> MAGENTA_CANVAS_WALL_SIGN = registerBlock("magenta_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(MAGENTA_CANVAS_SIGN.get()), DyeColor.MAGENTA));
	public static final Supplier<Block> LIGHT_BLUE_CANVAS_WALL_SIGN = registerBlock("light_blue_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(LIGHT_BLUE_CANVAS_SIGN.get()), DyeColor.LIGHT_BLUE));
	public static final Supplier<Block> YELLOW_CANVAS_WALL_SIGN = registerBlock("yellow_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(YELLOW_CANVAS_SIGN.get()), DyeColor.YELLOW));
	public static final Supplier<Block> LIME_CANVAS_WALL_SIGN = registerBlock("lime_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(LIME_CANVAS_SIGN.get()), DyeColor.LIME));
	public static final Supplier<Block> PINK_CANVAS_WALL_SIGN = registerBlock("pink_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(PINK_CANVAS_SIGN.get()), DyeColor.PINK));
	public static final Supplier<Block> GRAY_CANVAS_WALL_SIGN = registerBlock("gray_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(GRAY_CANVAS_SIGN.get()), DyeColor.GRAY));
	public static final Supplier<Block> LIGHT_GRAY_CANVAS_WALL_SIGN = registerBlock("light_gray_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(LIGHT_GRAY_CANVAS_SIGN.get()), DyeColor.LIGHT_GRAY));
	public static final Supplier<Block> CYAN_CANVAS_WALL_SIGN = registerBlock("cyan_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(CYAN_CANVAS_SIGN.get()), DyeColor.CYAN));
	public static final Supplier<Block> PURPLE_CANVAS_WALL_SIGN = registerBlock("purple_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(PURPLE_CANVAS_SIGN.get()), DyeColor.PURPLE));
	public static final Supplier<Block> BLUE_CANVAS_WALL_SIGN = registerBlock("blue_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(BLUE_CANVAS_SIGN.get()), DyeColor.BLUE));
	public static final Supplier<Block> BROWN_CANVAS_WALL_SIGN = registerBlock("brown_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(BROWN_CANVAS_SIGN.get()), DyeColor.BROWN));
	public static final Supplier<Block> GREEN_CANVAS_WALL_SIGN = registerBlock("green_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(GREEN_CANVAS_SIGN.get()), DyeColor.GREEN));
	public static final Supplier<Block> RED_CANVAS_WALL_SIGN = registerBlock("red_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(RED_CANVAS_SIGN.get()), DyeColor.RED));
	public static final Supplier<Block> BLACK_CANVAS_WALL_SIGN = registerBlock("black_canvas_wall_sign",
			() -> new WallCanvasSignBlock(Block.Properties.copy(Blocks.SPRUCE_WALL_SIGN).dropsLike(BLACK_CANVAS_SIGN.get()), DyeColor.BLACK));

	// Composting
	public static final Supplier<Block> BROWN_MUSHROOM_COLONY = registerBlock("brown_mushroom_colony",
			() -> new MushroomColonyBlock(Items.BROWN_MUSHROOM.builtInRegistryHolder(), Block.Properties.copy(Blocks.BROWN_MUSHROOM)));
	public static final Supplier<Block> RED_MUSHROOM_COLONY = registerBlock("red_mushroom_colony",
			() -> new MushroomColonyBlock(Items.RED_MUSHROOM.builtInRegistryHolder(), Block.Properties.copy(Blocks.RED_MUSHROOM)));
	public static final Supplier<Block> ORGANIC_COMPOST = registerBlock("organic_compost",
			() -> new OrganicCompostBlock(Block.Properties.copy(Blocks.DIRT).strength(1.2F).sound(SoundType.CROP)));
	public static final Supplier<Block> RICH_SOIL = registerBlock("rich_soil",
			() -> new RichSoilBlock(Block.Properties.copy(Blocks.DIRT).randomTicks()));
	public static final Supplier<Block> RICH_SOIL_FARMLAND = registerBlock("rich_soil_farmland",
			() -> new RichSoilFarmlandBlock(Block.Properties.copy(Blocks.FARMLAND)));

	// Pastries
	public static final Supplier<Block> APPLE_PIE = registerBlock("apple_pie",
			() -> new PieBlock(Block.Properties.copy(Blocks.CAKE), ModItems.APPLE_PIE_SLICE::get)); //dont kill double lambda
	public static final Supplier<Block> SWEET_BERRY_CHEESECAKE = registerBlock("sweet_berry_cheesecake",
			() -> new PieBlock(Block.Properties.copy(Blocks.CAKE), ModItems.SWEET_BERRY_CHEESECAKE_SLICE::get));
	public static final Supplier<Block> CHOCOLATE_PIE = registerBlock("chocolate_pie",
			() -> new PieBlock(Block.Properties.copy(Blocks.CAKE), ModItems.CHOCOLATE_PIE_SLICE::get));
	public static final Supplier<Block> PUMPKIN_PIE = registerBlock("pumpkin_pie",
			() -> new PieBlock(Block.Properties.copy(Blocks.CAKE), ModItems.PUMPKIN_PIE_SLICE::get) {
				@Override
				@SuppressWarnings("deprecation")
				public @NotNull ItemStack getCloneItemStack(BlockGetter level, BlockPos pos, BlockState state) {
					return new ItemStack(Items.PUMPKIN_PIE);
				}
			});

	// Wild Crops
	public static final Supplier<Block> SANDY_SHRUB = registerBlock("sandy_shrub",
			() -> new SandyShrubBlock(Block.Properties.copy(Blocks.TALL_GRASS)));

	public static final Supplier<Block> WILD_CABBAGES = registerBlock("wild_cabbages",
			() -> new WildCropBlock(MobEffects.DAMAGE_BOOST, 6, Block.Properties.copy(Blocks.TALL_GRASS)));
	public static final Supplier<Block> WILD_ONIONS = registerBlock("wild_onions",
			() -> new WildCropBlock(MobEffects.FIRE_RESISTANCE, 6, Block.Properties.copy(Blocks.TALL_GRASS)));
	public static final Supplier<Block> WILD_TOMATOES = registerBlock("wild_tomatoes",
			() -> new WildCropBlock(MobEffects.POISON, 10, Block.Properties.copy(Blocks.TALL_GRASS)));
	public static final Supplier<Block> WILD_CARROTS = registerBlock("wild_carrots",
			() -> new WildCropBlock(MobEffects.DIG_SLOWDOWN, 6, Block.Properties.copy(Blocks.TALL_GRASS)));
	public static final Supplier<Block> WILD_POTATOES = registerBlock("wild_potatoes",
			() -> new WildCropBlock(MobEffects.CONFUSION, 8, Block.Properties.copy(Blocks.TALL_GRASS)));
	public static final Supplier<Block> WILD_BEETROOTS = registerBlock("wild_beetroots",
			() -> new WildCropBlock(MobEffects.WATER_BREATHING, 8, Block.Properties.copy(Blocks.TALL_GRASS)));
	public static final Supplier<Block> WILD_RICE = registerBlock("wild_rice",
			() -> new WildRiceBlock(Block.Properties.copy(Blocks.TALL_GRASS)));

	// Crops
	public static final Supplier<Block> CABBAGE_CROP = registerBlock("cabbages",
			() -> new CabbageBlock(Block.Properties.copy(Blocks.WHEAT)));
	public static final Supplier<Block> ONION_CROP = registerBlock("onions",
			() -> new OnionBlock(Block.Properties.copy(Blocks.WHEAT)));
	public static final Supplier<Block> BUDDING_TOMATO_CROP = registerBlock("budding_tomatoes",
			() -> new BuddingTomatoBlock(Block.Properties.copy(Blocks.WHEAT)));
	public static final Supplier<TomatoBlock> TOMATO_CROP = registerBlock("tomatoes",
			() -> new TomatoBlock(Block.Properties.of(ModMaterials.TOMATO_VINE).noCollission().randomTicks().instabreak().sound(SoundType.CROP)));
	public static final Supplier<HangingTomatoBlock> TOMATO_CROP_ON_ROPE = registerBlock("tomatoes_on_rope",
			() -> new HangingTomatoBlock(Block.Properties.copy(ModBlocks.TOMATO_CROP.get())));
	public static final Supplier<Block> RICE_CROP = registerBlock("rice",
			() -> new RiceBlock(Block.Properties.copy(Blocks.WHEAT).strength(0.2F)));
	public static final Supplier<Block> RICE_CROP_PANICLES = registerBlock("rice_panicles",
			() -> new RicePaniclesBlock(Block.Properties.copy(Blocks.WHEAT)));

	// Feasts
	public static final Supplier<Block> ROAST_CHICKEN_BLOCK = registerBlock("roast_chicken_block",
			() -> new RotatedFeastBlock(feastProperties(), "roast_chicken", true, BlockShapes.ROAST_CHICKEN_SHAPES, BlockShapes.TRAY_SHAPE));
	public static final Supplier<Block> STUFFED_PUMPKIN_BLOCK = registerBlock("stuffed_pumpkin_block",
			() -> new FeastBlock(feastProperties(), "stuffed_pumpkin", false, true));
	public static final Supplier<Block> HONEY_GLAZED_HAM_BLOCK = registerBlock("honey_glazed_ham_block",
			() -> new RotatedFeastBlock(feastProperties(), "honey_glazed_ham", true, BlockShapes.HONEY_GLAZED_HAM_SHAPES, BlockShapes.TRAY_SHAPE));
	public static final Supplier<Block> SHEPHERDS_PIE_BLOCK = registerBlock("shepherds_pie_block",
			() -> new RotatedFeastBlock(feastProperties(), "shepherds_pie", true, BlockShapes.SHEPHERDS_PIE_SHAPES, BlockShapes.TRAY_SHAPE));
	public static final Supplier<Block> GLEAMING_SALAD_BLOCK = registerBlock("gleaming_salad_block",
			() -> new GleamingSaladBlock(feastProperties().lightLevel(glowingFeastBlockEmission()), "gleaming_salad", true));
	public static final Supplier<Block> RICE_ROLL_MEDLEY_BLOCK = registerBlock("rice_roll_medley_block",
			() -> new RiceRollMedleyBlock(feastProperties()));

	public static void touch() {

	}
}
