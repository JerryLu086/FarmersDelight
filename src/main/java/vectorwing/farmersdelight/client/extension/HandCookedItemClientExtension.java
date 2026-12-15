package vectorwing.farmersdelight.client.extension;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.HumanoidModel.ArmPose;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import vectorwing.farmersdelight.common.registry.ModDataComponents;

import org.jetbrains.annotations.Nullable;

public class HandCookedItemClientExtension {
	public static boolean applyForgeHandTransform(PoseStack poseStack, AbstractClientPlayer player, HumanoidArm arm, ItemStack itemInHand, float partialTick, float equipProcess, float swingProcess) {
		ItemInHandRenderer itemInHandRenderer = Minecraft.getInstance().gameRenderer.itemInHandRenderer;
		HumanoidArm usingArm = player.getUsedItemHand() == InteractionHand.MAIN_HAND
			? player.getMainArm()
			: player.getMainArm().getOpposite();
		if (player.isUsingItem() && player.getUseItemRemainingTicks() > 0 && usingArm == arm && itemInHand.getUseAnimation() == UseAnim.NONE) {
			itemInHandRenderer.applyItemArmTransform(poseStack, arm, equipProcess);
			poseStack.mulPose(Vector3f.XN.rotationDegrees(75));
			return true;
		}

		return false;
	}

	public static @Nullable HumanoidModel.ArmPose getArmPose(LivingEntity living, InteractionHand hand, ItemStack stack) {
		return stack.getTagElement(ModDataComponents.COOKING_TIME_LENGTH) != null ? ArmPose.FD_HAND_COOKING : null;
	}
}
