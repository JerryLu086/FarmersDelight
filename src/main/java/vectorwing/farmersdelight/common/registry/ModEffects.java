package vectorwing.farmersdelight.common.registry;

import net.minecraft.world.effect.MobEffect;
import vectorwing.farmersdelight.common.effect.NourishmentEffect;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModEffects {

	public static final Supplier<MobEffect> NOURISHMENT = registerEffect("nourishment", () -> new NourishmentEffect());

	public static void touch() {

	}
}
