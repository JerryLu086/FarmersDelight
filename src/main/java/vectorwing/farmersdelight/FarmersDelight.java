package vectorwing.farmersdelight;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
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
import vectorwing.farmersdelight.common.world.WildCropGeneration;
import vectorwing.farmersdelight.lib.CanItemPerformAbility;
import vectorwing.farmersdelight.lib.CompostableHelper;
import vectorwing.farmersdelight.lib.LootModificationEvents;
import vectorwing.farmersdelight.lib.datamap.RefabricatedDataMapReloadListener;
import jerrylu086.backporting_lib.config.Configurator;
import jerrylu086.backporting_lib.item.CreativeModeTabHelper;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FarmersDelight implements ModInitializer {

	public static final String MOD_ID = "farmersdelight";
	public static final Logger LOGGER = LogManager.getLogger();

	public static final CreativeModeTab CREATIVE_TAB =
		CreativeModeTabHelper.create(MOD_ID, () -> new ItemStack(ModItems.STOVE.get()));

	@Override
	public void onInitialize() {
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
		ModPlacementModifiers.touch();
		ModLootFunctions.touch();
		ModLootConditions.touch();

		VillageStructures.init();
		VillagerEvents.init();

		CommonSetup.init();

		CanItemPerformAbility.init();
		LootModificationEvents.init();
		WildCropGeneration.init();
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

		RefabricatedDataMapReloadListener.init();
	}
}
