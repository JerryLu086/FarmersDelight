package vectorwing.farmersdelight.common.registry;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.Mods.*;

public class ModCreativeTabs {
    public static final Supplier<CreativeModeTab> TAB_FARMERS_DELIGHT =
		() -> FabricItemGroupBuilder.create(FARMERS_DELIGHT.path(FARMERS_DELIGHT.id))
                    .icon(() -> new ItemStack(ModBlocks.STOVE.get()))
                    .appendItems(list -> ModItems.CREATIVE_TAB_ITEMS.forEach(item -> list.add(item.get().getDefaultInstance())))
                    .build();

    public static void touch() {

    }
}
