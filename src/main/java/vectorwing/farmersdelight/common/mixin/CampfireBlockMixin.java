package vectorwing.farmersdelight.common.mixin;

import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.tags.ModBlockTags;

// TODO: Maybe make this a library tag? Or is it not ethical?
@Mixin(CampfireBlock.class)
public abstract class CampfireBlockMixin {
	@Inject(at = @At("HEAD"), method = "isSmokeSource", cancellable = true)
	public void fd$checkCustomSources(BlockState state, CallbackInfoReturnable<Boolean> cir) {
		if (state.is(ModBlockTags.CAMPFIRE_SIGNAL_SMOKE)) {
			cir.setReturnValue(true);
		}
	}
}