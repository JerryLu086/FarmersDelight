package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.server.ReloadableServerResources;
import vectorwing.farmersdelight.lib.EarlyTagLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import java.util.concurrent.CompletableFuture;

@Mixin(ReloadableServerResources.class)
public abstract class ReloadableServerResourcesMixin {
    @ModifyReturnValue(method = "loadResources", at = @At(value = "TAIL"))
    private static <T> CompletableFuture<ReloadableServerResources> fd$resetEarlyTagCache(CompletableFuture<ReloadableServerResources> original) {
        EarlyTagLoader.clearCache();
		return original;
    }
}