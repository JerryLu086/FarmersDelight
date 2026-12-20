package vectorwing.farmersdelight.data.tags;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.ItemTagProvider;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tags.CommonTags;
import vectorwing.farmersdelight.common.tags.ConventionalTags;
import vectorwing.farmersdelight.common.tags.ModBlockTags;
import vectorwing.farmersdelight.common.tags.ModItemTags;
import jerrylu086.backporting_lib.tags.LibraryItemTags;

import static vectorwing.farmersdelight.lib.Mods.*;

public class ItemTagGen extends ItemTagProvider {

    public ItemTagGen(FabricDataGenerator dataGenerator, BlockTagProvider blockTagProvider) {
        super(dataGenerator, blockTagProvider);
    }

    @Override
    protected void generateTags() {
		generateVanilla();
		generateCommon();
		generateModded();
		generateCompat();
	}

	// So sad
	private void generateVanilla() {
		getOrCreateTagBuilder(ItemTags.TALL_FLOWERS).add(ModItems.WILD_RICE.get());
		getOrCreateTagBuilder(ItemTags.PIGLIN_LOVED).add(ModItems.GOLDEN_KNIFE.get());
		getOrCreateTagBuilder(ItemTags.SIGNS).addTag(ModItemTags.CANVAS_SIGNS);
		copy(BlockTags.SMALL_FLOWERS, ItemTags.SMALL_FLOWERS);
		getOrCreateTagBuilder(LibraryItemTags.Vanilla.VILLAGER_PLANTABLE_SEEDS)
			.add(ModItems.CABBAGE_SEEDS.get())
			.add(ModItems.TOMATO_SEEDS.get())
			.add(ModItems.ONION.get())
		;

		getOrCreateTagBuilder(LibraryItemTags.Vanilla.MEAT)
			.add(ModItems.MINCED_BEEF.get())
			.add(ModItems.BEEF_PATTY.get())
			.add(ModItems.CHICKEN_CUTS.get())
			.add(ModItems.COOKED_CHICKEN_CUTS.get())
			.add(ModItems.BACON.get())
			.add(ModItems.COOKED_BACON.get())
			.add(ModItems.MUTTON_CHOPS.get())
			.add(ModItems.COOKED_MUTTON_CHOPS.get())
			.add(ModItems.HAM.get())
			.add(ModItems.SMOKED_HAM.get())
			.add(ModItems.DOG_FOOD.get())

		;

		getOrCreateTagBuilder(LibraryItemTags.Vanilla.CAT_FOOD)
			.add((ModItems.SALMON_SLICE.get()))
			.add((ModItems.COD_SLICE.get()))

		;

		getOrCreateTagBuilder(LibraryItemTags.Vanilla.CHICKEN_FOOD)
			.add(ModItems.CABBAGE_SEEDS.get())
			.add(ModItems.TOMATO_SEEDS.get())
			.add(ModItems.RICE.get())

		;

		getOrCreateTagBuilder(LibraryItemTags.Vanilla.PIG_FOOD)
			.add(ModItems.CABBAGE.get())
			.add(ModItems.TOMATO.get())

		;

		getOrCreateTagBuilder(LibraryItemTags.Vanilla.RABBIT_FOOD)
			.add(ModItems.CABBAGE.get())

		;

		getOrCreateTagBuilder(LibraryItemTags.Vanilla.PARROT_FOOD)
			.add(ModItems.CABBAGE_SEEDS.get())
			.add(ModItems.TOMATO_SEEDS.get())
			.add(ModItems.RICE.get())

		;

		getOrCreateTagBuilder(LibraryItemTags.Vanilla.HORSE_TEMPT_ITEMS)
			.add(ModItems.HORSE_FEED.get())

		;

	}

