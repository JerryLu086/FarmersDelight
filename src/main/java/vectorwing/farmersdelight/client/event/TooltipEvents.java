package vectorwing.farmersdelight.client.event;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.List;

public class TooltipEvents {

	public static void addTooltipToVanillaSoups(ItemStack stack, TooltipFlag context, List<Component> lines) {
		Item food = stack.getItem();

		if (food.equals(Items.PUMPKIN_PIE)) {
			lines.add(Configuration.ENABLE_PUMPKIN_PIE_SNEAK_TO_PLACE.get() ? TextUtils.PLACEABLE_SNEAKING : TextUtils.PLACEABLE);
		}

		if (!Configuration.ENABLE_VANILLA_SOUP_EXTRA_EFFECTS.get() || !Configuration.ENABLE_FOOD_EFFECT_TOOLTIP.get()) {
			return;
		}

		FoodProperties soupEffects = FoodValues.VANILLA_SOUP_EFFECTS.get(food);

		if (soupEffects != null) {
			for (var effect : soupEffects.getEffects()) {
				var instance = effect.getFirst();
				MutableComponent effectText = new TranslatableComponent(instance.getDescriptionId());
				if (instance.getDuration() > 20)
					effectText = new TranslatableComponent("potion.withDuration", effectText, MobEffectUtil.formatDuration(instance, 1));
				lines.add(effectText.withStyle(instance.getEffect().getCategory().getTooltipFormatting()));
			}
		}
	}
}
