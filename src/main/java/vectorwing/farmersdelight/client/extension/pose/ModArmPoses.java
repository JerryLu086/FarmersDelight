package vectorwing.farmersdelight.client.extension.pose;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import vectorwing.farmersdelight.common.item.HandCookedItem;
import vectorwing.farmersdelight.common.item.SkilletItem;

public class ModArmPoses {

	public static class HandCookedArmPose {

		public static void applyTransform(HumanoidModel<?> model, LivingEntity entity, HumanoidArm arm) {
			ItemStack stack = entity.getUseItem();
			if (!(stack.getItem() instanceof HandCookedItem))
				return;

			CompoundTag tag = stack.getOrCreateTag();
			if (!tag.contains(HandCookedItem.COOKING_TIME_LENGTH))
				return;

			ModelPart part = arm == HumanoidArm.LEFT ? model.leftArm : model.rightArm;
			part.xRot = part.xRot * 0.5F - (float) (Math.PI / 4);
		}
	}

	public static class SkilletArmPose {

		public static void applyTransform(HumanoidModel<?> model, LivingEntity entity, HumanoidArm arm) {
			ItemStack stack = entity.getUseItem();
			if (!(stack.getItem() instanceof SkilletItem))
				return;

			float angle = -60;
			ModelPart part = arm == HumanoidArm.LEFT ? model.leftArm : model.rightArm;
			CompoundTag tag = stack.getOrCreateTag();
			if (tag.contains(SkilletItem.SKILLET_FLIP_TIMESTAMP)) {
				long time = tag.getLong(SkilletItem.SKILLET_FLIP_TIMESTAMP);
				float partialTicks = Minecraft.getInstance().getFrameTime();
				float animation = Mth.clamp(((entity.level.getGameTime() - time) + partialTicks) / SkilletItem.FLIP_TIME, 0, 1);

				angle += (Mth.cos(Mth.TWO_PI * ((8 * animation - 1) / 6)) - 0.5F) * 15;
			}
			part.xRot = angle * (float) (Math.PI / 180.0);
		}
	}
}
