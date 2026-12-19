package vectorwing.farmersdelight.common.mixin;

import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.tags.ModBlockTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;

// TODO: Maybe make this a library tag? Or is it not ethical?
@Mixin(CampfireBlock.class)
public abstract class CampfireBlockMixin {
	@ModifyReturnValue(method = "isSmokeSource", at = @At("TAIL"))
	public boolean fd$checkCustomSources(boolean original, BlockState state) {
		return original || state.is(ModBlockTags.CAMPFIRE_SIGNAL_SMOKE);
	}
}