package vectorwing.farmersdelight.client.extension;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.HumanoidModel.ArmPose;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import vectorwing.farmersdelight.common.registry.ModDataComponents;

import org.jetbrains.annotations.Nullable;

public class SkilletItemClientExtension {
	public static @Nullable HumanoidModel.ArmPose getArmPose(LivingEntity living, InteractionHand hand, ItemStack stack) {
		return stack.getTagElement(ModDataComponents.SKILLET_FLIP_TIMESTAMP) != null ? ArmPose.FD_SKILLET_FLIP : null;
	}
}
