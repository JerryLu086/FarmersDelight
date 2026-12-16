package vectorwing.farmersdelight.common.registry;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import vectorwing.farmersdelight.common.item.enchantment.BackstabbingEnchantment;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModEnchantments {

	public static final Supplier<Enchantment> BACKSTABBING = registerEnchantment("backstabbing",
			() -> new BackstabbingEnchantment(Enchantment.Rarity.UNCOMMON, EnchantmentCategory.FD_KNIFE, EquipmentSlot.MAINHAND));

	public static void touch() {

	}
}