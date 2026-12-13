package vectorwing.farmersdelight;

import net.minecraft.resources.ResourceLocation;
import net.fabricmc.api.ModInitializer;
import vectorwing.farmersdelight.common.CommonSetup;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.block.CuttingBoardBlock;
import vectorwing.farmersdelight.common.block.RichSoilBlock;
import vectorwing.farmersdelight.common.block.entity.CabinetBlockEntity;
import vectorwing.farmersdelight.common.block.entity.CookingPotBlockEntity;
import vectorwing.farmersdelight.common.block.entity.CuttingBoardBlockEntity;
import vectorwing.farmersdelight.common.crafting.condition.VanillaCrateEnabledCondition;
import vectorwing.farmersdelight.common.crafting.ingredient.ItemAbilityIngredient;
import vectorwing.farmersdelight.common.event.CommonModBusEvents;
import vectorwing.farmersdelight.common.event.VillagerEvents;
import vectorwing.farmersdelight.common.item.DogFoodItem;
import vectorwing.farmersdelight.common.item.HorseFeedItem;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.network.ModNetworking;
import vectorwing.farmersdelight.common.registry.*;
import vectorwing.farmersdelight.common.world.VillageStructures;
import vectorwing.farmersdelight.lib.CanItemPerformAbility;
import vectorwing.farmersdelight.lib.CompostableHelper;
import vectorwing.farmersdelight.lib.LootModificationEvents;
import vectorwing.farmersdelight.lib.datamap.RefabricatedDataMapReloadListener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FarmersDelight implements ModInitializer {

	public static final String MOD_ID = "farmersdelight";
	public static final Logger LOGGER = LogManager.getLogger();

	public static ResourceLocation res(String name) {
		return new ResourceLocation(MOD_ID, name);
	}

	@Override
	public void onInitialize() {
		Configuration.touch();

		ModSounds.touch();
		ModBlocks.touch();
		ModItems.touch();
		ModEffects.touch();
		ModParticleTypes.touch();
		ModDataComponents.touch();
		ModEntityTypes.touch();
		ModBlockEntityTypes.touch();
		ModMenuTypes.touch();
		ModRecipeTypes.touch();
		ModRecipeSerializers.touch();
		ModBiomeFeatures.touch();
		ModAdvancements.touch();
		ModPlacementModifiers.touch();
		ModLootFunctions.touch();
		ModCreativeTabs.touch();

		VillageStructures.init();
		CommonModBusEvents.init();
		VillagerEvents.init();

		RegistryAliases.addRegistryAliases();

		CommonSetup.init();

		// new stuff
		VanillaCrateEnabledCondition.init();
		CanItemPerformAbility.init();
		LootModificationEvents.init();
		ModBiomeModifiers.init();
		CabinetBlockEntity.init();
		CookingPotBlockEntity.init();
		CuttingBoardBlock.init();
		CuttingBoardBlockEntity.init();
		DogFoodItem.init();
		HorseFeedItem.init();
		KnifeItem.init();
		ModNetworking.init();
		RichSoilBlock.init();
		ItemAbilityIngredient.touch();

		CompostableHelper.apply();
		RefabricatedDataMapReloadListener.init();
	}
}
