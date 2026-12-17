package vectorwing.farmersdelight.common.registry;

import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import vectorwing.farmersdelight.lib.CanItemPerformAbility;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModLootConditions {

	public static final Supplier<LootItemConditionType> CAN_ITEM_PERFORM_ABILITY = registerLootCondition("copy_skillet", () -> new LootItemConditionType(new CanItemPerformAbility.Serializer()));

	public static void touch() {

	}
}
