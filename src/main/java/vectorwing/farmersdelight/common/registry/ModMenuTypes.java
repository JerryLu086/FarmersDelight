package vectorwing.farmersdelight.common.registry;

import net.minecraft.world.inventory.MenuType;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import vectorwing.farmersdelight.common.block.entity.container.CookingPotMenu;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModMenuTypes {

    public static final Supplier<MenuType<CookingPotMenu>> COOKING_POT = registerMenu("cooking_pot", () -> new ExtendedScreenHandlerType<>(CookingPotMenu::new));

    public static void touch() {

    }
}
