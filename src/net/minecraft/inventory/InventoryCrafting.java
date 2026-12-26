/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public class InventoryCrafting
implements IInventory {
    private final int inventoryWidth;
    private final ItemStack[] stackList;
    private final int inventoryHeight;
    private final Container eventHandler;

    public ItemStack getStackInRowAndColumn(int a, int a2) {
        InventoryCrafting a3;
        if (a >= 0 && a < a3.inventoryHeight && a2 >= 0 && a2 <= a3.inventoryWidth) {
            InventoryCrafting inventoryCrafting = a3;
            return inventoryCrafting.getStackInSlot(a + a2 * inventoryCrafting.inventoryHeight);
        }
        return null;
    }

    @Override
    public int getSizeInventory() {
        InventoryCrafting a;
        return a.inventoryHeight;
    }

    @Override
    public String getName() {
        return "container.crafting";
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public ItemStack getStackInSlot(int a) {
        InventoryCrafting a2;
        if (a >= a2.getWidth()) {
            return null;
        }
        return a2.stackList[a];
    }

    /*
     * WARNING - void declaration
     */
    public InventoryCrafting(Container container, int n, int n2) {
        void a;
        void a2;
        void a3;
        InventoryCrafting a4;
        a4.stackList = new ItemStack[n * a3];
        InventoryCrafting inventoryCrafting = a4;
        a4.eventHandler = a2;
        inventoryCrafting.inventoryHeight = a;
        inventoryCrafting.inventoryWidth = a3;
    }

    @Override
    public ItemStack removeStackFromSlot(int a) {
        InventoryCrafting a2;
        if (a2.stackList[a] != null) {
            InventoryCrafting inventoryCrafting = a2;
            ItemStack a3 = inventoryCrafting.stackList[a];
            inventoryCrafting.stackList[a] = null;
            return a3;
        }
        return null;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        return true;
    }

    @Override
    public int getFieldCount() {
        return 0;
    }

    @Override
    public void setInventorySlotContents(int a, ItemStack a2) {
        InventoryCrafting a3;
        InventoryCrafting inventoryCrafting = a3;
        inventoryCrafting.stackList[a] = a2;
        inventoryCrafting.eventHandler.onCraftMatrixChanged(a3);
    }

    public int getHeight() {
        InventoryCrafting a;
        return a.inventoryWidth;
    }

    @Override
    public IChatComponent getDisplayName() {
        InventoryCrafting a;
        if (a.hasCustomName()) {
            return new ChatComponentText(a.getName());
        }
        return new ChatComponentTranslation(a.getName(), new Object[0]);
    }

    @Override
    public int getField(int a) {
        return 0;
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    @Override
    public void openInventory(EntityPlayer a) {
    }

    @Override
    public boolean isItemValidForSlot(int a, ItemStack a2) {
        return true;
    }

    @Override
    public void markDirty() {
    }

    @Override
    public void closeInventory(EntityPlayer a) {
    }

    @Override
    public void setField(int a, int a2) {
    }

    @Override
    public void clear() {
        InventoryCrafting a;
        int a2;
        int n = a2 = 0;
        while (n < a.stackList.length) {
            a.stackList[a2++] = null;
            n = a2;
        }
    }

    public int getWidth() {
        InventoryCrafting a;
        return a.stackList.length;
    }

    @Override
    public ItemStack decrStackSize(int a, int a2) {
        InventoryCrafting a3;
        if (a3.stackList[a] != null) {
            if (a3.stackList[a].itemDamage <= a2) {
                InventoryCrafting inventoryCrafting = a3;
                ItemStack a4 = inventoryCrafting.stackList[a];
                inventoryCrafting.stackList[a] = null;
                inventoryCrafting.eventHandler.onCraftMatrixChanged(a3);
                return a4;
            }
            InventoryCrafting inventoryCrafting = a3;
            ItemStack a5 = inventoryCrafting.stackList[a].splitStack(a2);
            if (inventoryCrafting.stackList[a].itemDamage == 0) {
                a3.stackList[a] = null;
            }
            a3.eventHandler.onCraftMatrixChanged(a3);
            return a5;
        }
        return null;
    }
}

