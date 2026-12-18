package vectorwing.farmersdelight.common.crafting;

import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Registry;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.crafting.ingredient.ChanceResult;
import vectorwing.farmersdelight.common.registry.ModRecipeSerializers;
import vectorwing.farmersdelight.common.registry.ModRecipeTypes;

import org.jetbrains.annotations.Nullable;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

import vectorwing.farmersdelight.lib.inventory.RecipeWrapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

// TODO: Mimic CraftingContainer and make a CuttingContainer?
public class CuttingBoardRecipe implements Recipe<CuttingBoardRecipeInput> {
	public static final int MAX_RESULTS = 4;

	private final ResourceLocation id;
	private final String group;
	private final Ingredient input;
	private final Ingredient tool;
	private final NonNullList<ChanceResult> results;
	private final Optional<SoundEvent> soundEvent;

	public CuttingBoardRecipe(ResourceLocation id, String group, Ingredient input, Ingredient tool, NonNullList<ChanceResult> results, Optional<SoundEvent> soundEvent) {
		this.id = id;
		this.group = group;
		this.input = input;
		this.tool = tool;
		this.results = results;
		this.soundEvent = soundEvent;
	}

	@Override
	public boolean matches(CuttingBoardRecipeInput container, Level level) {
		return this.input.test(container.item()) && this.tool.test(container.tool());
	}

	@Override
	public ItemStack assemble(CuttingBoardRecipeInput container) {
		return this.results.get(0).stack().copy();
	}

	@Override
	public boolean isSpecial() {
		return true;
	}

	@Override
	public String getGroup() {
		return this.group;
	}

	@Override
	public ResourceLocation getId() {
		return this.id;
	}

	@Override
	public NonNullList<Ingredient> getIngredients() {
		NonNullList<Ingredient> nonnulllist = NonNullList.create();
		nonnulllist.add(this.input);
		return nonnulllist;
	}

	public Ingredient getTool() {
		return this.tool;
	}

	@Override
	public ItemStack getResultItem() {
		return this.results.get(0).stack();
	}

	public List<ItemStack> getResults() {
		return getRollableResults().stream()
				.map(ChanceResult::stack)
				.collect(Collectors.toList());
	}

	public NonNullList<ChanceResult> getRollableResults() {
		return this.results;
	}

	public List<ItemStack> rollResults(Random random, int fortuneLevel, Container inventory) {
		List<ItemStack> results = new ArrayList<>();
		NonNullList<ChanceResult> rollableResults = getRollableResults();
		for (ChanceResult output : rollableResults) {
			ItemStack stack = output.rollOutput(random, fortuneLevel);
			if (!stack.isEmpty())
				results.add(stack);
		}
		return results;
	}

	public Optional<SoundEvent> getSoundEvent() {
		return this.soundEvent;
	}

