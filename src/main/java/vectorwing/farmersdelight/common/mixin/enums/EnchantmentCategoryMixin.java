package vectorwing.farmersdelight.common.mixin.enums;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import vectorwing.farmersdelight.common.item.KnifeItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EnchantmentCategory.class)
public enum EnchantmentCategoryMixin {

	FD_KNIFE {
		public boolean canEnchant(Item item) {
			return item instanceof KnifeItem;
		}
	},

	;

	@Shadow
	public abstract boolean canEnchant(Item item);
}
