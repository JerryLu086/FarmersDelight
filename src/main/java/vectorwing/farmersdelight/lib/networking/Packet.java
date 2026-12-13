package vectorwing.farmersdelight.lib.networking;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Function;

public interface Packet {

	FriendlyByteBuf write();

	interface Decoder<T extends Packet> {

		Class<T> getType();
		ResourceLocation getId();
		Function<FriendlyByteBuf, T> getFactory();
	}
}
