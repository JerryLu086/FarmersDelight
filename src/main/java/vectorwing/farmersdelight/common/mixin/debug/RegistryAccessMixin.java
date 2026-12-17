package vectorwing.farmersdelight.common.mixin.debug;

import net.minecraft.core.RegistryAccess;
import net.minecraft.core.RegistryAccess.RegistryData;
import net.minecraft.resources.RegistryLoader.Bound;
import com.mojang.serialization.DynamicOps;
import vectorwing.farmersdelight.FarmersDelight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.google.gson.JsonElement;

@Mixin(RegistryAccess.class)
public interface RegistryAccessMixin {
	@Inject(method = "readRegistry", at = @At("HEAD"))
	private static <E> void readRegistry(DynamicOps<JsonElement> dynamicOps, Bound bound, RegistryData<E> registryData, CallbackInfo ci) {
		// FarmersDelight.LOGGER.info("Key: {}, Codec class: {}", registryData.key(), registryData.codec().getClass().getName());
	}
}
