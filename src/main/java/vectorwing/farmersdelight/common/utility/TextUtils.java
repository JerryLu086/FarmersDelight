package vectorwing.farmersdelight.common.utility;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import com.mojang.datafixers.util.Pair;
import vectorwing.farmersdelight.FarmersDelight;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Map;

/**
 * Util for obtaining and formatting ITextComponents for use across the mod.
 */
public class TextUtils {
	public static final MutableComponent PLACEABLE = tooltip("placeable").withStyle(ChatFormatting.DARK_GRAY).withStyle(ChatFormatting.ITALIC);
	public static final MutableComponent PLACEABLE_SNEAKING = tooltip("placeable_sneaking").withStyle(ChatFormatting.DARK_GRAY).withStyle(ChatFormatting.ITALIC);
	public static final MutableComponent DEBUG_ITEM = tooltip("debug_item").withStyle(ChatFormatting.RED);

	/**
	 * Syntactic sugar for custom translation keys. Always prefixed with the mod's ID in lang files (e.g. farmersdelight.your.key.here).
	 */
	public static MutableComponent getTranslation(String key, Object... args) {
		return new TranslatableComponent(FarmersDelight.MOD_ID + "." + key, args);
	}

	/**
	 * Gets text from a translation key, where "type" prefixes Farmer's Delight's mod ID.
	 * Example: "type.farmersdelight.key".
	 *
	 * @param translationType The type of lang being read, added as a prefix
	 * @param translationKey  The key itself, added as a suffix after the mod ID
	 * @param args            Additional values to be keyed into the text, through markers such as %s
	 */
	public static MutableComponent getTextWithType(String translationType, String translationKey, Object... args) {
		return new TranslatableComponent(translationType + "." + FarmersDelight.MOD_ID + "." + translationKey, args);
	}

	public static MutableComponent block(String key, Object... args) {
		return getTextWithType("block", key, args);
	}

	public static MutableComponent item(String key, Object... args) {
		return getTextWithType("item", key, args);
	}

	public static MutableComponent advancement(String key, Object... args) {
		return getTextWithType("advancements", key, args);
	}

	public static MutableComponent container(String key, Object... args) {
		return getTextWithType("container", key, args);
	}

	public static MutableComponent JEI(String key, Object... args) {
		return getTextWithType("jei", key, args);
	}

	public static MutableComponent tooltip(String key, Object... args) {
		return getTextWithType("tooltip", key, args);
	}

	public static String subtitleKey(String key, Object... args) {
		return getTextWithType("subtitles", key, args).getString();
	}

	/**
	 * An alternate version of PotionUtils.addPotionTooltip, that obtains the item's food property potion effects instead.
	 */
	public static void addFoodEffectTooltip(ItemStack stack, List<Component> tooltip, float durationFactor) {
		FoodProperties foodStats = stack.getItem().getFoodProperties();
		if (foodStats == null)
			return;

		List<Pair<MobEffectInstance, Float>> effectList = foodStats.getEffects();
		List<Pair<Attribute, AttributeModifier>> attributeList = Lists.newArrayList();
		MutableComponent mutableComponent;

		if (!effectList.isEmpty()) {
			for (var pair : effectList) {
				MobEffectInstance instance = pair.getFirst();
				mutableComponent = new TranslatableComponent(instance.getDescriptionId());
				MobEffect effect = instance.getEffect();
				Map<Attribute, AttributeModifier> attributeMap = effect.getAttributeModifiers();
				if (!attributeMap.isEmpty()) {
					for (Map.Entry<Attribute, AttributeModifier> entry : attributeMap.entrySet()) {
						AttributeModifier rawModifier = entry.getValue();
						AttributeModifier modifier = new AttributeModifier(rawModifier.getName(), effect.getAttributeModifierValue(instance.getAmplifier(), rawModifier), rawModifier.getOperation());
						attributeList.add(new Pair<>(entry.getKey(), modifier));
					}
				}

				if (instance.getAmplifier() > 0) {
					mutableComponent = new TranslatableComponent("potion.withAmplifier", mutableComponent, new TranslatableComponent("potion.potency." + instance.getAmplifier()));
				}

				if (instance.getDuration() > 20) {
					mutableComponent = new TranslatableComponent("potion.withDuration", mutableComponent, MobEffectUtil.formatDuration(instance, durationFactor));
				}

				tooltip.add(mutableComponent.withStyle(effect.getCategory().getTooltipFormatting()));
			}
		}

		if (!attributeList.isEmpty()) {
			tooltip.add(TextComponent.EMPTY);
			tooltip.add(new TranslatableComponent("potion.whenDrank").withStyle(ChatFormatting.DARK_PURPLE));

			for (Pair<Attribute, AttributeModifier> pair : attributeList) {
				AttributeModifier mod = pair.getSecond();
				double amount = mod.getAmount();
				double formattedAmount;
				if (mod.getOperation() != AttributeModifier.Operation.MULTIPLY_BASE && mod.getOperation() != AttributeModifier.Operation.MULTIPLY_TOTAL) {
					formattedAmount = mod.getAmount();
				} else {
					formattedAmount = mod.getAmount() * 100.0;
				}

				if (amount > 0.0) {
					tooltip.add(new TranslatableComponent("attribute.modifier.plus." + mod.getOperation().toValue(), ItemStack.ATTRIBUTE_MODIFIER_FORMAT.format(formattedAmount), new TranslatableComponent(pair.getFirst().getDescriptionId())).withStyle(ChatFormatting.BLUE));
				} else if (amount < 0.0) {
					formattedAmount *= -1.0;
					tooltip.add((new TranslatableComponent("attribute.modifier.take." + mod.getOperation().toValue(), ItemStack.ATTRIBUTE_MODIFIER_FORMAT.format(formattedAmount), new TranslatableComponent(pair.getFirst().getDescriptionId()))).withStyle(ChatFormatting.RED));
				}
			}
		}
	}
}
