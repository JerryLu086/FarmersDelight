package vectorwing.farmersdelight.common.crafting;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public record CuttingBoardRecipeInput(ItemStack item, ItemStack tool) implements Container {

	@Override
	public int getContainerSize() {
		return 2;
	}

	@Override
	public boolean isEmpty() {
		return item.isEmpty() && tool.isEmpty();
	}

	@Override
	public ItemStack getItem(int index) {
		return switch (index) {
			case 0 -> this.item;
			case 1 -> this.tool;
			default -> throw new IllegalArgumentException("Recipe does not contain slot " + index);
		};
	}

	@Override
	public ItemStack removeItem(int slot, int amount) {
		return null;
	}

	@Override
	public ItemStack removeItemNoUpdate(int slot) {
		return null;
	}

	@Override
	public void setItem(int slot, ItemStack stack) {

	}

	@Override
	public void setChanged() {

	}

	@Override
	public boolean stillValid(Player player) {
		return false;
	}

	@Override
	public void clearContent() {

	}
}