package vectorwing.farmersdelight.common.crafting.ingredient;

import net.minecraft.MethodsReturnNonnullByDefault;

/**
 * Ingredient that checks if the given stack can perform a ItemAbility from Forge.
 */
@MethodsReturnNonnullByDefault
public class ItemAbilityIngredient /*implements CustomIngredient*/ {
	// public static final Serializer SERIALIZER = new Serializer();
	// public static final ResourceLocation SERIALIZER_ID = FARMERS_DELIGHT.path("item_ability");
	//
	// protected final ItemAbility itemAbility;
	// protected List<ItemStack> itemStacks;
	//
	// public ItemAbilityIngredient(ItemAbility itemAbility) {
	// 	this.itemAbility = itemAbility;
	// }
	//
	// public static void touch() {
	// 	CustomIngredientSerializer.register(SERIALIZER);
	// }
	//
    // protected void dissolve() {
	// 	if (this.itemStacks == null) {
	// 		itemStacks = BuiltInRegistries.ITEM.stream()
	// 				.map(ItemStack::new)
	// 				.filter(itemAbility::canPerformAction)
	// 				.toList();
	// 	}
	// }
	//
	// @Override
	// public boolean test(@Nullable ItemStack stack) {
	// 	return stack != null && itemAbility.canPerformAction(stack);
	// }
	//
	// public ItemAbility getItemAbility() {
	// 	return itemAbility;
	// }
	//
	// @Override
	// public List<ItemStack> getMatchingStacks() {
	// 	dissolve();
	// 	return itemStacks;
	// }
	//
	// @Override
	// public boolean requiresTesting() {
	// 	return false;
	// }
	//
	// @Override
	// public CustomIngredientSerializer<?> getSerializer() {
	// 	return SERIALIZER;
	// }
	//
	// public static class Serializer implements CustomIngredientSerializer<ItemAbilityIngredient> {
	// 	public static final MapCodec<ItemAbilityIngredient> CODEC = RecordCodecBuilder.mapCodec(inst ->
	// 			inst.group(ItemAbility.CODEC.fieldOf("action").forGetter(ItemAbilityIngredient::getItemAbility)
	// 			).apply(inst, ItemAbilityIngredient::new));
	// 	public static final StreamCodec<RegistryFriendlyByteBuf, ItemAbilityIngredient> STREAM_CODEC = ByteBufCodecs.fromCodec(ItemAbility.CODEC).map(ItemAbilityIngredient::new, ItemAbilityIngredient::getItemAbility).cast();
	//
	// 	@Override
	// 	public ResourceLocation getIdentifier() {
	// 		return SERIALIZER_ID;
	// 	}
	//
	// 	@Override
	// 	public MapCodec<ItemAbilityIngredient> getCodec(boolean allowEmpty) {
	// 		return CODEC;
	// 	}
	//
	// 	@Override
	// 	public StreamCodec<RegistryFriendlyByteBuf, ItemAbilityIngredient> getPacketCodec() {
	// 		return STREAM_CODEC;
	// 	}
	// }

}
