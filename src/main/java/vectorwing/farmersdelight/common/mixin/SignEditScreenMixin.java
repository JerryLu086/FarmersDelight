package vectorwing.farmersdelight.common.mixin;

import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.client.resources.model.Material;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.properties.WoodType;
import vectorwing.farmersdelight.common.block.state.CanvasSign;
import vectorwing.farmersdelight.common.registry.ModAtlases;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

@Mixin(SignEditScreen.class)
public abstract class SignEditScreenMixin {
	@Shadow @Final private SignBlockEntity sign;

	@WrapOperation(
		method = "render",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/Sheets;getSignMaterial(Lnet/minecraft/world/level/block/state/properties/WoodType;)Lnet/minecraft/client/resources/model/Material;"))
	private Material useCanvasSignMaterials(WoodType woodType, Operation<Material> original) {
		Block block = sign.getBlockState().getBlock();
		if (block instanceof CanvasSign canvasSign)
			return ModAtlases.getCanvasSignMaterial(canvasSign.getBackgroundColor());
		return original.call(woodType);
	}
}
