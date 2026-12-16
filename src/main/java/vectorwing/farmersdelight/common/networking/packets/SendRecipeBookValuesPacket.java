package vectorwing.farmersdelight.common.networking.packets;


import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import vectorwing.farmersdelight.lib.FDRecipeBookTypes;
import jerrylu086.backporting_lib.networking.Packet;
import jerrylu086.backporting_lib.networking.S2CPacket;

import java.util.function.Function;

import static vectorwing.farmersdelight.lib.Mods.*;

public record SendRecipeBookValuesPacket(boolean open, boolean filtering) implements S2CPacket {

	public SendRecipeBookValuesPacket(FriendlyByteBuf buf) {
		this(buf.readBoolean(), buf.readBoolean());
	}

	@Override
	@Environment(EnvType.CLIENT)
	public void handle(Minecraft minecraft, ClientPacketListener clientPacketListener, PacketSender packetSender) {
		ClientRecipeBook recipeBook = minecraft.player.getRecipeBook();
		recipeBook.setOpen(FDRecipeBookTypes.COOKING, this.open);
		recipeBook.setFiltering(FDRecipeBookTypes.COOKING, this.filtering);
	}

	@Override
	public FriendlyByteBuf write() {
		var buf = PacketByteBufs.create();
		buf.writeBoolean(this.open);
		buf.writeBoolean(this.filtering);
		return null;
	}

	public static class Decoder implements Packet.Decoder<SendRecipeBookValuesPacket> {

		@Override
		public Class<SendRecipeBookValuesPacket> getType() {
			return SendRecipeBookValuesPacket.class;
		}

		@Override
		public ResourceLocation getId() {
			return FARMERS_DELIGHT.path("send_recipe_book_values");
		}

		@Override
		public Function<FriendlyByteBuf, SendRecipeBookValuesPacket> getFactory() {
			return SendRecipeBookValuesPacket::new;
		}
	}
}

