package vectorwing.farmersdelight.common.mixin.enums;

import net.minecraft.client.model.HumanoidModel.ArmPose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ArmPose.class)
public enum ArmPoseMixin {

	FD_SKILLET_FLIP(false),
	FD_HAND_COOKING(false),

	;

	@Shadow
	ArmPoseMixin(boolean twoHanded) {}
}
