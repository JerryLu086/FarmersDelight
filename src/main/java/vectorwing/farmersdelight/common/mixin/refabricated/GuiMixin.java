package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vectorwing.farmersdelight.client.gui.HUDOverlays;

@Mixin(value = Gui.class, priority = 999) // Before AppleSkin
public abstract class GuiMixin {
    @Unique
    private DeltaTracker fd$deltaTracker;

    @Inject(method = "renderHotbarAndDecorations", at = @At("HEAD"))
    private void fd$captureDeltaTracker(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        fd$deltaTracker = deltaTracker;
    }

    @Inject(method = "renderHotbarAndDecorations", at = @At("TAIL"))
    private void fd$clearDeltaTracker(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        fd$deltaTracker = null;
    }

    @Inject(method = "renderFood", at = @At("TAIL"))
    private void fd$renderNourishment(GuiGraphics guiGraphics, Player player, int y, int x, CallbackInfo ci) {
        HUDOverlays.NourishmentOverlay.INSTANCE.render(guiGraphics, fd$deltaTracker);
    }
}
