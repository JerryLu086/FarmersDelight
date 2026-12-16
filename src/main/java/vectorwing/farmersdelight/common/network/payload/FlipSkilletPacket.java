package vectorwing.farmersdelight.common.network.payload;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import vectorwing.farmersdelight.common.item.SkilletItem;
import vectorwing.farmersdelight.common.registry.ModDataComponents;
import jerrylu086.backporting_lib.networking.C2SPacket;
import jerrylu086.backporting_lib.networking.Packet;

import java.util.function.Function;

import static vectorwing.farmersdelight.lib.Mods.*;

public record FlipSkilletPacket() implements C2SPacket {

	public FlipSkilletPacket(FriendlyByteBuf buf) {
		this();
	}

	@Override
	public void handle(MinecraftServer minecraftServer, ServerPlayer serverPlayer,
					   ServerGamePacketListenerImpl serverGamePacketListener, PacketSender packetSender) {
		ItemStack stack = serverPlayer.getUseItem();
		if (stack.getItem() instanceof SkilletItem) {
			stack.getOrCreateTag().putLong(ModDataComponents.SKILLET_FLIP_TIMESTAMP, serverPlayer.level.getGameTime());
		}
	}

	@Override
	public FriendlyByteBuf write() {
		return PacketByteBufs.empty();
	}

	public static class Decoder implements Packet.Decoder<FlipSkilletPacket> {

		@Override
		public Class<FlipSkilletPacket> getType() {
			return FlipSkilletPacket.class;
		}

		@Override
		public ResourceLocation getId() {
			return FARMERS_DELIGHT.path("flip_skillet");
		}

		@Override
		public Function<FriendlyByteBuf, FlipSkilletPacket> getFactory() {
			return FlipSkilletPacket::new;
		}
	}
}
