package vectorwing.farmersdelight.common.utility;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class RecipeUtils {

	public static Optional<CampfireCookingRecipe> getCampfireCookingRecipe(ItemStack stack, Level level) {
		if (stack.isEmpty()) {
			return Optional.empty();
		}
		return level.getRecipeManager().getRecipeFor(RecipeType.CAMPFIRE_COOKING, new SimpleContainer(stack), level);
	}

	public static void finishCooking(ItemStack ingredientStack, Level level, Player player) {
		ItemStack cookingStack = ingredientStack.copyWithCount(1);
		Optional<CampfireCookingRecipe> cookingRecipe = RecipeUtils.getCampfireCookingRecipe(cookingStack, level);

		cookingRecipe.ifPresent((recipe) -> {
			ItemStack resultStack = recipe.assemble(new SimpleContainer(cookingStack));
			if (!player.getInventory().add(resultStack)) {
				player.drop(resultStack, false);
			}
			ingredientStack.shrink(1);
			if (player instanceof ServerPlayer) {
				CriteriaTriggers.CONSUME_ITEM.trigger((ServerPlayer) player, cookingStack);
			}
		});
	}
}