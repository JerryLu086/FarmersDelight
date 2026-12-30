package vectorwing.farmersdelight.common.extensions;

public interface LivingEntityExtension {

	default boolean fd$isCooking() {
		throw new AssertionError("Get out.");
	}

	default void fd$setCooking(boolean isCooking) {
		throw new AssertionError("Get out.");
	}
}
