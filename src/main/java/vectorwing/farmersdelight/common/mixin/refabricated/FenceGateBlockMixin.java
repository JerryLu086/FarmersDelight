package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import vectorwing.farmersdelight.common.block.RopeFenceGateBlock;
import vectorwing.farmersdelight.common.registry.ModSounds;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;

@Mixin(FenceGateBlock.class)
public abstract class FenceGateBlockMixin {
	@Shadow @Final public static BooleanProperty OPEN;

	@WrapOperation(
		method = { "use", "neighborChanged" },
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/Level;levelEvent(Lnet/minecraft/world/entity/player/Player;ILnet/minecraft/core/BlockPos;I)V"))
	private void fd$modifyUseSound(Level instance, Player player, int i, BlockPos pos, int j,
								   Operation<Void> original, @Local(argsOnly = true) BlockState state) {
		if ((FenceGateBlock)(Object) this instanceof RopeFenceGateBlock) {
			instance.playSound(player, pos, state.getValue(OPEN) ? ModSounds.BLOCK_ROPE_FENCE_GATE_OPEN.get() : ModSounds.BLOCK_ROPE_FENCE_GATE_CLOSE.get(),
				SoundSource.BLOCKS, 1.0F, instance.random.nextFloat() * 0.1F + 0.9F);
		} else {
			original.call(instance, player, i, pos, j);
		}
	}
}
