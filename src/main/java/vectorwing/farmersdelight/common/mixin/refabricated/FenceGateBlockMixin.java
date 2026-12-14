package vectorwing.farmersdelight.common.mixin.refabricated;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.FenceGateBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.block.RopeFenceGateBlock;
import vectorwing.farmersdelight.common.registry.ModSounds;

// FIXME
@Mixin(FenceGateBlock.class)
public abstract class FenceGateBlockMixin {

	@ModifyExpressionValue(method = "useWithoutItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/properties/WoodType;fenceGateOpen()Lnet/minecraft/sounds/SoundEvent;"))
	private SoundEvent fd$modifyUseWithoutItemOpenSound(SoundEvent original) {
		if ((FenceGateBlock) (Object) this instanceof RopeFenceGateBlock) {
			return ModSounds.BLOCK_ROPE_FENCE_GATE_OPEN.get();
		}
		return original;
	}

	@ModifyExpressionValue(
		method = "useWithoutItem",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/properties/WoodType;fenceGateClose()Lnet/minecraft/sounds/SoundEvent;"))
	private SoundEvent fd$modifyUseWithoutItemCloseSound(SoundEvent original) {
		if ((FenceGateBlock) (Object) this instanceof RopeFenceGateBlock) {
			return ModSounds.BLOCK_ROPE_FENCE_GATE_CLOSE.get();
		}
		return original;
	}

	@ModifyExpressionValue(
		method = "useWithoutItem",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/properties/WoodType;fenceGateClose()Lnet/minecraft/sounds/SoundEvent;"))
	private SoundEvent fd$modifyOnExplosionHitCloseSound(SoundEvent original) {
		if ((FenceGateBlock) (Object) this instanceof RopeFenceGateBlock) {
			return ModSounds.BLOCK_ROPE_FENCE_GATE_CLOSE.get();
		}
		return original;
	}

	@ModifyExpressionValue(
		method = "neighborChanged",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/properties/WoodType;fenceGateOpen()Lnet/minecraft/sounds/SoundEvent;"))
	private SoundEvent fd$modifyNeighborChangedOpenSound(SoundEvent original) {
		if ((FenceGateBlock) (Object) this instanceof RopeFenceGateBlock) {
			return ModSounds.BLOCK_ROPE_FENCE_GATE_OPEN.get();
		}
		return original;
	}

	@ModifyExpressionValue(method = "neighborChanged", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/properties/WoodType;fenceGateClose()Lnet/minecraft/sounds/SoundEvent;"))
	private SoundEvent fd$modifyNeighborChangedCloseSound(SoundEvent original) {
		if ((FenceGateBlock) (Object) this instanceof RopeFenceGateBlock) {
			return ModSounds.BLOCK_ROPE_FENCE_GATE_CLOSE.get();
		}
		return original;
	}
}
