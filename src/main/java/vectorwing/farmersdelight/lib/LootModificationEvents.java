package vectorwing.farmersdelight.lib;

import net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags;
import net.minecraft.advancements.critereon.*;
import net.minecraft.advancements.critereon.EntityEquipmentPredicate.Builder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.LootContext.EntityTarget;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.fabricmc.fabric.api.loot.v2.LootTableSource;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tags.ModBlockTags;
import vectorwing.farmersdelight.common.tags.ModItemTags;
import vectorwing.farmersdelight.lib.FDRefabricatedTags.EntityTypes;

import static vectorwing.farmersdelight.lib.Mods.*;

/**
 * Events for modifying vanilla/FD loot tables based on Farmer's Delight's Loot Modifiers.
 * FD loot tables are included for easier upstream merges.
 */
public class LootModificationEvents {

    private static final ResourceLocation BLOCKS_CAKE = MC.path("blocks/cake");
    private static final ResourceLocation BLOCKS_PUMPKIN = MC.path("blocks/pumpkin");
    private static final ResourceLocation BLOCKS_SHORT_GRASS = MC.path("blocks/short_grass");
    private static final ResourceLocation BLOCKS_TALL_GRASS = MC.path("blocks/tall_grass");
    private static final ResourceLocation ENTITIES_CAVE_SPIDER = MC.path("entities/cave_spider");
    private static final ResourceLocation ENTITIES_CHICKEN = MC.path("entities/chicken");
    private static final ResourceLocation ENTITIES_HOGLIN = MC.path("entities/hoglin");
    private static final ResourceLocation ENTITIES_PIG = MC.path("entities/pig");
    private static final ResourceLocation ENTITIES_RABBIT = MC.path("entities/rabbit");
    private static final ResourceLocation ENTITIES_SHULKER = MC.path("entities/shulker");
    private static final ResourceLocation ENTITIES_SPIDER = MC.path("entities/spider");
    private static final ResourceLocation BLOCKS_WHEAT = MC.path("blocks/wheat");

    private static final ResourceLocation BLOCKS_APPLE_PIE = FARMERS_DELIGHT.path("blocks/apple_pie");
    private static final ResourceLocation BLOCKS_CHOCOLATE_PIE = FARMERS_DELIGHT.path("blocks/chocolate_pie");
	private static final ResourceLocation BLOCKS_PUMPKIN_PIE = FARMERS_DELIGHT.path("blocks/pumpkin_pie");
    private static final ResourceLocation BLOCKS_RICE_PANICLES = FARMERS_DELIGHT.path("blocks/rice_panicles");
    private static final ResourceLocation BLOCKS_SANDY_SHRUB = FARMERS_DELIGHT.path("blocks/sandy_shrub");
    private static final ResourceLocation BLOCKS_SWEET_BERRY_CHEESECAKE = FARMERS_DELIGHT.path("blocks/sweet_berry_cheesecake");

    public static final ResourceLocation FD_ABANDONED_MINESHAFT = FARMERS_DELIGHT.path("chests/fd_abandoned_mineshaft");
    public static final ResourceLocation FD_BASTION_HOGLIN_STABLE = FARMERS_DELIGHT.path("chests/fd_bastion_hoglin_stable");
    public static final ResourceLocation FD_BASTION_TREASURE = FARMERS_DELIGHT.path("chests/fd_bastion_treasure");
    public static final ResourceLocation FD_END_CITY_TREASURE = FARMERS_DELIGHT.path("chests/fd_end_city_treasure");
    public static final ResourceLocation FD_PILLAGER_OUTPOST = FARMERS_DELIGHT.path("chests/fd_pillager_outpost");
    public static final ResourceLocation FD_RUINED_PORTAL = FARMERS_DELIGHT.path("chests/fd_ruined_portal");
    public static final ResourceLocation FD_SHIPWRECK_SUPPLY = FARMERS_DELIGHT.path("chests/fd_shipwreck_supply");
    public static final ResourceLocation FD_SIMPLE_DUNGEON = FARMERS_DELIGHT.path("chests/fd_simple_dungeon");
    public static final ResourceLocation FD_VILLAGE_BUTCHER = FARMERS_DELIGHT.path("chests/fd_village_butcher");
    public static final ResourceLocation FD_VILLAGE_DESERT_HOUSE = FARMERS_DELIGHT.path("chests/fd_village_desert_house");
    public static final ResourceLocation FD_VILLAGE_PLAINS_HOUSE = FARMERS_DELIGHT.path("chests/fd_village_plains_house");
    public static final ResourceLocation FD_VILLAGE_SAVANNA_HOUSE = FARMERS_DELIGHT.path("chests/fd_village_savanna_house");
    public static final ResourceLocation FD_VILLAGE_SNOWY_HOUSE = FARMERS_DELIGHT.path("chests/fd_village_snowy_house");
    public static final ResourceLocation FD_VILLAGE_TAIGA_HOUSE = FARMERS_DELIGHT.path("chests/fd_village_taiga_house");

