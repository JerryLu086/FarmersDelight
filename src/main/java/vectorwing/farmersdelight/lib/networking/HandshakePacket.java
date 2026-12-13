package vectorwing.farmersdelight.lib.networking;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerLoginPacketListenerImpl;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerLoginNetworking.LoginSynchronizer;

import java.util.concurrent.CompletableFuture;

// You know I feel like making handshake packet a subclass of the base packet and let them use the same registry system might not be a good idea.
// Buuut whatever, if I only send NBTs it should be fine, because I can just send it both way.
// There is also something that is sent from client to server first, though I doubt if I will ever even need that.
public interface HandshakePacket extends Packet {

	@Environment(EnvType.CLIENT) CompletableFuture<FriendlyByteBuf> response();

	interface Decoder<T extends Packet> extends Packet.Decoder<T> {
		FriendlyByteBuf query();
		void receive(MinecraftServer server, ServerLoginPacketListenerImpl handler, boolean understood,
					 FriendlyByteBuf buf, LoginSynchronizer synchronizer, PacketSender responseSender);
	}
}
