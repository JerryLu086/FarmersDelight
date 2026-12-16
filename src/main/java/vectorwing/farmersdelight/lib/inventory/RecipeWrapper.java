/**
 * Copyright (c) Forge Development LLC and contributors
 * SPDX-License-Identifier: LGPL-2.1-only
 * <href>https://github.com/neoforged/NeoForge/blob/1.21.1/src/main/java/net/neoforged/neoforge/items/wrapper/InvWrapper.java</href>
 * <br>
 * This class uses exact logic from NeoForge's InvWrapper class but with minor cleanup for readability.
 */
package vectorwing.farmersdelight.lib.inventory;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.StackedContents;
import net.minecraft.world.item.ItemStack;

// TODO: Check where this was used.
/**
 * Refabricated: Wrapper for ItemStackHandler.
 */
@SuppressWarnings("UnstableApiUsage")
public class RecipeWrapper implements Container {

    private final ItemHandler handler;
    private final StackedContents stackedContents;
    private final int ingredientAmount;

    public RecipeWrapper(ItemHandler handler) {
        this.handler = handler;
        this.stackedContents = new StackedContents();
        int ingredientAmount = 0;
        for (int value : handler.getInputSlotIndexes()) {
            ItemStack itemstack = handler.getStackInSlot(value);
            if (!itemstack.isEmpty()) {
                ++ingredientAmount;
                stackedContents.accountStack(itemstack, 1);
            }
        }
        this.ingredientAmount = ingredientAmount;
    }

    public StackedContents stackedContents() {
        return stackedContents;
    }

    public int ingredientAmount() {
        return ingredientAmount;
    }

	/**
	 * Returns the size of this inventory.
	 */
	@Override
	public int getContainerSize() {
		return handler.getSlots().size();
	}

	/**
	 * Returns the stack in this slot.  This stack should be a modifiable reference, not a copy of a stack in your inventory.
	 */
	@Override
	public ItemStack getItem(int slot) {
		return handler.getStackInSlot(slot);
	}

	/**
	 * Attempts to remove n items from the specified slot.  Returns the split stack that was removed.  Modifies the inventory.
	 */
	@Override
	public ItemStack removeItem(int slot, int count) {
		ItemStack stack = handler.getStackInSlot(slot);
		return stack.isEmpty() ? ItemStack.EMPTY : stack.split(count);
	}

	/**
	 * Sets the contents of this slot to the provided stack.
	 */
	@Override
	public void setItem(int slot, ItemStack stack) {
		handler.setStackInSlot(slot, stack);
	}

	/**
	 * Removes the stack contained in this slot from the underlying handler, and returns it.
	 */
	@Override
	public ItemStack removeItemNoUpdate(int index) {
		ItemStack stack = getItem(index);
		if (stack.isEmpty()) return ItemStack.EMPTY;
		setItem(index, ItemStack.EMPTY);
		return stack;
	}

	@Override
	public boolean isEmpty() {
		for(int i = 0; i < handler.getSlots().size(); i++) {
			if (!handler.getStackInSlot(i).isEmpty())
				return false;
		}
		return true;
	}

	@Override
	public boolean canPlaceItem(int slot, ItemStack stack) {
		return handler.isItemValid(slot, stack);
	}

	@Override
	public void clearContent() {
		for(int i = 0; i < handler.getSlots().size(); i++) {
			handler.setStackInSlot(i, ItemStack.EMPTY);
		}
	}

	@Override
	public int getMaxStackSize() { return 0; }

	@Override
	public void setChanged() {}

	@Override
	public boolean stillValid(Player player) { return false; }

	@Override
	public void startOpen(Player player) {}

	@Override
	public void stopOpen(Player player) {}
}
