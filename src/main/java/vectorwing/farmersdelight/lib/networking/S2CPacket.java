package vectorwing.farmersdelight.lib.networking;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.networking.v1.PacketSender;

import java.util.Collection;

public interface S2CPacket extends Packet {

	@Environment(EnvType.CLIENT)
	void handle(Minecraft client, ClientPacketListener handler, PacketSender responseSender);

	default void send(ServerPlayer player) {
		UnlimitedNetworks.sendS2C(this, player);
	}

	default void send(Collection<ServerPlayer> targets, Player... except) {
		UnlimitedNetworks.sendS2C(this, targets, except);
	}

	default void sendTracking(Entity entity, Player... except) {
		UnlimitedNetworks.sendS2CTracking(this, entity, except);
	}
}
