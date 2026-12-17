package vectorwing.farmersdelight.lib;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.Tag;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader;
import net.minecraft.util.GsonHelper;
import vectorwing.farmersdelight.FarmersDelight;

import org.apache.commons.io.IOUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class EarlyTagLoader {

	private static final Gson GSON = new Gson();
	private static final Map<TagKey<?>, Collection<?>> EARLY_CACHE = new HashMap<>();

	@SuppressWarnings("unchecked")
	public static <T> boolean isTaggedWith(T obj, TagKey<T> tag, Registry<T> registry, ResourceManager resourceManager) {
		Collection<T> result;
		if (!EARLY_CACHE.containsKey(tag)) {
			var loader = new TagLoader<>(registry::getOptional, "tags/" + tag.registry().location().getPath() + "s");
			var loaded = loader.build(loadTag(tag, resourceManager));
			result = loaded.get(tag.location()).getValues();
			EARLY_CACHE.put(tag, result);
		} else {
			result = (Collection<T>) EARLY_CACHE.get(tag);
		}
		return result.contains(obj);
	}

    public static <T> Map<ResourceLocation, Tag.Builder> loadTag(TagKey<T> tagKey, ResourceManager resourceManager) {
		Map<ResourceLocation, Tag.Builder> map = new HashMap<>();
        String registryId =
			(tagKey.registry()
				   .location()
				   .getNamespace()
				   .equals(ResourceLocation.DEFAULT_NAMESPACE) ? ""
				: tagKey.registry().location().getNamespace() + "/") + tagKey.registry().location().getPath() + "s";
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

    public static void clearCache() {
		EARLY_CACHE.clear();
    }
}