	private void generateCommon() {

		getOrCreateTagBuilder(CommonTags.Items.MUSHROOMS).add(Items.BROWN_MUSHROOM, Items.RED_MUSHROOM);

		getOrCreateTagBuilder(CommonTags.Items.CROPS_CABBAGE).add(ModItems.CABBAGE.get(), ModItems.CABBAGE_LEAF.get());
		getOrCreateTagBuilder(CommonTags.Items.CROPS_ONION).add(ModItems.ONION.get());
		getOrCreateTagBuilder(CommonTags.Items.CROPS_TOMATO).add(ModItems.TOMATO.get());
		getOrCreateTagBuilder(CommonTags.Items.CROPS_RICE).add(ModItems.RICE.get());

		getOrCreateTagBuilder(CommonTags.Items.FOODS_VEGETABLE).add(ModItems.ONION.get(), ModItems.TOMATO.get(), Items.CARROT, Items.BEETROOT, Items.GOLDEN_CARROT, Items.POTATO);
		getOrCreateTagBuilder(CommonTags.Items.FOODS_CABBAGE).add(ModItems.CABBAGE.get(), ModItems.CABBAGE_LEAF.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_TOMATO).add(ModItems.TOMATO.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_ONION).add(ModItems.ONION.get());

		getOrCreateTagBuilder(CommonTags.Items.FOODS_DOUGH_WHEAT).add(ModItems.WHEAT_DOUGH.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_DOUGH).forceAddTag(CommonTags.Items.FOODS_DOUGH_WHEAT);
		getOrCreateTagBuilder(CommonTags.Items.CROPS_GRAIN).add(Items.WHEAT, ModItems.RICE.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_PASTA).add(ModItems.RAW_PASTA.get());
		tag(CommonTags.Items.FOODS_LEAFY_GREEN).addTag(CommonTags.Items.FOODS_CABBAGE);

		getOrCreateTagBuilder(CommonTags.Items.FOODS_RAW_MEAT)
			.addTag(CommonTags.Items.FOODS_RAW_BACON)
			.addTag(CommonTags.Items.FOODS_RAW_BEEF)
			.addTag(CommonTags.Items.FOODS_RAW_CHICKEN)
			.addTag(CommonTags.Items.FOODS_RAW_PORK)
			.addTag(CommonTags.Items.FOODS_RAW_MUTTON)
			.add(Items.RABBIT);

		getOrCreateTagBuilder(CommonTags.Items.FOODS_RAW_FISH)
			.addTag(CommonTags.Items.FOODS_RAW_COD)
			.addTag(CommonTags.Items.FOODS_RAW_SALMON);
		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_FISH)
			.addTag(CommonTags.Items.FOODS_COOKED_COD)
			.addTag(CommonTags.Items.FOODS_COOKED_SALMON);

