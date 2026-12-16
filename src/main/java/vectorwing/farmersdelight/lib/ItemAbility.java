package vectorwing.farmersdelight.lib;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags;
import vectorwing.farmersdelight.common.tags.CommonTags;

import org.jetbrains.annotations.NotNull;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

// Keeping so I can take reference and replace by tags
// Well okay I think it's time to bring it back :/
// Wait I was confused by the KNIFE_ACTIONS in the knife class that is never even used?
// Damn it :weirdchamp:
public enum ItemAbility implements StringRepresentable {

    SWORD_DIG, SHOVEL_DIG, PICKAXE_DIG,
    SHEARS_CARVE, SHEARS_DIG, SHEARS_HARVEST,
    AXE_DIG, AXE_STRIP,
	HOE_DIG,
	KNIFE_DIG, KNIFE_HARVEST

	;

	private static final Map<String, ItemAbility> BY_NAME =
		Arrays.stream(values()).collect(Collectors.toMap(ItemAbility::getSerializedName, type -> type));

	@Override
	public String getSerializedName() {
		return this.name().toLowerCase(Locale.ROOT);
	}

	public static ItemAbility byName(String name) {
		return BY_NAME.get(name);
	}

    public boolean canPerformAction(@NotNull ItemStack stack) {
        return switch (this) {
			case SHEARS_CARVE, SHEARS_HARVEST, SHEARS_DIG -> stack.is(ConventionalItemTags.SHEARS);
            case SWORD_DIG -> stack.is(ConventionalItemTags.SWORDS);
            case SHOVEL_DIG -> stack.is(ConventionalItemTags.SHOVELS);
            case PICKAXE_DIG -> stack.is(ConventionalItemTags.PICKAXES);
            case AXE_DIG, AXE_STRIP -> stack.is(ConventionalItemTags.AXES);
			case HOE_DIG -> stack.is(ConventionalItemTags.HOES);
			case KNIFE_DIG, KNIFE_HARVEST -> stack.is(CommonTags.Items.TOOLS_KNIFE);
        };
    }
}
