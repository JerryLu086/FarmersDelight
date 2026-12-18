package vectorwing.farmersdelight.common.mixin.refabricated;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import vectorwing.farmersdelight.common.item.SkilletItem;
import vectorwing.farmersdelight.common.networking.packets.FlipSkilletPacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import org.jetbrains.annotations.Nullable;

// I don't even know if I should move this class here but whatever.
@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
	@Shadow @Final public Options options;
	@Shadow @Nullable public LocalPlayer player;

	@Inject(method = "tick", at = @At("HEAD"))
	private void fd$onTick(CallbackInfo ci) {
		if (player != null && player.isUsingItem()) {
			ItemStack useItem = player.getUseItem();
			if (useItem.getItem() instanceof SkilletItem && !useItem.getOrCreateTag().contains(SkilletItem.SKILLET_FLIP_TIMESTAMP)) {
				var packet = new FlipSkilletPacket();
				while (options.keyAttack.consumeClick()) {
					packet.send();
				}
			}
		}
	}
}
