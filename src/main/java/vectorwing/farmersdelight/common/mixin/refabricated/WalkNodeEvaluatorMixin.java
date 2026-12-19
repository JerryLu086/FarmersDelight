package vectorwing.farmersdelight.common.mixin.refabricated;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.block.AbstractStoveBlock;

@Mixin(WalkNodeEvaluator.class)
public abstract class WalkNodeEvaluatorMixin {
	@ModifyReturnValue(method = "isBurningBlock", at = @At("TAIL"))
	private static boolean fd$checkStove(boolean original, BlockState state) {
		return original || AbstractStoveBlock.isLitStove(state);
	}
}
