package vectorwing.farmersdelight.common.block.entity.dispenser;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.block.CuttingBoardBlock;
import vectorwing.farmersdelight.common.block.entity.CuttingBoardBlockEntity;

/**
 * Uses the given item as a tool when facing a Cutting Board.
 */
public class CuttingBoardDispenseBehavior {

	public static boolean dispense(BlockSource source, ItemStack stack) {

		Level level = source.getLevel();
		Direction facing = source.getBlockState().getValue(DispenserBlock.FACING);
		BlockPos sourcePos = source.getPos();
		BlockPos pos = sourcePos.relative(facing);

		if (!Configuration.ENABLE_DISPENSER_TOOLS_CUTTING_BOARD.get())
			return false;

		if (!(level.getBlockState(pos).getBlock() instanceof CuttingBoardBlock
			&& level.getBlockEntity(pos) instanceof CuttingBoardBlockEntity cuttingBoard))
			return false;

		boolean result = !cuttingBoard.isEmpty() && cuttingBoard.processStoredItemUsingTool(stack, null);
		level.levelEvent(result ? 1000 : 1001, sourcePos, 0);
		level.levelEvent(2000, sourcePos, facing.get3DDataValue());

		return true;
	}
}
