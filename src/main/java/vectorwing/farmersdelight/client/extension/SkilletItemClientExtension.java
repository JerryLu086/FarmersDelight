package vectorwing.farmersdelight.client.extension;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.HumanoidModel.ArmPose;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import vectorwing.farmersdelight.common.item.SkilletItem;

import org.jetbrains.annotations.Nullable;

public class SkilletItemClientExtension {
	public static @Nullable HumanoidModel.ArmPose getArmPose(LivingEntity living, InteractionHand hand, ItemStack stack) {
		return stack.getOrCreateTag().contains(SkilletItem.SKILLET_FLIP_TIMESTAMP) ? ArmPose.FD_SKILLET_FLIP : null;
	}
}
