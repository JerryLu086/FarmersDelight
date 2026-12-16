package vectorwing.farmersdelight.common.registry;

import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.Mods.*;
import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModSounds {
	// Stove
	public static final Supplier<SoundEvent> BLOCK_STOVE_CRACKLE = registerSound("block.stove.crackle",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.stove.crackle")));

	// Cooking Pot
	public static final Supplier<SoundEvent> BLOCK_COOKING_POT_BOIL = registerSound("block.cooking_pot.boil",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.cooking_pot.boil")));
	public static final Supplier<SoundEvent> BLOCK_COOKING_POT_BOIL_SOUP = registerSound("block.cooking_pot.boil_soup",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.cooking_pot.boil_soup")));

	// Cutting Board
	public static final Supplier<SoundEvent> BLOCK_CUTTING_BOARD_PLACE = registerSound("block.cutting_board.place_item",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.cutting_board.place_item")));
	public static final Supplier<SoundEvent> BLOCK_CUTTING_BOARD_REMOVE = registerSound("block.cutting_board.remove_item",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.cutting_board.remove_item")));
	public static final Supplier<SoundEvent> BLOCK_CUTTING_BOARD_CARVE = registerSound("block.cutting_board.carve_tool",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.cutting_board.carve_tool")));
	public static final Supplier<SoundEvent> BLOCK_CUTTING_BOARD_KNIFE = registerSound("block.cutting_board.knife_cut",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.cutting_board.knife_cut")));

	// Rope Fence Gate
	public static final Supplier<SoundEvent> BLOCK_ROPE_FENCE_GATE_OPEN = registerSound("block.rope_fence_gate.open",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.rope_fence_gate.open")));
	public static final Supplier<SoundEvent> BLOCK_ROPE_FENCE_GATE_CLOSE = registerSound("block.rope_fence_gate.close",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.rope_fence_gate.close")));

	// Cabinet
	public static final Supplier<SoundEvent> BLOCK_CABINET_OPEN = registerSound("block.cabinet.open",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.cabinet.open")));
	public static final Supplier<SoundEvent> BLOCK_CABINET_CLOSE = registerSound("block.cabinet.close",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.cabinet.close")));

	// Skillet
	public static final Supplier<SoundEvent> BLOCK_SKILLET_SIZZLE = registerSound("block.skillet.sizzle",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.skillet.sizzle")));
	public static final Supplier<SoundEvent> BLOCK_SKILLET_ADD_FOOD = registerSound("block.skillet.add_food",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.skillet.add_food")));
	public static final Supplier<SoundEvent> ITEM_SKILLET_ATTACK_STRONG = registerSound("item.skillet.attack.strong",
			() -> new SoundEvent(FARMERS_DELIGHT.path("item.skillet.attack.strong")));
	public static final Supplier<SoundEvent> ITEM_SKILLET_ATTACK_WEAK = registerSound("item.skillet.attack.weak",
			() -> new SoundEvent(FARMERS_DELIGHT.path("item.skillet.attack.weak")));

	// Tomato Bush
	public static final Supplier<SoundEvent> BLOCK_TOMATOES_PICK_TOMATOES = registerSound("block.tomatoes.pick_tomatoes",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.tomatoes.pick_tomatoes")));

	// Food
	public static final Supplier<SoundEvent> BLOCK_FOOD_TAKE_PORTION = registerSound("block.food.take_portion",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.food.take_portion")));
	public static final Supplier<SoundEvent> BLOCK_FOOD_SLICE = registerSound("block.food.slice",
			() -> new SoundEvent(FARMERS_DELIGHT.path("block.food.slice")));

	public static final Supplier<SoundEvent> ENTITY_ROTTEN_TOMATO_THROW = registerSound("entity.rotten_tomato.throw",
			() -> new SoundEvent(FARMERS_DELIGHT.path("entity.rotten_tomato.throw")));
	public static final Supplier<SoundEvent> ENTITY_ROTTEN_TOMATO_HIT = registerSound("entity.rotten_tomato.hit",
			() -> new SoundEvent(FARMERS_DELIGHT.path("entity.rotten_tomato.hit")));

	public static void touch() {

	}
}
