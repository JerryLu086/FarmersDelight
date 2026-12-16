package vectorwing.farmersdelight.common;

import net.fabricmc.loader.api.FabricLoader;
import jerrylu086.backporting_lib.config.Configurator;
import jerrylu086.backporting_lib.config.Configurator.ClientValue;
import blue.endless.jankson.Comment;
import blue.endless.jankson.Jankson;
import blue.endless.jankson.JsonObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.common.collect.ImmutableList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ConfigObject {

	public static final Logger LOGGER = LoggerFactory.getLogger("Farmer's Delight: Rotten Tomato Edition - Config");

	public static final Jankson JANKSON;
	public static final Path PATH;
	public static ConfigObject LOCAL_FILE;
	public static ConfigObject INSTANCE;

	static {
		JANKSON = Jankson.builder().build();
		PATH = FabricLoader.getInstance().getConfigDir().resolve("farmersdelight.json5");
		load();
		INSTANCE = Configurator.copyOver(new ConfigObject(), LOCAL_FILE);
	}

	public static void load() {
		if (Files.exists(PATH)) {
			try {
				JsonObject configJson = JANKSON.load(PATH.toFile());
				LOCAL_FILE = JANKSON.fromJson(configJson, ConfigObject.class);
			} catch (Exception e) {
				LOGGER.error("Error loading config for Farmer's Delight!", e);
				LOCAL_FILE = new ConfigObject();
			}
		} else {
			LOGGER.info("Creating new config file for Farmer's Delight.");
			LOCAL_FILE = new ConfigObject();
		}
		save();
	}

	public static void save() {
		try {
			Files.writeString(PATH, JANKSON.toJson(LOCAL_FILE).toJson(true, true));
		} catch (Exception e) {
			LOGGER.error("Error saving config for Farmer's Delight!", e);
		}
	}

	public Common common = new Common();

	public static class Common {

		public Settings settings = new Settings();

		public static class Settings {
			@Comment("If enabled, Novice and Apprentice Farmer villagers will have a chance to buy crops from this mod.")
			public boolean enableFarmerFDTrades = true;
			@Comment("If enabled, players will be able to reel back rope, bottom to top, when sneak-using with an empty hand on them.")
			public boolean enableWanderingTraderFDTrades = true;
			@Comment("If enabled, players will be able to reel back rope, bottom to top, when sneak-using with an empty hand on them.")
			public boolean enableRopeReeling = true;
			@Comment("""
				A list of dye colors that, when used as the background color of a Canvas Sign, should default to white text when placed.
				Dyes: ["white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"]""")
			public List<String> canvasSignDarkBackgroundList = ImmutableList.of("gray", "purple", "blue", "brown", "green", "red", "black");
		}

		public Farming farming = new Farming();

		public static class Farming {
			@Comment("The chance (in decimal percentage) of Rich Soil providing a bone meal boost to a crop planted on it. Set to 0.0 to disable.")
			public double richSoilBoostChance = 0.2;
			@Comment("""
				If enabled, tomato crops will be able to climb any rope tagged as farmersdelight:ropes. If disabled, this will be restricted to this mod's rope only.
				Beware: this will convert these blocks into the block specified in defaultTomatoVineRope.""")
			public boolean enableTomatoVineClimbingTaggedRopes = true;
			@Comment("Which rope should Tomato Vines leave behind when broken?")
			public String defaultTomatoVineRope = "farmersdelight:rope";
		}

		public Crafting crafting = new Crafting();

		public static class Crafting {
			@Comment("If enabled, the Cooking Pot will provide a Recipe Book on its interface, similar to the one on Crafting Tables and Furnaces.")
			public boolean enableCookingPotRecipeBook = true;
			@Comment("If enabled, storage crates (3x3) for vanilla crops (similar to Quark and Thermal Cultivation) will become craftable.")
			public boolean enableVanillaCropCrates = true;
			@Comment("How much (in decimal percentage) should each level of Fortune increase the odds of obtaining rare results on the Cutting Board? Set to 0.0 to disable.")
			public double cuttingBoardFortuneBonus = 0.1;
		}

		public Overrides overrides = new Overrides();

		public static class Overrides {

			@Comment("If enabled, soups and stews from Minecraft will grant Nourishment when eaten, similar to meals from this mod.")
			public boolean enableVanillaSoupExtraEffects = true;
			@Comment("If enabled, Rabbit Stew will be given improved food stats, to match its crafting cost.")
			public boolean enableRabbitStewBuff = true;
			@Comment("If enabled, Pumpkin Pie will require the user to sneak to place it down as a block.")
			public boolean enablePumpkinPieSneakToPlace = false;
			@Comment("If enabled, the Dispenser will be able to operate a Cutting Board in front of itself, using stored items as cutting tools.")
			public boolean enableCuttingBoardDispenserBehavior = true;

			public StackSize stackSize = new StackSize();

			public static class StackSize {
				@Comment("If enabled, any BowlFoodItem in the following list will become stackable to 16, much like Farmer's Delight's meals.")
				public boolean enableStackableSoupItems = true;
				@Comment("List of targeted food items. They must extend the BowlFoodItem class in code to be affected. Defaults to vanilla soups and stews.")
				public List<String> soupItemList = ImmutableList.of("minecraft:mushroom_stew", "minecraft:beetroot_soup", "minecraft:rabbit_stew");
			}
		}

		public World world = new World();

		public static class World {
			@Comment("If enabled, new loot pools will be added to chest loot across the game, containing items from this mod (ropes, crops, tools etc).")
			public boolean generateFDChestLoot = true;
			@Comment("If enabled, Compost Heaps (structures containing Organic Compost piles) will sometimes generate across Villages.")
			public boolean generateVillageCompostHeaps = true;
			@Comment("If enabled, crops from Farmer's Delight will sometimes replace standard crops in village farm plots.")
			public boolean generateFDCropsOnVillageFarms = true;
		}

		public Debug debug = new Debug();

		public static class Debug {
			@Comment("""
				Tomato crops hanging on rope will force-place a Rope block when broken. Due to technical limitations, this affects things such as commands, making them fail to 'setblock' at first.
				Disable this if this block is preventing you from editing a region in creative or with commands. For normal gameplay, I recommend leaving this enabled.""")
			public boolean enableTomatoRopePermanence = true;
		}
	}

	@ClientValue
	public Client client = new Client();

	public static class Client {
		@Comment("If enabled, a gilded overlay will be shown over the food meter when the player has the Nourishment effect.")
		public boolean enableNourishmentHungerOverlay = true;
		@Comment("If enabled, food items will display tooltips showing which effects they grant when eaten, if any. Applies to foods from both Minecraft and this mod.")
		public boolean enableFoodEffectTooltip = true;
	}
}
