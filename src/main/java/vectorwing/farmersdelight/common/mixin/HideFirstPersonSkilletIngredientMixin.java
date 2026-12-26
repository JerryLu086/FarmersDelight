package vectorwing.farmersdelight.common.mixin;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.ItemInHandRenderer.HandRenderSelection;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.item.SkilletItem;

@Mixin(ItemInHandRenderer.class)
public abstract class HideFirstPersonSkilletIngredientMixin {
	@Inject(method = "evaluateWhichHandsToRender", at = @At("HEAD"), cancellable = true)
	private static void fd$onlyRenderSkillet(LocalPlayer player, CallbackInfoReturnable<HandRenderSelection> cir) {
		if (player.isUsingItem()) {
			ItemStack stack = player.getUseItem();
			if (stack.getItem() instanceof SkilletItem) {
				cir.setReturnValue(HandRenderSelection.onlyForHand(player.getUsedItemHand()));
			}
		}
	}
}