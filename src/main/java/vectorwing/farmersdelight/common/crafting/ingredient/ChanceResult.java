package vectorwing.farmersdelight.common.crafting.ingredient;

import com.google.gson.*;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.core.Registry;
import net.minecraft.nbt.TagParser;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.Configuration;

import java.util.Random;

/**
 * Credits to the Create team for the implementation of results with chances!
 */
public record ChanceResult(ItemStack stack, float chance) {
	public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
	public static final ChanceResult EMPTY = new ChanceResult(ItemStack.EMPTY, 1);

	public ItemStack rollOutput(Random random, int fortuneLevel) {
		int outputAmount = stack.getCount();
		double fortuneBonus = Configuration.CUTTING_BOARD_FORTUNE_BONUS.get() * fortuneLevel;
		for (int roll = 0; roll < stack.getCount(); roll++)
			if (random.nextFloat() > chance + fortuneBonus)
				outputAmount--;
		if (outputAmount == 0)
			return ItemStack.EMPTY;
		ItemStack out = stack.copy();
		out.setCount(outputAmount);
		return out;
	}

	public void write(FriendlyByteBuf buf) {
		buf.writeItem(stack);
		buf.writeFloat(chance);
	}

	public static ChanceResult read(FriendlyByteBuf buf) {
		return new ChanceResult(buf.readItem(), buf.readFloat());
	}

	public JsonElement serialize() {
		JsonObject json = new JsonObject();

		ResourceLocation resourceLocation = Registry.ITEM.getKey(stack.getItem());
		json.addProperty("item", resourceLocation.toString());

		int count = stack.getCount();
		if (count != 1)
			json.addProperty("count", count);
		if (stack.hasTag())
			json.add("nbt", new JsonParser().parse(stack.getTag().toString()));
		if (chance != 1)
			json.addProperty("chance", chance);
		return json;
	}

	public static ChanceResult deserialize(JsonElement je) {
		if (!je.isJsonObject())
			throw new JsonSyntaxException("Must be a json object");

		JsonObject json = je.getAsJsonObject();
		String itemId = GsonHelper.getAsString(json, "item");
		int count = GsonHelper.getAsInt(json, "count", 1);
		float chance = GsonHelper.getAsFloat(json, "chance", 1);
		ItemStack itemstack = new ItemStack(Registry.ITEM.get(new ResourceLocation(itemId)), count);

		if (json.has("nbt")) {
			try {
				JsonElement element = json.get("nbt");
				itemstack.setTag(TagParser.parseTag(
					element.isJsonObject() ? GSON.toJson(element) : GsonHelper.convertToString(element, "nbt")));
			}
			catch (CommandSyntaxException e) {
				e.printStackTrace();
			}
		}

		return new ChanceResult(itemstack, chance);
	}
}
