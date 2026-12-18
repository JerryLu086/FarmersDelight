package vectorwing.farmersdelight.data.tags;

import net.minecraft.world.entity.EntityType;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.EntityTypeTagProvider;
import vectorwing.farmersdelight.common.tags.ModEntityTags;
import vectorwing.farmersdelight.lib.FDRefabricatedTags;

public class EntityTypeTagGen extends EntityTypeTagProvider {

    public EntityTypeTagGen(FabricDataGenerator dataGenerator) {
        super(dataGenerator);
    }

    @Override
    protected void generateTags() {

		getOrCreateTagBuilder(FDRefabricatedTags.EntityTypes.DROPS_LEATHER)
			.add(
				EntityType.COW,
				EntityType.DONKEY,
				EntityType.HORSE,
				EntityType.LLAMA,
				EntityType.MOOSHROOM,
				EntityType.TRADER_LLAMA
			)

		;

		// :/
		getOrCreateTagBuilder(ModEntityTags.DOG_FOOD_USERS)
			.add(EntityType.WOLF)

		;

		getOrCreateTagBuilder(ModEntityTags.HORSE_FEED_USERS)
			.add(
				EntityType.HORSE,
				EntityType.SKELETON_HORSE,
				EntityType.ZOMBIE_HORSE,
				EntityType.DONKEY,
				EntityType.MULE,
				EntityType.LLAMA
			)

		;

		getOrCreateTagBuilder(ModEntityTags.HORSE_FEED_TEMPTED)
			.add(EntityType.HORSE, EntityType.DONKEY, EntityType.MULE)

		;
	}

	@Override
	public String getName() {
		return "Farmer's Delight: Tags - Entity Types";
	}
}