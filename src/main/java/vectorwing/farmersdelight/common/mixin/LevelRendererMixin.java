package vectorwing.farmersdelight.common.mixin;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.block.AbstractStoveBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {
	@ModifyExpressionValue(
		method = "tickRain",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/CampfireBlock;isLitCampfire(Lnet/minecraft/world/level/block/state/BlockState;)Z"))
	private boolean fd$addSmokeToLitCampfire(boolean original, @Local BlockState state) {
		return original || AbstractStoveBlock.isLitStove(state);
	}
}
