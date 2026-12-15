
package vectorwing.farmersdelight.lib;

public class RegUtils {

    // public static <R, T extends R> Supplier<T> register(String name, Supplier<T> supplier, Registry<R> reg) {
    //     T object = supplier.get();
    //     Registry.register(reg, FARMERS_DELIGHT.path(name), object);
    //     return () -> object;
    // }
	//
    // public static <B extends EntityType<?>> Supplier<B> regEntity(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.ENTITY_TYPE);
    // }
	//
    // public static <B extends MenuType<?>> Supplier<B> regMenu(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.MENU);
    // }
	//
    // public static <B extends PlacementModifierType<?>> Supplier<B> regPlacementMod(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.PLACEMENT_MODIFIER_TYPE);
    // }
	//
    // public static <B extends RecipeSerializer<?>> Supplier<B> regRecipeSerializer(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.RECIPE_SERIALIZER);
    // }
	//
    // public static <B extends RecipeType<?>> Supplier<B> regRecipe(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.RECIPE_TYPE);
    // }
	//
    // public static <B extends ParticleType<?>> Supplier<B> regParticle(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.PARTICLE_TYPE);
    // }
	//
    // public static <B extends SoundEvent> Supplier<B> regSound(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.SOUND_EVENT);
    // }
	//
    // public static <B extends LootItemFunctionType<?>> Supplier<B> regLootFunction(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.LOOT_FUNCTION_TYPE);
    // }
	//
    // public static <B extends Feature<?>> Supplier<B> regFeature(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.FEATURE);
    // }
	//
    // public static <B extends BlockEntityType<?>> Supplier<B> regBlockEntity(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.BLOCK_ENTITY_TYPE);
    // }
	//
    // public static <B extends CreativeModeTab> Supplier<B> regTab(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.CREATIVE_MODE_TAB);
    // }
	//
    // public static <B extends DataComponentType<?>> Supplier<B> regComponent(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.DATA_COMPONENT_TYPE);
    // }
	//
    // public static <A> Supplier<DataComponentType<A>> regComponent(String name, Consumer<DataComponentType.Builder<A>> stuff) {
    //     DataComponentType.Builder<A> builder = DataComponentType.builder();
    //     stuff.accept(builder);
    //     return register(name, builder::build, BuiltInRegistries.DATA_COMPONENT_TYPE);
    // }
	//
    // public static <A> Supplier<DataComponentType<A>> regEnchComponent(String name, Consumer<DataComponentType.Builder<A>> stuff) {
    //     DataComponentType.Builder<A> builder = DataComponentType.builder();
    //     stuff.accept(builder);
    //     return register(name, builder::build, BuiltInRegistries.ENCHANTMENT_EFFECT_COMPONENT_TYPE);
    // }
	//
    // public static <B extends MobEffect> Supplier<B> regEffect(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.MOB_EFFECT);
    // }
	//
    // public static <B extends LootItemFunctionType<?>> Supplier<B> regLootFunc(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.LOOT_FUNCTION_TYPE);
    // }
	//
    // public static <B extends Item> Supplier<B> regItem(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.ITEM);
    // }
	//
    // public static <B extends Block> Supplier<B> regBlock(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.BLOCK);
    // }
	//
    // public static <B extends CriterionTrigger<?>> Supplier<B> regTrigger(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.TRIGGER_TYPES);
    // }
	//
    // public static <B extends LootItemConditionType> Supplier<B> regLootCond(String name, Supplier<B> supplier) {
    //     return register(name, supplier, BuiltInRegistries.LOOT_CONDITION_TYPE);
    // }
}
