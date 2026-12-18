package vectorwing.farmersdelight.data.builder;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Registry;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.crafting.ingredient.ChanceResult;
import vectorwing.farmersdelight.common.registry.ModRecipeSerializers;

import org.jetbrains.annotations.Nullable;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

@MethodsReturnNonnullByDefault
public class CuttingBoardRecipeBuilder implements RecipeBuilder {
	private final NonNullList<ChanceResult> results = NonNullList.createWithCapacity(4);
	private final Ingredient ingredient;
	private final Ingredient tool;
	private SoundEvent soundEvent;
	@Nullable
	private String namespace;
	private CuttingRecipeFolder folder;

	public CuttingBoardRecipeBuilder(Ingredient ingredient, Ingredient tool, ItemLike mainResult, int count, float chance) {
		this.results.add(new ChanceResult(new ItemStack(mainResult.asItem(), count), chance));
		this.ingredient = ingredient;
		this.tool = tool;
		this.folder = CuttingRecipeFolder.CUTTING;
	}

	/**
	 * Creates a new builder for a cutting recipe.
	 */
	public static CuttingBoardRecipeBuilder cuttingRecipe(Ingredient ingredient, Ingredient tool, ItemLike mainResult, int count) {
		return new CuttingBoardRecipeBuilder(ingredient, tool, mainResult, count, 1);
	}

	/**
	 * Creates a new builder for a cutting recipe, providing a chance for the main output to drop.
	 */
	public static CuttingBoardRecipeBuilder cuttingRecipe(Ingredient ingredient, Ingredient tool, ItemLike mainResult, int count, float chance) {
		return new CuttingBoardRecipeBuilder(ingredient, tool, mainResult, count, chance);
	}

	/**
	 * Creates a new builder for a cutting recipe, returning 1 unit of the result.
	 */
	public static CuttingBoardRecipeBuilder cuttingRecipe(Ingredient ingredient, Ingredient tool, ItemLike mainResult) {
		return new CuttingBoardRecipeBuilder(ingredient, tool, mainResult, 1, 1);
	}

	public CuttingBoardRecipeBuilder addResult(ItemLike result) {
		return this.addResult(result, 1);
	}

	public CuttingBoardRecipeBuilder addResult(ItemLike result, int count) {
		this.results.add(new ChanceResult(new ItemStack(result.asItem(), count), 1));
		return this;
	}

	public CuttingBoardRecipeBuilder addResultWithChance(ItemLike result, float chance) {
		return this.addResultWithChance(result, chance, 1);
	}

	public CuttingBoardRecipeBuilder addResultWithChance(ItemLike result, float chance, int count) {
		this.results.add(new ChanceResult(new ItemStack(result.asItem(), count), chance));
		return this;
	}

	public CuttingBoardRecipeBuilder addSound(SoundEvent soundEvent) {
		this.soundEvent = soundEvent;
		return this;
	}

	@Override
	public RecipeBuilder unlockedBy(String criterionName, CriterionTriggerInstance criterionTrigger) {
		return null; // No-op - Cutting Board has no recipe book unlocks
	}

	/**
	 * Sets a custom namespace (mod ID) for the recipe. Use this only if the ingredient isn't registered to the mod ID you want.
	 */
	public CuttingBoardRecipeBuilder setNamespace(String namespace) {
		this.namespace = namespace;
		return this;
	}

	public CuttingBoardRecipeBuilder salvaging() {
		this.folder = CuttingRecipeFolder.SALVAGING;
		return this;
	}

	@Override
	public RecipeBuilder group(@Nullable String groupName) {
		return this;
	}

	@Override
	public Item getResult() {
		return this.ingredient.getItems()[0].getItem();
	}

	public static ResourceLocation getDefaultRecipeId(ItemLike itemLike) {
		return Objects.requireNonNull(Registry.ITEM.getKey(itemLike.asItem()));
	}

	/**
	 * Shorthand for saving recipes in the FD namespace.
	 */
	public void saveToFD(Consumer<FinishedRecipe> consumer) {
		this.setNamespace(FarmersDelight.MOD_ID).save(consumer);
	}

	public void save(Consumer<FinishedRecipe> consumer) {
		ResourceLocation defaultLocation = getDefaultRecipeId(getResult());
		save(consumer, (this.namespace != null ? namespace : defaultLocation.getNamespace()) + ":" + folder.getSerializedName() + "/" + defaultLocation.getPath());
	}

	public void save(Consumer<FinishedRecipe> consumer, String save) {
		ResourceLocation id = Registry.ITEM.getKey(getResult());
		if ((new ResourceLocation(save)).equals(id)) {
			throw new IllegalStateException("Cutting Recipe " + save + " should remove its 'save' argument");
		} else {
			this.save(consumer, new ResourceLocation(save));
		}
	}

	public void save(Consumer<FinishedRecipe> finishedRecipeConsumer, ResourceLocation id) {
		finishedRecipeConsumer.accept(new Result(id, this.ingredient, this.tool, this.results, this.soundEvent == null ? Optional.empty() : Optional.of(this.soundEvent)));
	}

	public static class Result implements FinishedRecipe {
		private final ResourceLocation id;
		private final Ingredient ingredient;
		private final Ingredient tool;
		private final List<ChanceResult> results;
		private final Optional<SoundEvent> soundEvent;

		public Result(ResourceLocation id, Ingredient ingredient, Ingredient tool, List<ChanceResult> results, Optional<SoundEvent> soundEvent) {
			this.id = id;
			this.ingredient = ingredient;
			this.tool = tool;
			this.results = results;
			this.soundEvent = soundEvent;
		}

		@Override
		public void serializeRecipeData(JsonObject json) {
			JsonArray arrayIngredients = new JsonArray();
			arrayIngredients.add(this.ingredient.toJson());
			json.add("ingredients", arrayIngredients);

			json.add("tool", this.tool.toJson());

			JsonArray arrayResults = new JsonArray();
			for (ChanceResult result : this.results) {
				JsonObject jsonobject = new JsonObject();
				jsonobject.addProperty("item", Registry.ITEM.getKey(result.stack().getItem()).toString());
				if (result.stack().getCount() > 1) {
					jsonobject.addProperty("count", result.stack().getCount());
				}
				if (result.chance() < 1) {
					jsonobject.addProperty("chance", result.chance());
				}
				arrayResults.add(jsonobject);
			}
			json.add("result", arrayResults);
			this.soundEvent.ifPresent(e -> json.addProperty("sound", e.getLocation().toString()));
		}

		@Override
		public ResourceLocation getId() {
			return this.id;
		}

		@Override
		public RecipeSerializer<?> getType() {
			return ModRecipeSerializers.CUTTING.get();
		}

		@Nullable
		@Override
		public JsonObject serializeAdvancement() {
			return null;
		}

		@Nullable
		@Override
		public ResourceLocation getAdvancementId() {
			return null;
		}
	}
}
