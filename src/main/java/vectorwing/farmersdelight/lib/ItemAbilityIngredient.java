package vectorwing.farmersdelight.lib;

import net.minecraft.Util;
import net.minecraft.core.Registry;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import io.github.tropheusj.serialization_hooks.ingredient.BaseCustomIngredient;
import io.github.tropheusj.serialization_hooks.ingredient.IngredientDeserializer;

import org.jetbrains.annotations.Nullable;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import static vectorwing.farmersdelight.lib.Mods.*;

public class ItemAbilityIngredient extends BaseCustomIngredient {
	protected final ItemAbility itemAbility;
	protected ItemStack[] items;

	public ItemAbilityIngredient(ItemAbility itemAbility) {
		this.itemAbility = itemAbility;
	}

	@Override
	public boolean test(@Nullable ItemStack stack) {
		return stack != null && this.itemAbility.canPerformAction(stack);
	}

	@Override
	public ItemStack[] getItems() {
		dissolve();
		return items;
	}

	protected void dissolve() {
		if (this.items == null) {
			items = Registry.ITEM.stream().map(ItemStack::new).filter(itemAbility::canPerformAction).toArray(ItemStack[]::new);
		}
	}

	@Override
	public IngredientDeserializer getDeserializer() {
		return Deserializer.INSTANCE;
	}

	@Override
	public void toNetwork(FriendlyByteBuf buffer) {
		buffer.writeUtf(this.itemAbility.getSerializedName());
	}

	@Override
	public JsonElement toJson() {
		return Util.make(new JsonObject(), json -> json.addProperty("action", this.itemAbility.getSerializedName()));
	}

	public static class Deserializer implements IngredientDeserializer {
		public static final ResourceLocation ID = FARMERS_DELIGHT.path("action");
		public static final Deserializer INSTANCE = new Deserializer();

		@Override
		public Ingredient fromNetwork(FriendlyByteBuf buffer) {
			return new ItemAbilityIngredient(ItemAbility.byName(buffer.readUtf()));
		}

		@Override
		public Ingredient fromJson(JsonObject object) {
			return new ItemAbilityIngredient(ItemAbility.byName(GsonHelper.getAsString(object, "action")));
		}
	}
}
