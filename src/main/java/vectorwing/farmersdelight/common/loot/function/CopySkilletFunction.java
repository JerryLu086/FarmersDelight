package vectorwing.farmersdelight.common.loot.function;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.block.entity.SkilletBlockEntity;
import vectorwing.farmersdelight.common.registry.ModLootFunctions;

import java.util.List;

@MethodsReturnNonnullByDefault
public class CopySkilletFunction extends LootItemConditionalFunction {

	private CopySkilletFunction(LootItemCondition[] conditions) {
		super(conditions);
	}

	public static Builder<?> builder() {
		return simpleBuilder(CopySkilletFunction::new);
	}

	@Override
	protected ItemStack run(ItemStack stack, LootContext context) {
		if (context.getParamOrNull(LootContextParams.BLOCK_ENTITY) instanceof SkilletBlockEntity skillet)
			stack = skillet.getSkilletAsItem();
		return stack;
	}

	@Override
	public LootItemFunctionType getType() {
		return ModLootFunctions.COPY_SKILLET.get();
	}

	public static class Serializer extends LootItemConditionalFunction.Serializer<CopySkilletFunction> {
		@Override
		public CopySkilletFunction deserialize(JsonObject object, JsonDeserializationContext context, LootItemCondition[] conditions) {
			return new CopySkilletFunction(conditions);
		}
	}
}
