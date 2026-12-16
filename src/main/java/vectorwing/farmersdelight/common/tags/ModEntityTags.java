package vectorwing.farmersdelight.common.tags;

import net.minecraft.core.Registry;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import vectorwing.farmersdelight.lib.Mods;

import static vectorwing.farmersdelight.lib.Mods.*;

public class ModEntityTags {

	// Entities which should be able to eat Dog Food when tame. Defaults to tamed Wolves.
	public static final TagKey<EntityType<?>> DOG_FOOD_USERS = create("dog_food_users");

	// Entities which should be able to eat Horse Feed when tame. Defaults to most vanilla mounts, except Pigs and Striders.
	public static final TagKey<EntityType<?>> HORSE_FEED_USERS = create("horse_feed_users");

	// Entities which should be given a TemptGoal for Horse Feed, allowing players to call them with it.
	public static final TagKey<EntityType<?>> HORSE_FEED_TEMPTED = create("horse_feed_tempted");

	public static TagKey<EntityType<?>> create(String path) {
		return TagKey.create(Registry.ENTITY_TYPE_REGISTRY, FARMERS_DELIGHT.path(path));
	}

	public static TagKey<EntityType<?>> create(Mods namespace, String path) {
		return TagKey.create(Registry.ENTITY_TYPE_REGISTRY, namespace.path(path));
	}
}
