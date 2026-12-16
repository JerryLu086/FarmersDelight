package vectorwing.farmersdelight.common.registry;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleRecipeSerializer;
import vectorwing.farmersdelight.common.crafting.CookingPotRecipe;
import vectorwing.farmersdelight.common.crafting.CuttingBoardRecipe;
import vectorwing.farmersdelight.common.crafting.DoughRecipe;
import vectorwing.farmersdelight.common.crafting.FoodServingRecipe;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModRecipeSerializers {

    public static final Supplier<RecipeSerializer<CookingPotRecipe>> COOKING = registerRecipeSerializer("cooking", CookingPotRecipe.Serializer::new);
    public static final Supplier<RecipeSerializer<CuttingBoardRecipe>> CUTTING = registerRecipeSerializer("cutting", CuttingBoardRecipe.Serializer::new);

    public static final Supplier<RecipeSerializer<FoodServingRecipe>> FOOD_SERVING =
		registerRecipeSerializer("food_serving", () -> new SimpleRecipeSerializer<>(FoodServingRecipe::new));
    public static final Supplier<RecipeSerializer<DoughRecipe>> DOUGH =
		registerRecipeSerializer("dough", () -> new SimpleRecipeSerializer<>(DoughRecipe::new));

    public static void touch() {

    }
}