    public static void init() {
        LootTableEvents.MODIFY.register(LootModificationEvents::modifyTable);
    }

    private static void modifyTable(ResourceManager resourceManager, LootTables lootManager, ResourceLocation id, LootTable.Builder tableBuilder, LootTableSource source) {
		chestLoot(resourceManager, lootManager, id, tableBuilder, source);
        scavengingLoot(resourceManager, lootManager, id, tableBuilder, source);
        slicingLoot(resourceManager, lootManager, id, tableBuilder, source);
        straw(resourceManager, lootManager, id, tableBuilder, source);
    }

    private static void chestLoot(ResourceManager resourceManager, LootTables lootManager, ResourceLocation id, LootTable.Builder tableBuilder, LootTableSource source) {
        if (!Configuration.GENERATE_FD_CHEST_LOOT.get())
			return;

        if (id.equals(BuiltInLootTables.ABANDONED_MINESHAFT))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_ABANDONED_MINESHAFT)));

        if (id.equals(BuiltInLootTables.BASTION_HOGLIN_STABLE))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_BASTION_HOGLIN_STABLE)));

        if (id.equals(BuiltInLootTables.BASTION_TREASURE))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_BASTION_TREASURE)));

        if (id.equals(BuiltInLootTables.END_CITY_TREASURE))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_END_CITY_TREASURE)));

        if (id.equals(BuiltInLootTables.PILLAGER_OUTPOST))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_PILLAGER_OUTPOST)));

        if (id.equals(BuiltInLootTables.RUINED_PORTAL))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_RUINED_PORTAL)));

        if (id.equals(BuiltInLootTables.SHIPWRECK_SUPPLY))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_SHIPWRECK_SUPPLY)));

        if (id.equals(BuiltInLootTables.SIMPLE_DUNGEON))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_SIMPLE_DUNGEON)));

        if (id.equals(BuiltInLootTables.VILLAGE_BUTCHER))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_VILLAGE_BUTCHER)));

        if (id.equals(BuiltInLootTables.VILLAGE_DESERT_HOUSE))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_VILLAGE_DESERT_HOUSE)));

        if (id.equals(BuiltInLootTables.VILLAGE_PLAINS_HOUSE))
			tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_VILLAGE_PLAINS_HOUSE)));

        if (id.equals(BuiltInLootTables.VILLAGE_SAVANNA_HOUSE))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_VILLAGE_SAVANNA_HOUSE)));

        if (id.equals(BuiltInLootTables.VILLAGE_SNOWY_HOUSE))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_VILLAGE_SNOWY_HOUSE)));

        if (id.equals(BuiltInLootTables.VILLAGE_TAIGA_HOUSE))
            tableBuilder.withPool(LootPool.lootPool().add(LootTableReference.lootTableReference(FD_VILLAGE_TAIGA_HOUSE)));
    }

    private static void scavengingLoot(ResourceManager resourceManager, LootTables lootManager, ResourceLocation id, LootTable.Builder tableBuilder, LootTableSource source) {

        // scavenging_feather
        if (id.equals(ENTITIES_CHICKEN)) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Items.FEATHER)
                    .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
                            EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build()
                    )))));
        }

        // scavenging_ham_from_hoglin and scavenging_smoked_ham_from_hoglin
        if (id.equals(ENTITIES_HOGLIN)) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.HAM.get())
                            .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
								Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build()
                            )).and(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().flags(EntityFlagsPredicate.Builder.flags().setOnFire(false).build()))))))
                    .withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.SMOKED_HAM.get())
                            .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
								Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build()
                            )).and(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().flags(EntityFlagsPredicate.Builder.flags().setOnFire(true).build()))))));
        }

        // scavenging_ham_from_pig and scavenging_smoked_ham_from_pig
        if (id.equals(ENTITIES_PIG)) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.HAM.get())
                            .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
								Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build()
                                    )).and(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().flags(EntityFlagsPredicate.Builder.flags().setOnFire(false).build())))
                                    .and(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(0.5F, 0.1F)))))
                    .withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.SMOKED_HAM.get())
                            .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
								Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build()
                            )).and(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().flags(EntityFlagsPredicate.Builder.flags().setOnFire(true).build()))
                                    .and(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(0.5F, 0.1F))))));
        }

        // scavenging_pumpkin
        if (id.equals(BLOCKS_PUMPKIN)) {
            tableBuilder.modifyPools(builder -> builder.conditionally(
                    MatchTool.toolMatches(ItemPredicate.Builder.item()
                            .of(ModItemTags.KNIVES)
                    ).and(MatchTool.toolMatches(ItemPredicate.Builder.item()
                            .hasEnchantment(new EnchantmentPredicate(Enchantments.SILK_TOUCH, MinMaxBounds.Ints.ANY))).invert()
                    ).invert().build())
            ).withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.PUMPKIN_SLICE.get())
                            .when(MatchTool.toolMatches(ItemPredicate.Builder.item()
                                    .of(ModItemTags.KNIVES)
                            ).and(MatchTool.toolMatches(ItemPredicate.Builder.item()
                                    .hasEnchantment(new EnchantmentPredicate(Enchantments.SILK_TOUCH, MinMaxBounds.Ints.ANY))).invert()
                            )).apply(SetItemCountFunction.setCount(ConstantValue.exactly(4.0F)))));
        }

        // scavenging_leather
        if (id.getPath().startsWith("entities/")) {
            var entityType = Registry.ENTITY_TYPE.getOptional(new ResourceLocation(id.getNamespace(), id.getPath().substring("entities/".length())));
            // Make sure we only add to the necessary entity loot tables by loading the tag early.
            // Otherwise, you'd be modifying every entity with a condition that's never true, which seems like a no-no.
            // TODO: Figure out if we need to even load the tag early or if we should modify no matter what with a `this` entity property.
			if (entityType.isPresent() && EarlyTagLoader.isTaggedWith(entityType.get(), EntityTypes.DROPS_LEATHER, Registry.ENTITY_TYPE, resourceManager)) {
                tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Items.LEATHER)
                        .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
                                EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build())))));
            }
        }

        // scavenging_rabbit_hide
        if (id.equals(ENTITIES_RABBIT)) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Items.RABBIT_HIDE)
                    .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
                            EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build())))));
        }

        // scavenging_shulker_shell
        if (id.equals(ENTITIES_SHULKER)) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Items.SHULKER_SHELL)
                    .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
                            EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build())))));
        }

        // scavenging_shulker_shell
        // if (id.equals(ENTITIES_SHULKER)) {
        //     tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Items.SHULKER_SHELL)/*
        //             .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
        //                     EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build())))*/));
        // }

		if (id.equals(ENTITIES_SHULKER)) {
			tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Items.GLOW_ITEM_FRAME)
																  .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
																	  EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ConventionalItemTags.AXES).build()).build())))));
		}

		// scavenging_shulker_shell
		// if (id.equals(ENTITIES_SHULKER)) {
		// 	tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Items.SHULKER_SHELL)/*
        //             .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
        //                     EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build())))*/));
		// }

        // scavenging_string
        // TODO: Figure out if this needs a tag similar to the Drops Leather tag.
        if (id.equals(ENTITIES_SPIDER) || id.equals(ENTITIES_CAVE_SPIDER)) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Items.STRING)
                    .when(LootItemEntityPropertyCondition.hasProperties(EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
                            EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModItemTags.KNIVES).build()).build())))));
        }
    }

    private static void slicingLoot(ResourceManager resourceManager, LootTables lootManager, ResourceLocation id, LootTable.Builder tableBuilder, LootTableSource source) {
        // slicing_apple_pie
        if (id.equals(BLOCKS_APPLE_PIE))
            pastrySlicing(tableBuilder, ModBlocks.APPLE_PIE.get(), ModItems.APPLE_PIE_SLICE.get(), PieBlock.BITES, 4);
        // slicing_cake
        if (id.equals(BLOCKS_CAKE))
            pastrySlicing(tableBuilder, Blocks.CAKE, ModItems.CAKE_SLICE.get(), CakeBlock.BITES, 7);
        // slicing_candle_cake
        if (id.getPath().startsWith("blocks/")) {
			var block = Registry.BLOCK.getOptional(new ResourceLocation(id.getNamespace(), id.getPath().substring("blocks/".length())));
            if (block.isPresent() && EarlyTagLoader.isTaggedWith(block.get(), ModBlockTags.DROPS_CAKE_SLICE, Registry.BLOCK, resourceManager)) {
                tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.CAKE_SLICE.get()).apply(SetItemCountFunction.setCount(ConstantValue.exactly(7.0F)))
                        .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(ModItemTags.KNIVES)))));
            }
        }
        // slicing_chocolate_pie
        if (id.equals(BLOCKS_CHOCOLATE_PIE))
            pastrySlicing(tableBuilder, ModBlocks.CHOCOLATE_PIE.get(), ModItems.CHOCOLATE_PIE_SLICE.get(), PieBlock.BITES, 4);
		// slicing_pumpkin_pie
		if (id.equals(BLOCKS_PUMPKIN_PIE))
			pastrySlicing(tableBuilder, ModBlocks.PUMPKIN_PIE.get(), ModItems.PUMPKIN_PIE_SLICE.get(), PieBlock.BITES, 4);
		// slicing_sweet_berry_cheesecake
        if (id.equals(BLOCKS_SWEET_BERRY_CHEESECAKE))
            pastrySlicing(tableBuilder, ModBlocks.SWEET_BERRY_CHEESECAKE.get(), ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get(), PieBlock.BITES, 4);
    }

    public static void pastrySlicing(LootTable.Builder tableBuilder, Block block, ItemLike slice, IntegerProperty property, int maxValue) {
        tableBuilder.modifyPools(builder -> builder.when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(ModItemTags.KNIVES)).invert()));
        for (int value : property.getPossibleValues()) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(slice).apply(SetItemCountFunction.setCount(ConstantValue.exactly(maxValue - value))))
                    .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(ModItemTags.KNIVES))
                            .and(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                                    .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(property, value)))));
        }
    }

    private static void straw(ResourceManager resourceManager, LootTables lootManager, ResourceLocation id, LootTable.Builder tableBuilder, LootTableSource source) {
        if (id.equals(BLOCKS_SHORT_GRASS) || id.equals(BLOCKS_TALL_GRASS))
            strawChance02(tableBuilder);
        if (id.equals(BLOCKS_SANDY_SHRUB))
            strawChance03(tableBuilder);
        if (id.equals(BLOCKS_RICE_PANICLES))
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.STRAW.get())
                    .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(ModItemTags.STRAW_HARVESTERS))
                            .and(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.RICE_CROP_PANICLES.get())
																	.setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CropBlock.AGE, 3))))));
        if (id.equals(BLOCKS_WHEAT))
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.STRAW.get())
                    .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(ModItemTags.STRAW_HARVESTERS))
                            .and(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.WHEAT)
                                    .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CropBlock.AGE, 7))))));
    }

    public static void strawChance02(LootTable.Builder tableBuilder) {
        tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.STRAW.get())
                .when(LootItemRandomChanceCondition.randomChance(0.3F)
                        .and(MatchTool.toolMatches(ItemPredicate.Builder.item().of(ModItemTags.STRAW_HARVESTERS))))));
    }

    public static void strawChance03(LootTable.Builder tableBuilder) {
        tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.STRAW.get())
				.when(LootItemRandomChanceCondition.randomChance(0.3F)
						.and(MatchTool.toolMatches(ItemPredicate.Builder.item().of(ModItemTags.STRAW_HARVESTERS))))));
    }
}
