package vectorwing.farmersdelight.lib.datamap;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.mojang.serialization.Codec;

import org.jetbrains.annotations.Nullable;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Deprecated
public final class RefabricatedDataMapType<R, T> {
	Map<Holder<Block>, T> map = new HashMap<>();
	private final ResourceLocation id;
	private final ResourceKey<Registry<R>> registryKey;
	private final Codec<T> codec;
	private final Codec<T> networkCodec;
	private final boolean mandatorySync;

	public RefabricatedDataMapType(ResourceLocation id, ResourceKey<Registry<R>> registryKey,
								   Codec<T> codec, @Nullable Codec<T> networkCodec, boolean mandatorySync) {
		Preconditions.checkArgument(networkCodec != null || !mandatorySync, "Mandatory sync cannot be enabled when the attachment isn't synchronized");

		this.registryKey = Objects.requireNonNull(registryKey, "registryKey must not be null");
		this.id = Objects.requireNonNull(id, "id must not be null");
		this.codec = Objects.requireNonNull(codec, "codec must not be null");
		this.networkCodec = networkCodec;
		this.mandatorySync = mandatorySync;
	}

	public T getData(Holder<R> blockReference) {
		return map.get(blockReference);
	}

	public ResourceLocation id() {
		return id;
	}

	public ResourceKey<Registry<R>> registry() {
		return registryKey;
	}

	public Codec<T> codec() {
		return codec;
	}

	public Codec<Map<Holder<Block>, T>> blockCodec() {
		return Codec.unboundedMap(Registry.BLOCK.holderByNameCodec(), codec).fieldOf("values").codec();
	}

	public Codec<Map<Holder<Item>, T>> itemCodec() {
		return Codec.unboundedMap(Registry.ITEM.holderByNameCodec(), codec).fieldOf("values").codec();
	}

	public Codec<T> networkCodec() {
		return networkCodec;
	}

	public boolean mandatorySync() {
		return mandatorySync;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == this) return true;
		if (obj == null || obj.getClass() != this.getClass()) return false;
		var that = (RefabricatedDataMapType) obj;
		return Objects.equals(this.id, that.id) &&
			Objects.equals(this.registryKey, that.registryKey) &&
			Objects.equals(this.codec, that.codec) &&
			Objects.equals(this.networkCodec, that.networkCodec) &&
			this.mandatorySync == that.mandatorySync;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, registryKey, codec, networkCodec, mandatorySync);
	}

	@Override
	public String toString() {
		return "RefabricatedDataMapType[" +
			"id=" + id + ", " +
			"registry=" + registryKey + ", " +
			"codec=" + codec + ", " +
			"networkCodec=" + networkCodec + ", " +
			"mandatorySync=" + mandatorySync + ']';
	}

}
