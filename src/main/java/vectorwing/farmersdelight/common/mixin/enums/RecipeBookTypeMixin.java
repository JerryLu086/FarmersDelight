package vectorwing.farmersdelight.common.mixin.enums;

import net.minecraft.world.inventory.RecipeBookType;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(RecipeBookType.class)
public enum RecipeBookTypeMixin {

	FD_COOKING,

	;

}
