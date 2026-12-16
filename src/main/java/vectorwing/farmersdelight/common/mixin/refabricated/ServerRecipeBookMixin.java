package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.network.protocol.game.ClientboundRecipePacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.RecipeBook;
import net.minecraft.stats.ServerRecipeBook;
import vectorwing.farmersdelight.common.networking.packets.SendRecipeBookValuesPacket;
import vectorwing.farmersdelight.lib.FDRecipeBookTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ServerRecipeBook.class)
public abstract class ServerRecipeBookMixin extends RecipeBook {
    @Inject(method = "sendRecipes", at = @At("TAIL"))
    private void fd$sendCookingRecipeValues(ClientboundRecipePacket.State state, ServerPlayer player, List<ResourceLocation> recipes, CallbackInfo ci) {
		new SendRecipeBookValuesPacket(getBookSettings().isOpen(FDRecipeBookTypes.COOKING), getBookSettings().isFiltering(FDRecipeBookTypes.COOKING)).send(player);
    }
}
