package vectorwing.farmersdelight.common.mixin.refabricated;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.game.ClientboundRecipePacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.RecipeBook;
import net.minecraft.stats.ServerRecipeBook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vectorwing.farmersdelight.common.network.payload.SendRecipeBookValuesPayload;
import vectorwing.farmersdelight.lib.FDRecipeBookTypes;

import java.util.List;

@Mixin(ServerRecipeBook.class)
public abstract class ServerRecipeBookMixin extends RecipeBook {
    @Inject(method = "sendRecipes", at = @At("TAIL"))
    private void fd$sendCookingRecipeValues(ClientboundRecipePacket.State state, ServerPlayer player, List<ResourceLocation> recipes, CallbackInfo ci) {
        ServerPlayNetworking.send(player, new SendRecipeBookValuesPayload(getBookSettings().isOpen(FDRecipeBookTypes.COOKING), getBookSettings().isFiltering(FDRecipeBookTypes.COOKING)));
    }
}
