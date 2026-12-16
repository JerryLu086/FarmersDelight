package vectorwing.farmersdelight.common.networking.packets;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BoneMealItem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import jerrylu086.backporting_lib.networking.Packet;
import jerrylu086.backporting_lib.networking.S2CPacket;

import java.util.function.Function;

import static vectorwing.farmersdelight.lib.Mods.*;

public record RichSoilBoostParticlesPacket(BlockPos pos) implements S2CPacket {

	public RichSoilBoostParticlesPacket(FriendlyByteBuf buf) {
		this(buf.readBlockPos());
	}

	@Override
	@Environment(EnvType.CLIENT)
	public void handle(Minecraft minecraft, ClientPacketListener clientPacketListener, PacketSender packetSender) {
		BoneMealItem.addGrowthParticles(minecraft.player.level, this.pos, 15);
	}

	@Override
	public FriendlyByteBuf write() {
		var buf = PacketByteBufs.create();
		buf.writeBlockPos(this.pos);
		return buf;
	}

	public static class Decoder implements Packet.Decoder<RichSoilBoostParticlesPacket> {

		@Override
		public Class<RichSoilBoostParticlesPacket> getType() {
			return RichSoilBoostParticlesPacket.class;
		}

		@Override
		public ResourceLocation getId() {
			return FARMERS_DELIGHT.path("rich_soil_boost_particles");
		}

		@Override
		public Function<FriendlyByteBuf, RichSoilBoostParticlesPacket> getFactory() {
			return RichSoilBoostParticlesPacket::new;
		}
	}
}
