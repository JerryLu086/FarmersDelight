package vectorwing.farmersdelight.common.registry;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.enchantment.ConditionalEffect;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import vectorwing.farmersdelight.common.item.component.ItemStackWrapper;

import java.util.List;
import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegUtils.regComponent;
import static vectorwing.farmersdelight.lib.RegUtils.regEnchComponent;

// TODO: Back to pre-component naming scheme.
public class ModDataComponents {
	// Cooking Pot
	public static final String MEAL = regComponent(
			"meal", builder -> builder.persistent(ItemStackWrapper.CODEC).networkSynchronized(ItemStackWrapper.STREAM_CODEC).cacheEncoding()
	);
	public static final String CONTAINER = regComponent(
			"container", builder -> builder.persistent(ItemStackWrapper.CODEC).networkSynchronized(ItemStackWrapper.STREAM_CODEC).cacheEncoding()
	);

	// Skillet
	public static final String COOKING_TIME_LENGTH = "cooking_time_length";
	public static final String SKILLET_INGREDIENT = "skillet_ingredient";
	public static final String SKILLET_FLIP_TIMESTAMP = "skillet_flip_timestamp";

	public static final String SKILLET_FLIPPED = "skillet_flipped";

	// Enchantment Effects
	public static final String BACKSTABBING = regEnchComponent(
			"backstabbing", builder -> builder.persistent(
					ConditionalEffect.codec(EnchantmentValueEffect.CODEC, LootContextParamSets.ENCHANTED_DAMAGE).listOf()
			));

	public static void touch() {

	}
}
