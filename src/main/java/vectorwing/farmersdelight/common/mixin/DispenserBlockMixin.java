package vectorwing.farmersdelight.common.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockSourceImpl;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.block.entity.dispenser.CuttingBoardDispenseBehavior;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.llamalad7.mixinextras.sugar.Local;

@Mixin(DispenserBlock.class)
public abstract class DispenserBlockMixin {
	@Inject(
		method = "dispenseFrom",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/DispenserBlock;getDispenseMethod(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/core/dispenser/DispenseItemBehavior;"),
		cancellable = true)
	public void fd$dispenseCuttingBoard(ServerLevel level, BlockPos pos, CallbackInfo ci,
												 @Local BlockSourceImpl source, @Local DispenserBlockEntity dispenser,
												 @Local int i, @Local ItemStack stack) {
		BlockState facingState = level.getBlockState(pos.relative(dispenser.getBlockState().getValue(DispenserBlock.FACING)));
		if (Configuration.ENABLE_DISPENSER_TOOLS_CUTTING_BOARD.get() && facingState.is(ModBlocks.CUTTING_BOARD.get())) {
			dispenser.setItem(i, CuttingBoardDispenseBehavior.INSTANCE.dispense(source, stack));
			ci.cancel();
		}
	}
}
