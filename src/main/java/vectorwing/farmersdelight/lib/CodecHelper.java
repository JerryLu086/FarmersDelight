package vectorwing.farmersdelight.lib;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;

import java.util.function.Function;

// I don't get it :weirdchamp:
// At least this is some braindead-level backport, not so bad.
// Also, TODO: Move this to the lib?
// Wait there's also the enum shi, ugh.
public class CodecHelper {

	public static <T> Codec<T> withAlternative(final Codec<T> primary, final Codec<? extends T> alternative) {
		return Codec.either(
			primary,
			alternative
		).xmap(
			CodecHelper::unwrap,
			Either::left
		);
	}

	public static <U> U unwrap(final Either<? extends U, ? extends U> either) {
		return either.map(Function.identity(), Function.identity());
	}
}
