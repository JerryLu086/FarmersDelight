package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.RecipeBookCategories;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.world.item.crafting.Recipe;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.crafting.CookingPotRecipe;
import vectorwing.farmersdelight.lib.client.FDRecipeCategories;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.llamalad7.mixinextras.sugar.Local;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Mixin(ClientRecipeBook.class)
public abstract class ClientRecipeBookMixin {

    @Inject(
		method = "setupCollections",
		at = @At(
			value = "INVOKE",
			target = "Lcom/google/common/collect/ImmutableMap;copyOf(Ljava/util/Map;)Lcom/google/common/collect/ImmutableMap;"))
    private void fd$setupAggregateCategories(Iterable<Recipe<?>> recipes, CallbackInfo ci, @Local(ordinal = 1) Map<RecipeBookCategories, List<RecipeCollection>> aggregateCategories) {
        aggregateCategories.put(FDRecipeCategories.COOKING_SEARCH,
			Stream.of(FDRecipeCategories.COOKING_MEALS, FDRecipeCategories.COOKING_DRINKS, FDRecipeCategories.COOKING_MISC)
                .flatMap(categories -> aggregateCategories.getOrDefault(categories, List.of()).stream())
                .toList()
        );
    }

    @Inject(
		method = "getCategory",
		at = @At(
			value = "INVOKE",
			target = "Lcom/mojang/logging/LogUtils;defer(Ljava/util/function/Supplier;)Ljava/lang/Object;",
			ordinal = 0),
		cancellable = true)
    private static void fd$getCustomRecipeCategory(Recipe<?> recipe, CallbackInfoReturnable<RecipeBookCategories> cir) {
		if (recipe instanceof CookingPotRecipe cookingRecipe) {
            CookingPotRecipeBookTab tab = cookingRecipe.getRecipeBookTab();
            if (tab != null) {
                cir.setReturnValue(switch (tab) {
                    case MEALS -> FDRecipeCategories.COOKING_MEALS;
                    case DRINKS -> FDRecipeCategories.COOKING_DRINKS;
                    case MISC -> FDRecipeCategories.COOKING_MISC;
                });
            }
        }
    }
}
