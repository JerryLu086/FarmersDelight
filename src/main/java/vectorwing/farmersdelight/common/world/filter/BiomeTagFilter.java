package vectorwing.farmersdelight.common.world.filter;

import net.minecraft.world.level.levelgen.placement.PlacementFilter;

// FIXME
public   abstract   class BiomeTagFilter extends PlacementFilter
{
	// public static final MapCodec<BiomeTagFilter> CODEC = RecordCodecBuilder.mapCodec((builder) ->
	// 		builder.group(
	// 				TagKey.codec(Registries.BIOME).fieldOf("tag").forGetter((instance) -> instance.biomeTag)
	// 		).apply(builder, BiomeTagFilter::new));
	// private final TagKey<Biome> biomeTag;
	//
	// private BiomeTagFilter(TagKey<Biome> biomeTag) {
	// 	this.biomeTag = biomeTag;
	// }
	//
	// public static BiomeTagFilter biomeIsInTag(TagKey<Biome> biomeTag) {
	// 	return new BiomeTagFilter(biomeTag);
	// }
	//
	// @Override
	// protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
	// 	Holder<Biome> biome = context.getLevel().getBiome(pos);
	// 	return biome.is(biomeTag);
	// }
	//
	// @Override
	// public PlacementModifierType<?> type() {
	// 	return ModPlacementModifiers.BIOME_TAG.get();
	// }
}
