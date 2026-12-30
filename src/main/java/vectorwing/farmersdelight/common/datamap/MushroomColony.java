package vectorwing.farmersdelight.common.datamap;

import net.minecraft.core.Registry;
import net.minecraft.world.level.block.Block;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import jerrylu086.backporting_lib.serialization.PortedCodecs;

/**
 * <p>Datamap for defining a mushroom capable of becoming a Mushroom Colony.</p>
 *
 * <p>Used by Rich Soil to convert the mushroom into the specified colony on a random tick, if planted on it.</p>
 *
 * @param colonyBlock The block representing the Mushroom Colony
 */
public record MushroomColony(Block colonyBlock) {
	public static final Codec<MushroomColony> MUSHROOM_COLONY_CODEC = Registry.BLOCK.byNameCodec()
		.xmap(MushroomColony::new, MushroomColony::colonyBlock);
	public static final Codec<MushroomColony> CODEC = PortedCodecs.withAlternative(
		RecordCodecBuilder.create(in -> in.group(
			Registry.BLOCK.byNameCodec().fieldOf("colony_block").forGetter(MushroomColony::colonyBlock)).apply(in, MushroomColony::new)),
		MUSHROOM_COLONY_CODEC);
}
