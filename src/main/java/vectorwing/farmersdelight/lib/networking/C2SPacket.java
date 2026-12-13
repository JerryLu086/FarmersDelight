package vectorwing.farmersdelight.lib.networking;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.networking.v1.PacketSender;

public interface C2SPacket extends Packet {

	void handle(MinecraftServer server, ServerPlayer player, ServerGamePacketListenerImpl handler, PacketSender responseSender);

	@Environment(EnvType.CLIENT)
	default void send() {
		UnlimitedNetworks.sendC2S(this);
	}
}
