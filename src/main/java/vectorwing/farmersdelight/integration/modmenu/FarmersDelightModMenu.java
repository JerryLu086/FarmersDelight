package vectorwing.farmersdelight.integration.modmenu;

import net.minecraft.network.chat.TranslatableComponent;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.lib.mlconfigs.fabric.FabricConfigListScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class FarmersDelightModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new FabricConfigListScreen(FarmersDelight.MOD_ID, ModItems.STOVE.get().getDefaultInstance(),
			new TranslatableComponent(FarmersDelight.MOD_ID), null,
			parent, Configuration.CLIENT_CONFIG, Configuration.COMMON_CONFIG);
    }
}