	protected int getMaxInputCount() {
		return 1;
	}

	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return width * height >= this.getMaxInputCount();
	}

	@Override
	public RecipeSerializer<?> getSerializer() {
		return ModRecipeSerializers.CUTTING.get();
	}

	@Override
	public RecipeType<?> getType() {
		return ModRecipeTypes.CUTTING.get();
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;

		CuttingBoardRecipe that = (CuttingBoardRecipe) obj;

		if (!this.group.equals(that.group)) 			  return false;
		if (!this.input.equals(that.input)) 			  return false;
		if (!this.tool.equals(that.tool)) 				  return false;
		if (!this.soundEvent.equals(that.soundEvent)) 	  return false;
		if (!this.getResults().equals(that.getResults())) return false;

		return true;
	}

	@Override
	public int hashCode() {
		int result = (getGroup() != null ? getGroup().hashCode() : 0);
		result = 31 * result + input.hashCode();
		result = 31 * result + tool.hashCode();
		result = 31 * result + getResults().hashCode();
		result = 31 * result + (soundEvent.map(Object::hashCode).orElse(0));
		return result;
	}

	public static class Serializer implements RecipeSerializer<CuttingBoardRecipe> {

		@Override
		public CuttingBoardRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
			String groupIn = GsonHelper.getAsString(json, "group", "");
			NonNullList<Ingredient> inputItemsIn = readIngredients(GsonHelper.getAsJsonArray(json, "ingredients"));
			JsonObject toolObject = GsonHelper.getAsJsonObject(json, "tool");
			Ingredient toolIn = Ingredient.fromJson(toolObject);
			if (inputItemsIn.isEmpty()) {
				throw new JsonParseException("No ingredients for cutting recipe");
			} else if (toolIn.isEmpty()) {
				throw new JsonParseException("No tool for cutting recipe");
			} else if (inputItemsIn.size() > 1) {
				throw new JsonParseException("Too many ingredients for cutting recipe! Please define only one ingredient");
			} else {
				final NonNullList<ChanceResult> results = readResults(GsonHelper.getAsJsonArray(json, "result"));
				if (results.size() > 4) {
					throw new JsonParseException("Too many results for cutting recipe! The maximum quantity of unique results is " + MAX_RESULTS);
				} else {
					String id = GsonHelper.getAsString(json, "sound", "");
					Optional<SoundEvent> soundEvent = Optional.empty();
					Optional<Holder<SoundEvent>> holder = Registry.SOUND_EVENT.getHolder(ResourceKey.create(Registry.SOUND_EVENT_REGISTRY, new ResourceLocation(id)));
					if (holder.isPresent() && holder.get().isBound()) {
						soundEvent = Optional.of(holder.get().value());
					}
					return new CuttingBoardRecipe(recipeId, groupIn, inputItemsIn.get(0), toolIn, results, soundEvent);
				}
			}
		}

		private static NonNullList<Ingredient> readIngredients(JsonArray ingredientArray) {
			NonNullList<Ingredient> nonnulllist = NonNullList.create();
			for (int i = 0; i < ingredientArray.size(); ++i) {
				Ingredient ingredient = Ingredient.fromJson(ingredientArray.get(i));
				if (!ingredient.isEmpty()) {
					nonnulllist.add(ingredient);
				}
			}
			return nonnulllist;
		}

		private static NonNullList<ChanceResult> readResults(JsonArray resultArray) {
			NonNullList<ChanceResult> results = NonNullList.create();
			for (JsonElement result : resultArray) {
				results.add(ChanceResult.deserialize(result));
			}
			return results;
		}

		@Nullable
		@Override
		public CuttingBoardRecipe fromNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer) {
			String groupIn = buffer.readUtf(32767);
			Ingredient inputItemIn = Ingredient.fromNetwork(buffer);
			Ingredient toolIn = Ingredient.fromNetwork(buffer);

			int i = buffer.readVarInt();
			NonNullList<ChanceResult> resultsIn = NonNullList.withSize(i, ChanceResult.EMPTY);
			for (int j = 0; j < resultsIn.size(); ++j) {
				resultsIn.set(j, ChanceResult.read(buffer));
			}
			Optional<SoundEvent> soundEvent = Optional.empty();
			if (buffer.readBoolean()) {
				Optional<Holder<SoundEvent>> holder = Registry.SOUND_EVENT.getHolder(ResourceKey.create(Registry.SOUND_EVENT_REGISTRY, buffer.readResourceLocation()));
				if (holder.isPresent() && holder.get().isBound()) {
					soundEvent = Optional.of(holder.get().value());
				}
			}

			return new CuttingBoardRecipe(recipeId, groupIn, inputItemIn, toolIn, resultsIn, soundEvent);
		}

		@Override
		public void toNetwork(FriendlyByteBuf buffer, CuttingBoardRecipe recipe) {
			buffer.writeUtf(recipe.group);
			recipe.input.toNetwork(buffer);
			recipe.tool.toNetwork(buffer);
			buffer.writeVarInt(recipe.results.size());
			for (ChanceResult result : recipe.results) {
				result.write(buffer);
			}
			if (recipe.getSoundEvent().isPresent()) {
				Optional<ResourceKey<SoundEvent>> resourceKey = Registry.SOUND_EVENT.getResourceKey(recipe.getSoundEvent().get());
				resourceKey.ifPresentOrElse(rk -> {
					buffer.writeBoolean(true);
					buffer.writeResourceLocation(rk.location());
				}, () -> buffer.writeBoolean(false));
			} else {
				buffer.writeBoolean(false);
			}
		}
	}
}
