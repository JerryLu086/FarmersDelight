package vectorwing.farmersdelight.data;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import vectorwing.farmersdelight.data.advancement.AdvancementGen;
import vectorwing.farmersdelight.data.loot.BlockLootGen;
import vectorwing.farmersdelight.data.loot.ChestLootGen;
import vectorwing.farmersdelight.data.misc.DataMapGen;
import vectorwing.farmersdelight.data.recipe.CookingRecipes;
import vectorwing.farmersdelight.data.recipe.CraftingRecipes;
import vectorwing.farmersdelight.data.recipe.CuttingRecipes;
import vectorwing.farmersdelight.data.recipe.SmeltingRecipes;
import vectorwing.farmersdelight.data.tags.BiomeTagGen;
import vectorwing.farmersdelight.data.tags.BlockTagGen;
import vectorwing.farmersdelight.data.tags.EntityTypeTagGen;
import vectorwing.farmersdelight.data.tags.ItemTagGen;

public class FarmersDelightDatagen implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator gen) {
		var p = gen.addProvider(BlockTagGen::new);
		gen.addProvider(g -> new ItemTagGen(g, p));
		gen.addProvider(EntityTypeTagGen::new);
		gen.addProvider(BiomeTagGen::new);

		gen.addProvider(CraftingRecipes::new);
		gen.addProvider(SmeltingRecipes::new);
		gen.addProvider(CuttingRecipes::new);
		gen.addProvider(CookingRecipes::new);

		gen.addProvider(ChestLootGen::new);
		gen.addProvider(BlockLootGen::new);

		gen.addProvider(AdvancementGen::new);

		gen.addProvider(DataMapGen::new);
    }
}
