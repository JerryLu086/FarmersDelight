package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import vectorwing.farmersdelight.client.extension.pose.ModArmPoses;
import vectorwing.farmersdelight.client.extension.pose.ModArmPoses.HandCookedArmPose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// TODO: More universal handling, just another Neo patch at that point I guess.
@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin<T extends LivingEntity> {

	@Inject(method = "poseRightArm", at = @At("TAIL"))
	private void fd$setupSkilletRightArm(T entity, CallbackInfo ci) {
		HumanoidModel<?> model = (HumanoidModel<?>)(Object) this;
		ModArmPoses.SkilletArmPose.applyTransform(model, entity, HumanoidArm.RIGHT);
		HandCookedArmPose.applyTransform(model, entity, HumanoidArm.RIGHT);
	}

	@Inject(method = "poseLeftArm", at = @At("TAIL"))
	private void fd$setupSkilletLeftArm(T entity, CallbackInfo ci) {
		HumanoidModel<?> model = (HumanoidModel<?>)(Object) this;
		ModArmPoses.SkilletArmPose.applyTransform(model, entity, HumanoidArm.LEFT);
		HandCookedArmPose.applyTransform(model, entity, HumanoidArm.LEFT);
	}
}
