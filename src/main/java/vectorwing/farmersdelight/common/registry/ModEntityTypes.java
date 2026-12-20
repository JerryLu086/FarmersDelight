package vectorwing.farmersdelight.common.registry;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import vectorwing.farmersdelight.common.entity.RottenTomatoEntity;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModEntityTypes {

	public static final Supplier<EntityType<RottenTomatoEntity>> ROTTEN_TOMATO = registerEntity("rotten_tomato", () -> (
		FabricEntityTypeBuilder.<RottenTomatoEntity>create(MobCategory.MISC, RottenTomatoEntity::new)
							   .dimensions(EntityDimensions.scalable(0.25F, 0.25F))
							   .trackRangeBlocks(4)
							   .trackedUpdateRate(10)
							   .build()));

	public static void touch() {

	}
}
