package vectorwing.farmersdelight.common.mixin;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowlFoodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.Configuration;

@Mixin(BowlFoodItem.class)
public abstract class BowlFoodItemMixin extends Item {
    
	public BowlFoodItemMixin(Properties properties) {
		super(properties);
	}

	@Inject(method = "finishUsingItem", at = @At(value = "HEAD"), cancellable = true)
	private void fd$onFinishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity, CallbackInfoReturnable<ItemStack> cir) {
		if (Configuration.ENABLE_STACKABLE_SOUP_ITEMS.get()) {
			ItemStack container = stack.getItem().getRecipeRemainder(stack);
			if (container.isEmpty())
				container = new ItemStack(Items.BOWL);

			if (stack.isEdible()) {
				super.finishUsingItem(stack, level, livingEntity);
			} else {
				if (livingEntity instanceof Player player) {
					if (player instanceof ServerPlayer serverPlayer) {
						CriteriaTriggers.CONSUME_ITEM.trigger(serverPlayer, stack);
					}
					player.awardStat(Stats.ITEM_USED.get(this));
					if (!player.getAbilities().instabuild) {
						stack.shrink(1);
					}
				}
			}

			if (stack.isEmpty()) {
				cir.setReturnValue(container);
			} else {
				if (livingEntity instanceof Player player && !player.getAbilities().instabuild) {
					if (!player.getInventory().add(container)) {
						player.drop(container, false);
					}
				}
				cir.setReturnValue(stack);
			}
		}
	}
}