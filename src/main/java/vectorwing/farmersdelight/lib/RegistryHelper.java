package vectorwing.farmersdelight.lib;

import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.Mods.*;

public class RegistryHelper {

	public static <R, T extends R> Supplier<T> register(String name, Supplier<T> supplier, Registry<R> reg) {
		T object = supplier.get();
		Registry.register(reg, FARMERS_DELIGHT.path(name), object);
		return () -> object;
	}

	public static <B extends EntityType<?>> Supplier<B> registerEntity(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.ENTITY_TYPE);
	}

	public static <B extends MenuType<?>> Supplier<B> registerMenu(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.MENU);
	}

	public static <B extends PlacementModifierType<?>> Supplier<B> registerPlacementModifier(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.PLACEMENT_MODIFIERS);
	}

	public static <B extends RecipeSerializer<?>> Supplier<B> registerRecipeSerializer(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.RECIPE_SERIALIZER);
	}

	public static <B extends RecipeType<?>> Supplier<B> registerRecipe(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.RECIPE_TYPE);
	}

	public static <B extends ParticleType<?>> Supplier<B> registerParticle(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.PARTICLE_TYPE);
	}

	public static <B extends SoundEvent> Supplier<B> registerSound(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.SOUND_EVENT);
	}

	public static <B extends LootItemFunctionType> Supplier<B> registerLootFunction(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.LOOT_FUNCTION_TYPE);
	}

	public static <B extends Feature<?>> Supplier<B> registerFeature(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.FEATURE);
	}

	public static <B extends BlockEntityType<?>> Supplier<B> registerBlockEntity(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.BLOCK_ENTITY_TYPE);
	}

	public static <B extends MobEffect> Supplier<B> registerEffect(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.MOB_EFFECT);
	}

	public static <B extends Enchantment> Supplier<B> registerEnchantment(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.ENCHANTMENT);
	}

	public static <B extends Item> Supplier<B> registerItem(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.ITEM);
	}

	public static <B extends Block> Supplier<B> registerBlock(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.BLOCK);
	}

	public static <B extends LootItemConditionType> Supplier<B> registerLootCondition(String name, Supplier<B> supplier) {
		return register(name, supplier, Registry.LOOT_CONDITION_TYPE);
	}
}