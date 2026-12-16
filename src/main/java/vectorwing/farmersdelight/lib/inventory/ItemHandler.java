package vectorwing.farmersdelight.lib.inventory;

import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.transfer.v1.item.InventoryStorage;

import it.unimi.dsi.fastutil.ints.IntList;

@SuppressWarnings("UnstableApiUsage")
public interface ItemHandler extends InventoryStorage {
    int getSlotCount();
    int getSlotLimit(int slot);

    ItemStack getStackInSlot(int slot);
    ItemStack insertItem(int slot, ItemStack stack, boolean simulate);
    ItemStack extractItem(int slot, int amount, boolean simulate);
    void setStackInSlot(int slot, ItemStack stack);

    boolean isItemValid(int slot, ItemStack stack);

    /**
     * Only necessary if you are using RecipeWrapper.
     * @return The indexes of all input slots.
     */
    default IntList getInputSlotIndexes() {
        return IntList.of();
    }
}
