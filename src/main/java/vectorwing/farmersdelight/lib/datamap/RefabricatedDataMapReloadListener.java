package vectorwing.farmersdelight.lib.datamap;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import vectorwing.farmersdelight.common.registry.LegacyModDataMaps;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.util.Map;

import static vectorwing.farmersdelight.lib.Mods.*;

public class RefabricatedDataMapReloadListener extends SimpleJsonResourceReloadListener implements IdentifiableResourceReloadListener {
	public static final ResourceLocation ID = FARMERS_DELIGHT.path("reload_listener");

	public RefabricatedDataMapReloadListener(Gson gson, String directory) {
		super(gson, directory);
	}

	public static void init() {
		ResourceManagerHelper.get(PackType.SERVER_DATA).registerReloadListener(new RefabricatedDataMapReloadListener(new Gson(), "data_maps/block"));
	}

	@Override
	protected void apply(Map<ResourceLocation, JsonElement> preparations, ResourceManager resourceManager, ProfilerFiller profiler) {
		LegacyModDataMaps.MUSHROOM_COLONIES.map.clear();
		preparations.forEach((id, element) -> {
			if (id.equals(LegacyModDataMaps.MUSHROOM_COLONIES.id())) {
				LegacyModDataMaps.MUSHROOM_COLONIES.map.putAll(
					LegacyModDataMaps.MUSHROOM_COLONIES
						.blockCodec()
						.parse(JsonOps.INSTANCE, element)
						.getOrThrow(false, IllegalStateException::new));
			}
		});
	}

	@Override
	public ResourceLocation getFabricId() {
		return ID;
	}
}
