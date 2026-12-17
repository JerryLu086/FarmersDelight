package vectorwing.farmersdelight.data;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import vectorwing.farmersdelight.data.tags.BlockTagGen;
import vectorwing.farmersdelight.data.tags.EntityTypeTagGen;
import vectorwing.farmersdelight.data.tags.ItemTagGen;

public class FarmersDelightDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator gen) {
		gen.addProvider(ItemTagGen::new);
        gen.addProvider(BlockTagGen::new);
		gen.addProvider(EntityTypeTagGen::new);
    }
}
