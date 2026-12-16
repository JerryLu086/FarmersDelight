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
import java.util.Set;
import javax.annotation.Nonnull;

public record CanItemPerformAbility(ItemAbility ability) implements LootItemCondition {

	public static final LootItemConditionType TYPE = new LootItemConditionType(new CanItemPerformAbility.Serializer());

    public static void init() {}

	public static LootItemCondition.Builder canItemPerformAbility(ItemAbility ability) {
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
        return TYPE;
    }

	public static class Serializer implements net.minecraft.world.level.storage.loot.Serializer<CanItemPerformAbility> {
		public void serialize(JsonObject json, CanItemPerformAbility itemCondition, @Nonnull JsonSerializationContext context) {
			json.addProperty("action", itemCondition.ability.getSerializedName());
		}

		@Nonnull
		public CanItemPerformAbility deserialize(JsonObject json, @Nonnull JsonDeserializationContext context) {
			return new CanItemPerformAbility(ItemAbility.byName(json.get("ability").getAsString()));
		}
	}
}
