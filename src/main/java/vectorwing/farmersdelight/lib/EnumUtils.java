package vectorwing.farmersdelight.lib;

import net.minecraft.util.StringRepresentable;
import com.mojang.serialization.Codec;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

// :weirdchamp:
public class EnumUtils {
	static <E extends Enum<E> & StringRepresentable> Codec<E> fromEnum(Supplier<E[]> elementsSupplier) {
		return fromEnumWithMapping(elementsSupplier, string -> string);
	}

	static <E extends Enum<E> & StringRepresentable> Codec<E> fromEnumWithMapping(Supplier<E[]> enumValues, Function<String, String> keyFunction) {
		E[] enums = (E[]) enumValues.get();
		Function<String, E> function = createNameLookup(enums, keyFunction);
		return StringRepresentable.fromEnum(enumValues, function);
	}

	static <T extends StringRepresentable> Function<String, T> createNameLookup(T[] values, Function<String, String> keyFunction) {
		if (values.length > 16) {
			Map<String, T> map = Arrays.stream(values).collect(
				Collectors.toMap(stringRepresentable -> keyFunction.apply(stringRepresentable.getSerializedName()), stringRepresentable -> stringRepresentable));
			return string -> string == null ? null : (T) map.get(string);
		} else {
			return string -> {
				for (T stringRepresentable : values) {
					if (keyFunction.apply(stringRepresentable.getSerializedName()).equals(string)) {
						return stringRepresentable;
					}
				}
				return null;
			};
		}
	}
}
