package vectorwing.farmersdelight.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.registry.ModDataComponents;
import vectorwing.farmersdelight.common.utility.ClientRenderUtils;
import vectorwing.farmersdelight.common.utility.GameplayUtils;

import java.util.Optional;

/**
 * Item which can be used near a heat source to campfire-cook it over time.
 * <br><br>
 * When used, the item checks if a valid campfire cooking recipe exists; if one does, it will cook the item on the player's hand over 6 seconds by default.
 */
public class HandCookedItem extends Item {

	public HandCookedItem(Properties properties) {
		super(properties);
	}

	public static Optional<CampfireCookingRecipe> getCampfireCookingRecipe(ItemStack stack, Level level) {
		if (stack.isEmpty()) {
			return Optional.empty();
		}
		return level.getRecipeManager().getRecipeFor(RecipeType.CAMPFIRE_COOKING, new SimpleContainer(stack), level);
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		ItemStack skewerStack = player.getItemInHand(hand);
		if (GameplayUtils.isPlayerNearHeatSource(player, level)) {
			Optional<CampfireCookingRecipe> optional = getCampfireCookingRecipe(skewerStack, level);
			if (optional.isPresent()) {
				skewerStack.getOrCreateTag().putInt(ModDataComponents.COOKING_TIME_LENGTH, 120);
				player.startUsingItem(hand);
				return InteractionResultHolder.consume(skewerStack);
			}
		}
		return super.use(level, player, hand);
	}

	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
		if (entity instanceof Player player && !player.getUseItem().equals(stack))
			stack.getOrCreateTag().remove(ModDataComponents.COOKING_TIME_LENGTH);
	}

	@Override
	public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
		stack.getOrCreateTag().remove(ModDataComponents.COOKING_TIME_LENGTH);
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		var tag = stack.getOrCreateTag();
		if (!tag.contains(ModDataComponents.COOKING_TIME_LENGTH)) {
			return super.finishUsingItem(stack, level, entity);
		}
		if (entity instanceof Player player) {
			Optional<CampfireCookingRecipe> optional = getCampfireCookingRecipe(stack, level);
			optional.ifPresent((recipe) -> {
				ItemStack resultStack = recipe.assemble(new SimpleContainer(stack));
				if (!player.getInventory().add(resultStack)) {
					player.drop(resultStack, false);
				}
				stack.shrink(1);
				if (player instanceof ServerPlayer) {
					CriteriaTriggers.USING_ITEM.trigger((ServerPlayer) player, stack);
				}
			});
			tag.remove(ModDataComponents.COOKING_TIME_LENGTH);
		}
		return stack;
	}

	@Override
	public int getUseDuration(ItemStack stack) {
		var tag = stack.getOrCreateTag();
		return tag.contains(ModDataComponents.COOKING_TIME_LENGTH)
			? tag.getInt(ModDataComponents.COOKING_TIME_LENGTH) : super.getUseDuration(stack);
	}

	@Override
	public UseAnim getUseAnimation(ItemStack stack) {
		return stack.getOrCreateTag().contains(ModDataComponents.COOKING_TIME_LENGTH) ? UseAnim.NONE : super.getUseAnimation(stack);
	}

	@Override
	public int getBarWidth(ItemStack stack) {
		if (stack.getOrCreateTag().contains(ModDataComponents.COOKING_TIME_LENGTH)) {
			return Math.round(13.0F - (float) ClientRenderUtils.getClientPlayerHack().getUseItemRemainingTicks() * 13.0F / (float) this.getUseDuration(stack));
		} else {
			return super.getBarWidth(stack);
		}
	}

	@Override
	public int getBarColor(ItemStack stack) {
		if (stack.getOrCreateTag().contains(ModDataComponents.COOKING_TIME_LENGTH)) {
			return 0xFF8B4F;
		} else return super.getBarColor(stack);
	}

	@Override
	public boolean isBarVisible(ItemStack stack) {
		return super.isBarVisible(stack) || stack.getOrCreateTag().contains(ModDataComponents.COOKING_TIME_LENGTH);
	}
}
