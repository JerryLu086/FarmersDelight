package vectorwing.farmersdelight.common.registry;

import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import vectorwing.farmersdelight.common.loot.function.CopySkilletFunction;
import vectorwing.farmersdelight.common.loot.function.SmokerCookFunction;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModLootFunctions {

	public static final Supplier<LootItemFunctionType> COPY_SKILLET = registerLootFunction("copy_skillet", () -> new LootItemFunctionType(new CopySkilletFunction.Serializer()));
	public static final Supplier<LootItemFunctionType> SMOKER_COOK = registerLootFunction("smoker_cook", () -> new LootItemFunctionType(new SmokerCookFunction.Serializer()));

	public static void touch() {

	}
}
