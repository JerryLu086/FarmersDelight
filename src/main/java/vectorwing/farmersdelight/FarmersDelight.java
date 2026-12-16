package vectorwing.farmersdelight;

import jerrylu086.backporting_lib.config.Configurator;
import net.fabricmc.api.ModInitializer;
import vectorwing.farmersdelight.common.CommonSetup;
import vectorwing.farmersdelight.common.ConfigObject;
import vectorwing.farmersdelight.common.block.CuttingBoardBlock;
import vectorwing.farmersdelight.common.block.RichSoilBlock;
import vectorwing.farmersdelight.common.block.entity.CabinetBlockEntity;
import vectorwing.farmersdelight.common.block.entity.CookingPotBlockEntity;
import vectorwing.farmersdelight.common.block.entity.CuttingBoardBlockEntity;
import vectorwing.farmersdelight.common.event.VillagerEvents;
import vectorwing.farmersdelight.common.item.DogFoodItem;
import vectorwing.farmersdelight.common.item.HorseFeedItem;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.networking.ModNetworking;
import vectorwing.farmersdelight.common.registry.*;
import vectorwing.farmersdelight.common.world.VillageStructures;
import vectorwing.farmersdelight.lib.CanItemPerformAbility;
import vectorwing.farmersdelight.lib.CompostableHelper;
import vectorwing.farmersdelight.lib.datamap.RefabricatedDataMapReloadListener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FarmersDelight implements ModInitializer {

	public static final String MOD_ID = "farmersdelight";
	public static final Logger LOGGER = LogManager.getLogger();

	@Override
	public void onInitialize() {
		// Configuration.touch();
		Configurator.registerData(MOD_ID + "-common", () -> ConfigObject.LOCAL_FILE, () -> ConfigObject.INSTANCE);

		ModSounds.touch();
		ModBlocks.touch();
		ModItems.touch();
		ModEnchantments.touch();
		ModEffects.touch();
		ModParticleTypes.touch();
		ModEntityTypes.touch();
		ModBlockEntityTypes.touch();
		ModMenuTypes.touch();
		ModRecipeTypes.touch();
		ModRecipeSerializers.touch();
		ModBiomeFeatures.touch();
		ModAdvancements.touch();
		// ModPlacementModifiers.touch();
		ModLootFunctions.touch();
		ModCreativeTabs.touch();

		VillageStructures.init();
		// CommonModBusEvents.init();
		VillagerEvents.init();

		CommonSetup.init();

		// new stuff
		// VanillaCrateEnabledCondition.init();
		CanItemPerformAbility.init();
		// LootModificationEvents.init();
		ModBiomeModifiers.init();

		// FIXME FIXME FIXME FIXME FIXME

		CabinetBlockEntity.init();
		CookingPotBlockEntity.init();
		CuttingBoardBlock.init();
		CuttingBoardBlockEntity.init();

		// FIXME FIXME FIXME FIXME FIXME

		DogFoodItem.init();
		HorseFeedItem.init();
		KnifeItem.init();
		ModNetworking.init();
		RichSoilBlock.init();
		// ItemAbilityIngredient.touch();

		CompostableHelper.apply();
		RefabricatedDataMapReloadListener.init();
	}
}
