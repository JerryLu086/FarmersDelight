package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.ItemInHandRenderer.HandRenderSelection;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import com.mojang.blaze3d.vertex.PoseStack;
import vectorwing.farmersdelight.client.extension.HandCookedItemClientExtension;
import vectorwing.farmersdelight.common.item.HandCookedItem;
import vectorwing.farmersdelight.common.item.SkilletItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {

	@Inject(method = "evaluateWhichHandsToRender", at = @At("HEAD"), cancellable = true)
	private static void fd$onlyRenderSkillet(LocalPlayer player, CallbackInfoReturnable<HandRenderSelection> cir) {
		if (player.isUsingItem()) {
			ItemStack stack = player.getUseItem();
			if (stack.getItem() instanceof SkilletItem) {
				cir.setReturnValue(HandRenderSelection.onlyForHand(player.getUsedItemHand()));
			}
		}
	}

	@WrapOperation(
		method = "renderArmWithItem",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V",
			ordinal = 2))
	private static void fd$setupHandCookedFirstPersonAnim(ItemInHandRenderer instance,
														  PoseStack poseStack,
														  HumanoidArm hand,
														  float equippedProg,
														  Operation<Void> original,
														  AbstractClientPlayer player,
														  float partialTicks,
														  float pitch,
														  InteractionHand hand2,
														  float swingProgress,
														  ItemStack stack,
														  float equippedProgress,
														  PoseStack poseStack2,
														  MultiBufferSource buffer,
														  int combinedLight,
														  @Local HumanoidArm arm) {
		if (!(stack.getItem() instanceof HandCookedItem)
				|| !HandCookedItemClientExtension.applyForgeHandTransform(
					poseStack, player, arm, stack, partialTicks, equippedProgress, swingProgress))
			original.call(instance, poseStack, hand, equippedProg);
	}
}
