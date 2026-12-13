package vectorwing.farmersdelight.lib.networking;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientLoginNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerLoginConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerLoginNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import vectorwing.farmersdelight.lib.networking.Packet.Decoder;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

// As I pray...
public class UnlimitedNetworks {

	private static final Map<Class<?>, Decoder<?>> TYPE_ID_MAP = new HashMap<>();

	public static <T extends Packet> void register(Decoder<T> decoder) {
		TYPE_ID_MAP.put(decoder.getType(), decoder);
    }

	@Environment(EnvType.CLIENT)
	public static void registerClient() {
		ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
			registerC2SReceivers();
			registerS2CReceivers();
		});
	}

	public static void registerServer() {
		ServerLifecycleEvents.SERVER_STARTED.register(server -> registerC2SReceivers());
	}

	private static void registerC2SReceivers() {
		for (Entry<Class<?>, Decoder<?>> entry : TYPE_ID_MAP.entrySet()) {
			var id = entry.getValue().getId();
			var factory = entry.getValue().getFactory();
			if (C2SPacket.class.isAssignableFrom(entry.getKey())) {
				ServerPlayNetworking.registerGlobalReceiver(id, (server, player, handler, buf, responseSender) -> {
					var packet = (C2SPacket) factory.apply(buf);
					server.execute(() -> packet.handle(server, player, handler, responseSender));
				});
			} else if (HandshakePacket.class.isAssignableFrom(entry.getKey())) {
				ServerLoginConnectionEvents.QUERY_START.register((handler, server, sender, synchronizer) -> {
					var decoder = (HandshakePacket.Decoder<?>) entry.getValue();
					synchronizer.waitFor(server.submit(() -> sender.sendPacket(id, decoder.query())));
				});
				ServerLoginNetworking.registerGlobalReceiver(id, (server, handler, understood, buf, synchronizer, responseSender) -> {
					var decoder = (HandshakePacket.Decoder<?>) entry.getValue();
					decoder.receive(server, handler, understood, buf, synchronizer, responseSender);
				});
			}
		}
	}

	@Environment(EnvType.CLIENT)
	private static void registerS2CReceivers() {
		for (Entry<Class<?>, Decoder<?>> entry : TYPE_ID_MAP.entrySet()) {
			var id = entry.getValue().getId();
			var factory = entry.getValue().getFactory();
			if (S2CPacket.class.isAssignableFrom(entry.getKey())) {
				ClientPlayNetworking.registerGlobalReceiver(id, (client, handler, buf, responseSender) -> {
					var packet = (S2CPacket) factory.apply(buf);
					client.execute(() -> packet.handle(client, handler, responseSender));
				});
			} else if (HandshakePacket.class.isAssignableFrom(entry.getKey())) {
				ClientLoginNetworking.registerGlobalReceiver(id, (client, handler, buf, listenerAdder) -> {
					var packet = (HandshakePacket) factory.apply(buf);
					return packet.response();
				});
			}
		}
	}

	@Environment(EnvType.CLIENT)
	public static <T extends Packet> void sendC2S(T packet) {
		var id = TYPE_ID_MAP.get(packet.getClass()).getId();
		if (id == null)
			return;

		ClientPlayNetworking.send(id, packet.write());
	}

	public static <T extends Packet> void sendS2C(T packet, ServerPlayer player) {
		var id = TYPE_ID_MAP.get(packet.getClass()).getId();
		if (id == null)
			return;

		ServerPlayNetworking.send(player, id, packet.write());
	}

	public static <T extends Packet> void sendS2C(T packet, Collection<ServerPlayer> players, Player... except) {
		if (players.isEmpty())
			return;

		var id = TYPE_ID_MAP.get(packet.getClass()).getId();
		if (id == null)
			return;

		var except_ = List.of(except);
		for (var player : players) {
			if (except_.contains(player))
				continue;

			ServerPlayNetworking.send(player, id, packet.write());
		}
	}

	public static <T extends Packet> void sendS2CTracking(T packet, Entity entity, Player... except) {
		sendS2C(packet, PlayerLookup.tracking(entity), except);
	}
}
