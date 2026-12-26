/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.village.MerchantRecipe;

public class InventoryMerchant
implements IInventory {
    private final EntityPlayer thePlayer;
    private MerchantRecipe currentRecipe;
    private final IMerchant theMerchant;
    private int currentRecipeIndex;
    private ItemStack[] theInventory = new ItemStack[3];

    @Override
    public int getSizeInventory() {
        return 64;
    }

    @Override
    public ItemStack getStackInSlot(int a) {
        InventoryMerchant a2;
        if (a2.theInventory[a] != null) {
            InventoryMerchant inventoryMerchant = a2;
            ItemStack a3 = inventoryMerchant.theInventory[a];
            inventoryMerchant.theInventory[a] = null;
            return a3;
        }
        return null;
    }

    public MerchantRecipe getCurrentRecipe() {
        InventoryMerchant a;
        return a.currentRecipe;
    }

    @Override
    public void markDirty() {
        InventoryMerchant a;
        int a2;
        int n = a2 = 0;
        while (n < a.theInventory.length) {
            a.theInventory[a2++] = null;
            n = a2;
        }
    }

    @Override
    public String getName() {
        return "mob.villager";
    }

    @Override
    public ItemStack decrStackSize(int a, int a2) {
        InventoryMerchant a3;
        if (a3.theInventory[a] != null) {
            if (a == 2) {
                InventoryMerchant inventoryMerchant = a3;
                ItemStack a4 = inventoryMerchant.theInventory[a];
                inventoryMerchant.theInventory[a] = null;
                return a4;
            }
            if (a3.theInventory[a].itemDamage <= a2) {
                InventoryMerchant inventoryMerchant = a3;
                ItemStack a5 = inventoryMerchant.theInventory[a];
                inventoryMerchant.theInventory[a] = null;
                if (inventoryMerchant.inventoryResetNeededOnSlotChange(a)) {
                    a3.clear();
                }
                return a5;
            }
            InventoryMerchant inventoryMerchant = a3;
            ItemStack a6 = inventoryMerchant.theInventory[a].splitStack(a2);
            if (inventoryMerchant.theInventory[a].itemDamage == 0) {
                a3.theInventory[a] = null;
            }
            if (a3.inventoryResetNeededOnSlotChange(a)) {
                a3.clear();
            }
            return a6;
        }
        return null;
    }

    @Override
    public ItemStack removeStackFromSlot(int a) {
        InventoryMerchant a2;
        return a2.theInventory[a];
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        InventoryMerchant a2;
        if (a2.theMerchant.getCustomer() == a) {
            return true;
        }
        return false;
    }

    @Override
    public void setField(int a, int a2) {
    }

    public void setCurrentRecipeIndex(int a) {
        InventoryMerchant a2;
        a2.currentRecipeIndex = a;
        a2.clear();
    }

    @Override
    public void openInventory(EntityPlayer a) {
    }

    @Override
    public boolean isItemValidForSlot(int a, ItemStack a2) {
        return true;
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    @Override
    public int getInventoryStackLimit() {
        InventoryMerchant a;
        return a.theInventory.length;
    }

    @Override
    public IChatComponent getDisplayName() {
        InventoryMerchant a;
        if (a.hasCustomName()) {
            return new ChatComponentText(a.getName());
        }
        return new ChatComponentTranslation(a.getName(), new Object[0]);
    }

    @Override
    public void closeInventory(EntityPlayer a) {
    }

    @Override
    public void setInventorySlotContents(int a, ItemStack a2) {
        InventoryMerchant a3;
        a3.theInventory[a] = a2;
        if (a3.theInventory[a] != null && a2.itemDamage > a3.getSizeInventory()) {
            a2.itemDamage = a3.getSizeInventory();
        }
        if (a3.inventoryResetNeededOnSlotChange(a)) {
            a3.clear();
        }
    }

    private boolean inventoryResetNeededOnSlotChange(int a) {
        block3: {
            block2: {
                if (a == 0) break block2;
                if (a != 1) break block3;
            }
            return true;
        }
        return false;
    }

    public void resetRecipeAndSlots() {
        InventoryMerchant a;
        a.clear();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void clear() {
        block8: {
            block7: {
                v0 = a;
                v0.currentRecipe = null;
                a = v0.theInventory[0];
                a = v0.theInventory[1];
                if (a == null) {
                    a = a;
                    a = null;
                }
                if (a != null) break block7;
                a.setInventorySlotContents(2, null);
                v1 = a;
                break block8;
            }
            v2 = a;
            a = v2.theMerchant.getRecipes(v2.thePlayer);
            if (a == null) ** GOTO lbl45
            a = a.canRecipeBeUsed(a, a, a.currentRecipeIndex);
            if (a != null && !a.hasSecondItemToBuy()) {
                v3 = a;
                v1 = v3;
                v3.currentRecipe = a;
                v3.setInventorySlotContents(2, a.getItemToBuy().copy());
            } else if (a != null) {
                a = a.canRecipeBeUsed(a, a, a.currentRecipeIndex);
                if (a != null && !a.hasSecondItemToBuy()) {
                    v4 = a;
                    v1 = v4;
                    v4.currentRecipe = a;
                    v4.setInventorySlotContents(2, a.getItemToBuy().copy());
                } else {
                    a.setInventorySlotContents(2, null);
                    v1 = a;
                }
            } else {
                a.setInventorySlotContents(2, null);
lbl45:
                // 2 sources

                v1 = a;
            }
        }
        v1.theMerchant.verifySellingItem(a.removeStackFromSlot(2));
    }

    /*
     * WARNING - void declaration
     */
    public InventoryMerchant(EntityPlayer entityPlayer, IMerchant iMerchant) {
        void a;
        void a2;
        InventoryMerchant a3;
        InventoryMerchant inventoryMerchant = a3;
        inventoryMerchant.thePlayer = a2;
        inventoryMerchant.theMerchant = a;
    }

    @Override
    public int getField(int a) {
        return 0;
    }

    @Override
    public int getFieldCount() {
        return 0;
    }
}

