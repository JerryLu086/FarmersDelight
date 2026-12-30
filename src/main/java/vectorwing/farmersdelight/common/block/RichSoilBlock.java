package vectorwing.farmersdelight.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.fabricmc.fabric.api.registry.TillableBlockRegistry;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.datamap.MushroomColony;
import vectorwing.farmersdelight.common.networking.packets.RichSoilBoostParticlesPacket;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModDataMaps;
import vectorwing.farmersdelight.common.tags.ModBlockTags;

import java.util.Random;

public class RichSoilBlock extends Block {
	public RichSoilBlock(Properties properties) {
		super(properties);
	}


    public static void init() {
        TillableBlockRegistry.register(ModBlocks.RICH_SOIL.get(), HoeItem::onlyIfAirAbove, HoeItem.changeIntoState(ModBlocks.RICH_SOIL_FARMLAND.get().defaultBlockState()));
    }

	@Override
	public void randomTick(BlockState state, ServerLevel level, BlockPos pos, Random random) {
		BlockPos abovePos = pos.above();
		BlockState aboveState = level.getBlockState(abovePos);

		if (convertMushroomToColony(aboveState, abovePos, level)) {
			return;
		}

		tryBoostingPlantsAboveAndBelow(level, pos, random);
	}

	public static void tryBoostingPlantsAboveAndBelow(ServerLevel level, BlockPos pos, Random random) {
		if (Configuration.RICH_SOIL_BOOST_CHANCE.get() == 0.0 || random.nextFloat() > Configuration.RICH_SOIL_BOOST_CHANCE.get()) {
			return;
		}

		BlockPos abovePos = pos.above();
		BlockState aboveState = level.getBlockState(abovePos);
		if (!aboveState.is(ModBlockTags.PLANTED_FROM_BELOW) && boostPlant(aboveState, abovePos, level)) {
			return;
		}

		BlockPos belowPos = pos.below();
		BlockState belowState = level.getBlockState(belowPos);
		if (belowState.is(ModBlockTags.PLANTED_FROM_BELOW)) {
			boostPlant(belowState, belowPos, level);
		}
	}

	public static boolean boostPlant(BlockState plantState, BlockPos plantPos, ServerLevel level) {
		if (plantState.is(ModBlockTags.UNAFFECTED_BY_RICH_SOIL)) {
			return false;
		}
		if (plantState.getBlock() instanceof BonemealableBlock growable) {
			if (growable.isValidBonemealTarget(level, plantPos, plantState, false)) {
				growable.performBonemeal(level, level.random, plantPos, plantState);
				new RichSoilBoostParticlesPacket(plantPos).send(
					level.getChunkSource().chunkMap.getPlayers(level.getChunkAt(plantPos).getPos(), false));
				return true;
			}
		}
		return false;
	}

	// FIXME
	// Bummer, why the hell is getData always returning an object rather than the type it should be?
	// Something to do with Interface Injection?
	public boolean convertMushroomToColony(BlockState targetState, BlockPos targetPos, ServerLevel level) {
		MushroomColony mushroomColony = (MushroomColony) targetState.getBlock().builtInRegistryHolder().getData(ModDataMaps.MUSHROOM_COLONIES);
		if (mushroomColony != null) {
			level.setBlockAndUpdate(targetPos, mushroomColony.colonyBlock().defaultBlockState());
			return true;
		}

		return false;
	}
}
