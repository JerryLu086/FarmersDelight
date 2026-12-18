package vectorwing.farmersdelight.lib;

import net.minecraft.resources.ResourceLocation;
import net.fabricmc.loader.api.FabricLoader;
import vectorwing.farmersdelight.FarmersDelight;

import java.util.List;

// You wouldn't know how lazy I actually am.
public enum Mods {

	FARMERS_DELIGHT(FarmersDelight.MOD_ID),
	MC("minecraft"),
	COMMON("c"),
    CREATE("create"),
	CCAA("createaddition"),
	QUARK("quark"),
	SUPPLEMENTARIES("supplementaries"),
	AUTUMNITY("autumnity"),
	HEPHAESTUS("tconstruct"),
	MOD_MENU("modmenu"),
	REI("roughlyenoughitems"),

    ;

    public final String id;
	public final boolean loaded;

    Mods(String id) {
        this.id = id;
		this.loaded = FabricLoader.getInstance().isModLoaded(id);
    }

    public ResourceLocation path(String path) {
        return new ResourceLocation(this.id, path);
    }

    public static boolean checkLoaded(List<String> mods) {
        return checkLoaded(mods.toArray(String[]::new));
    }

    public static boolean checkLoaded(String... mods) {
        for (String mod : mods) {
            if (!FabricLoader.getInstance().isModLoaded(mod))
                return false;
        }
        return true;
    }

    public static boolean checkLoaded(Mods... mods) {
        for (Mods mod : mods) {
            if (!mod.loaded)
                return false;
        }
        return true;
    }
}
