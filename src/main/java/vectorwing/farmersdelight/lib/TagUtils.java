package vectorwing.farmersdelight.lib;

import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.Tag;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.tags.ModBlockTags;
import vectorwing.farmersdelight.lib.FDRefabricatedTags.EntityTypes;

import org.apache.commons.io.IOUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TagUtils {

	private static final Gson GSON = new Gson();
    private static ResourceManager resourceManager;

    // Vanilla loads tags after Loot Tables are loaded, so we need to do something about that.
    private static Collection<Block> earlyDropsCakeTag;
    private static Collection<EntityType<?>> earlyDropsLeatherTag;

    public static boolean isCandleDropsCakeSliceTag(Block block) {
        if (earlyDropsCakeTag == null) {
			var loader = new TagLoader<>(Registry.BLOCK::getOptional, "tags/block");
            var dropsLeatherMap = loadTag(ModBlockTags.DROPS_CAKE_SLICE);
            var loaded = loader.build(dropsLeatherMap);
            earlyDropsCakeTag = loaded.get(ModBlockTags.DROPS_CAKE_SLICE.location()).getValues();
            if (earlyDropsCakeTag == null)
                earlyDropsCakeTag = List.of();
        }

        return earlyDropsCakeTag.contains(block);
    }

    public static boolean isDropsLeatherTag(EntityType<?> entityType) {
        if (earlyDropsLeatherTag == null) {
			var loader = new TagLoader<>(Registry.ENTITY_TYPE::getOptional, "tags/entity_type");
            var dropsLeatherMap = loadTag(FDRefabricatedTags.EntityTypes.DROPS_LEATHER);
            var loaded = loader.build(dropsLeatherMap);
            earlyDropsLeatherTag = loaded.get(EntityTypes.DROPS_LEATHER.location()).getValues();
            if (earlyDropsLeatherTag == null)
                earlyDropsLeatherTag = List.of();
        }

        return earlyDropsLeatherTag.contains(entityType);
    }

    public static <T> Map<ResourceLocation, Tag.Builder> loadTag(TagKey<T> tagKey) {
		Map<ResourceLocation, Tag.Builder> map = new HashMap<>();
        String registryId =
			(tagKey.registry()
				   .location()
				   .getNamespace()
				   .equals(ResourceLocation.DEFAULT_NAMESPACE) ? ""
				: tagKey.registry().location().getNamespace() + "/") + tagKey.registry().location().getPath();
        ResourceLocation jsonPath = new ResourceLocation(tagKey.location().getNamespace(), "tags/" +
                registryId + "/" + tagKey.location().getPath() + ".json");
		ResourceLocation fileToId = new ResourceLocation(
			jsonPath.getNamespace(), jsonPath.getPath().substring(("tags/" + registryId).length() + 1, jsonPath.getPath().length() - ".json".length()));
		try {
			for (Resource resource : resourceManager.getResources(jsonPath)) {
				try (
					InputStream inputStream = resource.getInputStream();
					Reader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
				) {
					JsonObject jsonObject = GsonHelper.fromJson(GSON, reader, JsonObject.class);
					if (jsonObject == null) {
						FarmersDelight.LOGGER.error("Couldn't load tag list {} from {} in data pack {} as it is empty or null", fileToId, jsonPath, resource.getSourceName());
					} else {
						map.computeIfAbsent(fileToId, r -> Tag.Builder.tag()).addFromJson(jsonObject, resource.getSourceName());
					}
				} catch (IOException | RuntimeException exception) {
					FarmersDelight.LOGGER.error("Couldn't read tag list {} from {} in data pack {}", fileToId, jsonPath, resource.getSourceName(), exception);
				} finally {
					IOUtils.closeQuietly(resource);
				}
			}
		} catch (IOException iOException) {
			FarmersDelight.LOGGER.error("Couldn't read tag list {} from {}", fileToId, jsonPath, iOException);
		}

        return map;
    }

	public static void setLootTableResourceManager(ResourceManager manager) {
        resourceManager = manager;
    }

    public static void resetEarlyTagCollections() {
        resourceManager = null;
        earlyDropsCakeTag = null;
        earlyDropsLeatherTag = null;
    }
}