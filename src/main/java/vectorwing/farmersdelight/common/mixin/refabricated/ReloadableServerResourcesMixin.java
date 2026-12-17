package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.commands.Commands.CommandSelection;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.server.ReloadableServerResources;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.lib.TagUtils;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Mixin(ReloadableServerResources.class)
public abstract class ReloadableServerResourcesMixin {

    // @Inject(method = "loadResources", at = @At(value = "HEAD"))
    // private static <T> void fd$setLootTableAccess(ResourceManager resourceManager, Frozen frozen,
	// 													   CommandSelection commandSelection, int i, Executor executor, Executor executor2,
	// 													   CallbackInfoReturnable<CompletableFuture<ReloadableServerResources>> cir) {
    //     if (lootDataType != LootDataType.TABLE)
    //         return;
	//
    //     TagUtils.setLootTableResourceManager(resourceManager);
    // }

    // @Inject(method = "method_58288", at = @At("RETURN"))
    // private static void enchiridion$clearLootTableAccess(LayeredRegistryAccess layeredRegistryAccess, List list, CallbackInfoReturnable<LayeredRegistryAccess> cir) {
    //     TagUtils.resetEarlyTagCollections();
    // }
}