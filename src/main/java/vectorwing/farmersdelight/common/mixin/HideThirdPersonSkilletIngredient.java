package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.item.SkilletItem;

@Mixin(ItemInHandLayer.class)
public abstract class HideThirdPersonSkilletIngredient {

	@WrapOperation(
		method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/LivingEntity;getOffhandItem()Lnet/minecraft/world/item/ItemStack;"))
	private ItemStack fd$modifyOffhand(LivingEntity instance, Operation<ItemStack> original) {
		return instance.getUseItem().getItem() instanceof SkilletItem
			&& instance.getUsedItemHand() != InteractionHand.OFF_HAND
			? ItemStack.EMPTY : original.call(instance);
	}

	@WrapOperation(
		method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/LivingEntity;getMainHandItem()Lnet/minecraft/world/item/ItemStack;"))
	private ItemStack fd$modifyMainHand(LivingEntity instance, Operation<ItemStack> original) {
		return instance.getUseItem().getItem() instanceof SkilletItem
			&& instance.getUsedItemHand() != InteractionHand.MAIN_HAND
			? ItemStack.EMPTY : original.call(instance);
	}
}
