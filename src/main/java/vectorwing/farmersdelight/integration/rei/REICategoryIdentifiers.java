package vectorwing.farmersdelight.integration.rei;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.integration.rei.display.CookingPotDisplay;
import vectorwing.farmersdelight.integration.rei.display.CuttingDisplay;
import vectorwing.farmersdelight.integration.rei.display.DecompositionDisplay;

import static vectorwing.farmersdelight.lib.Mods.*;

public class REICategoryIdentifiers {
    public static final CategoryIdentifier<CookingPotDisplay> COOKING = CategoryIdentifier.of(FARMERS_DELIGHT.path("plugin/cooking"));
    public static final CategoryIdentifier<CuttingDisplay> CUTTING = CategoryIdentifier.of(FARMERS_DELIGHT.path("plugin/cutting"));
    public static final CategoryIdentifier<DecompositionDisplay> DECOMPOSITION = CategoryIdentifier.of(FARMERS_DELIGHT.path("plugin/decomposition"));
}
