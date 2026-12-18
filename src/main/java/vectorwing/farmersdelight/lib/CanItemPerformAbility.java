package vectorwing.farmersdelight.lib;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

import vectorwing.farmersdelight.common.registry.ModLootConditions;

import java.util.Set;

public record CanItemPerformAbility(ItemAbility ability) implements LootItemCondition {

    public static void init() {}

	public static LootItemCondition.Builder builder(ItemAbility ability) {
		return () -> new CanItemPerformAbility(ability);
	}

    @Override
    public boolean test(LootContext context) {
        ItemStack stack = context.getParam(LootContextParams.TOOL);
        return ability.canPerformAction(stack);
    }

    @Override
    public Set<LootContextParam<?>> getReferencedContextParams() {
        return Set.of(LootContextParams.TOOL);
    }

    @Override
    public LootItemConditionType getType() {
        return ModLootConditions.CAN_ITEM_PERFORM_ABILITY.get();
    }

	public static class Serializer implements net.minecraft.world.level.storage.loot.Serializer<CanItemPerformAbility> {
		public void serialize(JsonObject json, CanItemPerformAbility itemCondition, JsonSerializationContext context) {
			json.addProperty("ability", itemCondition.ability.getSerializedName());
		}

		public CanItemPerformAbility deserialize(JsonObject json, JsonDeserializationContext context) {
			return new CanItemPerformAbility(ItemAbility.byName(json.get("ability").getAsString()));
		}
	}
}
