package vectorwing.farmersdelight.common.registry;

import net.minecraft.core.particles.SimpleParticleType;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.lib.RegistryHelper.*;

public class ModParticleTypes {

	public static final Supplier<SimpleParticleType> STAR = registerParticle("star",
			() -> FabricParticleTypes.simple(true));
	public static final Supplier<SimpleParticleType> STEAM = registerParticle("steam",
			() -> FabricParticleTypes.simple(true));
	public static final Supplier<SimpleParticleType> SPARKLE = registerParticle("sparkle",
			() -> FabricParticleTypes.simple(true));

    public static void touch() {

    }
}
