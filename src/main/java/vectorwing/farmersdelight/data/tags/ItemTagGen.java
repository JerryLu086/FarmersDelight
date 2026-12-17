package vectorwing.farmersdelight.data.tags;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.ItemTagProvider;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tags.ModItemTags;

public class ItemTagGen extends ItemTagProvider {

    public ItemTagGen(FabricDataGenerator dataGenerator) {
        super(dataGenerator);
    }

    @Override
    protected void generateTags() {

		getOrCreateTagBuilder(ModItemTags.KNIVES)
			.add(
				ModItems.FLINT_KNIFE.get(),
				ModItems.IRON_KNIFE.get(),
				ModItems.GOLDEN_KNIFE.get(),
				ModItems.DIAMOND_KNIFE.get(),
				ModItems.NETHERITE_KNIFE.get()
			)

		;
	}

	@Override
	public String getName() {
		return "Farmer's Delight: Tags - Items";
	}
}