		getOrCreateTagBuilder(CommonTags.Items.FOODS_RAW_BACON).add(ModItems.BACON.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_RAW_BEEF).add(Items.BEEF, ModItems.MINCED_BEEF.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_RAW_CHICKEN).add(Items.CHICKEN, ModItems.CHICKEN_CUTS.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_RAW_PORK).add(Items.PORKCHOP).addTag(CommonTags.Items.FOODS_RAW_BACON);
		getOrCreateTagBuilder(CommonTags.Items.FOODS_RAW_MUTTON).add(Items.MUTTON, ModItems.MUTTON_CHOPS.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_RAW_COD).add(Items.COD, ModItems.COD_SLICE.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_RAW_SALMON).add(Items.SALMON, ModItems.SALMON_SLICE.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_SAFE_RAW_FISH).forceAddTag(CommonTags.Items.FOODS_RAW_COD).forceAddTag(CommonTags.Items.FOODS_RAW_SALMON);

		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_MEAT)
			.addTag(CommonTags.Items.FOODS_COOKED_BACON)
			.addTag(CommonTags.Items.FOODS_COOKED_BEEF)
			.addTag(CommonTags.Items.FOODS_COOKED_CHICKEN)
			.addTag(CommonTags.Items.FOODS_COOKED_PORK)
			.addTag(CommonTags.Items.FOODS_COOKED_MUTTON)
			.add(Items.COOKED_RABBIT);

		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_BACON).add(ModItems.COOKED_BACON.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_BEEF).add(Items.COOKED_BEEF, ModItems.BEEF_PATTY.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_CHICKEN).add(Items.COOKED_CHICKEN, ModItems.COOKED_CHICKEN_CUTS.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_PORK).add(Items.COOKED_PORKCHOP).addTag(CommonTags.Items.FOODS_COOKED_BACON);
		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_MUTTON).add(Items.COOKED_MUTTON, ModItems.COOKED_MUTTON_CHOPS.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_COD).add(Items.COOKED_COD, ModItems.COOKED_COD_SLICE.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_SALMON).add(Items.COOKED_SALMON, ModItems.COOKED_SALMON_SLICE.get());
		getOrCreateTagBuilder(CommonTags.Items.FOODS_COOKED_EGG).add(ModItems.FRIED_EGG.get());

		getOrCreateTagBuilder(ConventionalTags.DRINKS_MILK).add(ModItems.MILK_BOTTLE.get());

		getOrCreateTagBuilder(CommonTags.Items.STORAGE_BLOCKS_CARROT).add(ModItems.CARROT_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Items.STORAGE_BLOCKS_POTATO).add(ModItems.POTATO_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Items.STORAGE_BLOCKS_BEETROOT).add(ModItems.BEETROOT_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Items.STORAGE_BLOCKS_CABBAGE).add(ModItems.CABBAGE_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Items.STORAGE_BLOCKS_TOMATO).add(ModItems.TOMATO_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Items.STORAGE_BLOCKS_ONION).add(ModItems.ONION_CRATE.get());
		getOrCreateTagBuilder(CommonTags.Items.STORAGE_BLOCKS_RICE).add(ModItems.RICE_BAG.get());
		getOrCreateTagBuilder(CommonTags.Items.STORAGE_BLOCKS_RICE_PANICLE).add(ModItems.RICE_BALE.get());
		getOrCreateTagBuilder(CommonTags.Items.STORAGE_BLOCKS_STRAW).add(ModItems.STRAW_BALE.get());

		getOrCreateTagBuilder(CommonTags.Items.TOOLS_KNIFE).add(ModItems.FLINT_KNIFE.get(), ModItems.IRON_KNIFE.get(), ModItems.DIAMOND_KNIFE.get(), ModItems.GOLDEN_KNIFE.get(), ModItems.NETHERITE_KNIFE.get());
	}

	private void generateModded() {

		getOrCreateTagBuilder(ModItemTags.SNACKS).add(
			ModItems.MEAT_SKEWER.get(),
			ModItems.VEGETABLE_SKEWER.get(),
			ModItems.COOKED_MEAT_SKEWER.get(),
			ModItems.COOKED_VEGETABLE_SKEWER.get(),
			ModItems.EGG_SANDWICH.get(),
			ModItems.CHICKEN_SANDWICH.get(),
			ModItems.HAMBURGER.get(),
			ModItems.BACON_SANDWICH.get(),
			ModItems.MUTTON_WRAP.get(),
			ModItems.DUMPLINGS.get(),
			ModItems.STUFFED_POTATO.get(),
			ModItems.CABBAGE_ROLLS.get(),
			ModItems.SALMON_ROLL.get(),
			ModItems.COD_ROLL.get(),
			ModItems.KELP_ROLL.get(),
			ModItems.KELP_ROLL_SLICE.get()
		);
		getOrCreateTagBuilder(ModItemTags.MEALS).add(
			Items.MUSHROOM_STEW,
			Items.BEETROOT_SOUP,
			Items.RABBIT_STEW,
			ModItems.MIXED_SALAD.get(),
			ModItems.COOKED_RICE.get(),
			ModItems.BONE_BROTH.get(),
			ModItems.BEEF_STEW.get(),
			ModItems.VEGETABLE_SOUP.get(),
			ModItems.FISH_STEW.get(),
			ModItems.CHICKEN_SOUP.get(),
			ModItems.FRIED_RICE.get(),
			ModItems.PUMPKIN_SOUP.get(),
			ModItems.BAKED_COD_STEW.get(),
			ModItems.NOODLE_SOUP.get(),
			ModItems.ONION_SOUP.get(),
			ModItems.BACON_AND_EGGS.get(),
			ModItems.RATATOUILLE.get(),
			ModItems.STEAK_AND_POTATOES.get(),
			ModItems.PASTA_WITH_MEATBALLS.get(),
			ModItems.PASTA_WITH_MUTTON_CHOP.get(),
			ModItems.MUSHROOM_RICE.get(),
			ModItems.ROASTED_MUTTON_CHOPS.get(),
			ModItems.VEGETABLE_NOODLES.get(),
			ModItems.SQUID_INK_PASTA.get(),
			ModItems.GRILLED_SALMON.get(),
			ModItems.ROAST_CHICKEN.get(),
			ModItems.STUFFED_PUMPKIN.get(),
			ModItems.HONEY_GLAZED_HAM.get(),
			ModItems.SHEPHERDS_PIE.get(),
			ModItems.GLEAMING_SALAD.get()
		);
		getOrCreateTagBuilder(ModItemTags.DRINKS).add(
			ModItems.MILK_BOTTLE.get(),
			ModItems.APPLE_CIDER.get(),
			ModItems.MELON_JUICE.get(),
			ModItems.HOT_COCOA.get()
		);
		getOrCreateTagBuilder(ModItemTags.SWEETS).add(
			Items.CAKE,
			Items.COOKIE,
			ModItems.CAKE_SLICE.get(),
			ModItems.APPLE_PIE_SLICE.get(),
			ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get(),
			ModItems.CHOCOLATE_PIE_SLICE.get(),
			ModItems.PUMPKIN_PIE_SLICE.get(),
			ModItems.SWEET_BERRY_COOKIE.get(),
			ModItems.HONEY_COOKIE.get(),
			ModItems.MELON_POPSICLE.get(),
			ModItems.GLOW_BERRY_CUSTARD.get(),
			ModItems.FRUIT_SALAD.get()
		);
		copy(ModBlockTags.FEASTS, ModItemTags.FEASTS);
		getOrCreateTagBuilder(ModItemTags.PIES).add(
			Items.PUMPKIN_PIE,
			ModItems.APPLE_PIE.get(),
			ModItems.SWEET_BERRY_CHEESECAKE.get(),
			ModItems.CHOCOLATE_PIE.get()
		);
		getOrCreateTagBuilder(ModItemTags.KNIVES).add(ModItems.FLINT_KNIFE.get(), ModItems.IRON_KNIFE.get(), ModItems.DIAMOND_KNIFE.get(), ModItems.GOLDEN_KNIFE.get(), ModItems.NETHERITE_KNIFE.get());
		tag(ModItemTags.KNIFE_ENCHANTABLE).addTag(ModItemTags.KNIVES);
		tag(ModItemTags.STRAW_HARVESTERS).addTag(ModItemTags.KNIVES);
		getOrCreateTagBuilder(ModItemTags.CANVAS_SIGNS)
			.add(ModItems.CANVAS_SIGN.get())
			.add(ModItems.WHITE_CANVAS_SIGN.get())
			.add(ModItems.ORANGE_CANVAS_SIGN.get())
			.add(ModItems.MAGENTA_CANVAS_SIGN.get())
			.add(ModItems.LIGHT_BLUE_CANVAS_SIGN.get())
			.add(ModItems.YELLOW_CANVAS_SIGN.get())
			.add(ModItems.LIME_CANVAS_SIGN.get())
			.add(ModItems.PINK_CANVAS_SIGN.get())
			.add(ModItems.GRAY_CANVAS_SIGN.get())
			.add(ModItems.LIGHT_GRAY_CANVAS_SIGN.get())
			.add(ModItems.CYAN_CANVAS_SIGN.get())
			.add(ModItems.PURPLE_CANVAS_SIGN.get())
			.add(ModItems.BLUE_CANVAS_SIGN.get())
			.add(ModItems.BROWN_CANVAS_SIGN.get())
			.add(ModItems.GREEN_CANVAS_SIGN.get())
			.add(ModItems.RED_CANVAS_SIGN.get())
			.add(ModItems.BLACK_CANVAS_SIGN.get());
		copy(ModBlockTags.CABINETS, ModItemTags.CABINETS);
		copy(ModBlockTags.CABINETS_WOODEN, ModItemTags.CABINETS_WOODEN);

		copy(ModBlockTags.MUSHROOM_COLONIES, ModItemTags.MUSHROOM_COLONIES);

		getOrCreateTagBuilder(ModItemTags.SERVING_CONTAINERS)
			.add(Items.BOWL, Items.GLASS_BOTTLE, Items.BUCKET);
		getOrCreateTagBuilder(ModItemTags.FLAT_ON_CUTTING_BOARD)
			.add(Items.TRIDENT, Items.SPYGLASS)
			.addOptional(SUPPLEMENTARIES.path("quiver"))
			.addOptional(AUTUMNITY.path("turkey"))
			.addOptional(AUTUMNITY.path("cooked_turkey"));
		copy(ModBlockTags.WILD_CROPS, ModItemTags.WILD_CROPS);
	}

	private void generateCompat() {

		getOrCreateTagBuilder(ModItemTags.UPRIGHT_ON_BELT)
			.addTag(ModItemTags.MEALS)
			.addTag(ModItemTags.DRINKS)
			.addTag(ModItemTags.FEASTS)
			.add(ModItems.TOMATO_SAUCE.get())
			.add(ModItems.DOG_FOOD.get())
			.add(ModItems.FRUIT_SALAD.get())
			.add(ModItems.NETHER_SALAD.get())
			.add(ModItems.PIE_CRUST.get())
			.add(ModItems.APPLE_PIE.get())
			.add(ModItems.SWEET_BERRY_CHEESECAKE.get())
			.add(ModItems.CHOCOLATE_PIE.get());

		getOrCreateTagBuilder(ModItemTags.CCAA_PLANT_FOODS)
			.add(ModItems.PUMPKIN_SLICE.get())
			.add(ModItems.ROTTEN_TOMATO.get())
			.add(ModItems.RICE_PANICLE.get());
		getOrCreateTagBuilder(ModItemTags.CCAA_PLANTS)
			.add(ModItems.SANDY_SHRUB.get())
			.add(ModItems.BROWN_MUSHROOM_COLONY.get())
			.add(ModItems.RED_MUSHROOM_COLONY.get());
		// What even is this?
		getOrCreateTagBuilder(ModItemTags.HEPHAESTUS_SEEDS).add(ModItems.ONION.get());
	}

	@Override
	public String getName() {
		return "Farmer's Delight: Tags - Items";
	}
}