package vectorwing.farmersdelight.common.advancement;

import net.minecraft.advancements.critereon.AbstractCriterionTriggerInstance;
import net.minecraft.advancements.critereon.DeserializationContext;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import vectorwing.farmersdelight.FarmersDelight;

import com.google.gson.JsonObject;

import static vectorwing.farmersdelight.lib.Mods.*;

public class CuttingBoardTrigger extends SimpleCriterionTrigger<CuttingBoardTrigger.TriggerInstance> {
	private static final ResourceLocation ID = FARMERS_DELIGHT.path("use_cutting_board");

	public void trigger(ServerPlayer player) {
		this.trigger(player, TriggerInstance::test);
	}

	@Override
	public ResourceLocation getId() {
		return ID;
	}

	@Override
	protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite player, DeserializationContext conditionsParser) {
		return new TriggerInstance(player);
	}

	public static class TriggerInstance extends AbstractCriterionTriggerInstance {

		public TriggerInstance(EntityPredicate.Composite player) {
			super(CuttingBoardTrigger.ID, player);
		}

		public static TriggerInstance simple() {
			return new TriggerInstance(EntityPredicate.Composite.ANY);
		}

		public boolean test() {
			return true;
		}
	}
}
