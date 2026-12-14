package vectorwing.farmersdelight.common.mixin;

import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.llamalad7.mixinextras.sugar.Local;

@Mixin(FenceBlock.class)
public abstract class FenceBlockMixin {
	@Inject(method = { "isSameFence", "connectsTo" }, at = @At("HEAD"), cancellable = true)
	public void fd$denyConnectionToRopeFence(CallbackInfoReturnable<Boolean> cir, @Local BlockState state) {
		if (state.is(ModBlocks.ROPE_FENCE.get()))
			cir.setReturnValue(false);
	}
}
