package vectorwing.farmersdelight.common.mixin.refabricated;

import vectorwing.farmersdelight.lib.TagUtils;

/**
 * @see TagUtils
 */
// @Mixin(ReloadableServerRegist.class)
public abstract class ReloadableServerRegistriesMixin {
    // @Inject(method = "method_58276", at = @At(value = "HEAD"))
    // private static <T> void enchiridion$setLootTableAccess(RegistryOps registryOps, ResourceManager resourceManager, Executor executor, LootDataType<T> lootDataType, CallbackInfoReturnable<CompletableFuture> cir) {
    //     if (lootDataType != LootDataType.TABLE)
    //         return;
	//
    //     TagUtils.setLootTableResourceManager(resourceManager);
    // }
	//
    // @Inject(method = "method_58288", at = @At("RETURN"))
    // private static void enchiridion$clearLootTableAccess(LayeredRegistryAccess layeredRegistryAccess, List list, CallbackInfoReturnable<LayeredRegistryAccess> cir) {
    //     TagUtils.resetEarlyTagCollections();
    // }
}