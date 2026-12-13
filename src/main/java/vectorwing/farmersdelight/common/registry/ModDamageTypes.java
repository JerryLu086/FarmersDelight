package vectorwing.farmersdelight.common.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.FarmersDelight;

public class ModDamageTypes
{
	public static final ResourceKey<DamageSource> STOVE_BURN = ResourceKey.create(Registry., ResourceLocation.fromNamespaceAndPath(FarmersDelight.MOD_ID, "stove_burn"));

	public static DamageSource getSimpleDamageSource(Level level, ResourceKey<DamageSource> type) {
		return new DamageSource(level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(type));
	}

	public static void bootstrapDamageTypes(BootstrapContext<DamageType> context) {
		context.register(STOVE_BURN, new DamageType(
				"farmersdelight.stove",
				DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER,
				0.1f,
				DamageEffects.BURNING
		));
	}
}
