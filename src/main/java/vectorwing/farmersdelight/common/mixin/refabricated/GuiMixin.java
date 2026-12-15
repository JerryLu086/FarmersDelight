package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiComponent;
import com.mojang.blaze3d.vertex.PoseStack;
import vectorwing.farmersdelight.client.gui.NourishmentOverlay;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;

@Mixin(value = Gui.class, priority = 999) // Before AppleSkin
public abstract class GuiMixin extends GuiComponent {
	@Shadow @Final private Minecraft minecraft;

	@Definition(
		id = "t",
		local = @Local(
			type = int.class,
			ordinal = 10))
	@Expression("t = t + (-10)")
	@Inject(method = "renderPlayerHealth", at = @At("MIXINEXTRAS:EXPRESSION"))
	private void fd$renderNourishment(CallbackInfo ci, @Local PoseStack pose) {
		NourishmentOverlay.render(this, pose, minecraft, minecraft.player);
    }
}
