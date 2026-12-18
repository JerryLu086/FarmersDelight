package vectorwing.farmersdelight.common.crafting.condition;

import com.google.gson.JsonObject;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.resource.conditions.v1.ConditionJsonProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.resources.ResourceLocation;
import vectorwing.farmersdelight.common.Configuration;

import org.jetbrains.annotations.Nullable;

import static vectorwing.farmersdelight.lib.Mods.*;

public class VanillaCrateEnabledCondition {

	public static final ResourceLocation ID = FARMERS_DELIGHT.path("vanilla_crates_enabled");

	public static ConditionJsonProvider provider() {
		return new ConditionJsonProvider() {

			@Override
			public ResourceLocation getConditionId() {
				return ID;
			}

			@Override
			public void writeParameters(JsonObject object) {}
		};
	}

	public static void register() {
		ResourceConditions.register(ID, o -> Configuration.ENABLE_VANILLA_CROP_CRATES.get());
	}
}