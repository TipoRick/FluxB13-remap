/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public class Slot {
    public int slotIndex;
    public final IInventory inventory;
    public int slotNumber;
    private final int xDisplayPosition;
    public int yDisplayPosition;

    public boolean getHasStack() {
        Slot a;
        if (a.getStack() != null) {
            return true;
        }
        return false;
    }

    public boolean isHere(IInventory a, int a2) {
        Slot a3;
        if (a == a3.inventory && a2 == a3.xDisplayPosition) {
            return true;
        }
        return false;
    }

    public int getSlotStackLimit() {
        Slot a;
        return a.inventory.getFieldCount();
    }

    public ItemStack getStack() {
        Slot a;
        Slot slot = a;
        return slot.inventory.getStackInSlot(slot.xDisplayPosition);
    }

    public void onCrafting(ItemStack a) {
    }

    public void onPickupFromSlot(EntityPlayer a, ItemStack a2) {
        Slot a3;
        a3.onSlotChanged();
    }

    public boolean isItemValid(ItemStack a) {
        return true;
    }

    public String getSlotTexture() {
        return null;
    }

    public void onSlotChange(ItemStack a, ItemStack a2) {
        int a3;
        if (a != null && a2 != null && a.getItem() == a2.getItem() && (a3 = a2.itemDamage - a.itemDamage) > 0) {
            Slot a4;
            a4.onCrafting(a, a3);
        }
    }

    /*
     * WARNING - void declaration
     */
    public Slot(IInventory iInventory, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        Slot a4;
        Slot slot = a4;
        Slot slot2 = a4;
        slot2.inventory = a3;
        slot2.xDisplayPosition = a2;
        slot.slotIndex = a;
        slot.yDisplayPosition = n3;
    }

    /*
     * WARNING - void declaration
     */
    public void putStack(ItemStack itemStack) {
        void a;
        Slot a2;
        Slot slot = a2;
        this.inventory.setInventorySlotContents(slot.xDisplayPosition, (ItemStack)a);
        slot.onSlotChanged();
    }

    public ItemStack decrStackSize(int a) {
        Slot a2;
        Slot slot = a2;
        return slot.inventory.decrStackSize(slot.xDisplayPosition, a);
    }

    public int getItemStackLimit(ItemStack a) {
        Slot a2;
        return a2.getSlotStackLimit();
    }

    public boolean canBeHovered() {
        return true;
    }

    public boolean canTakeStack(EntityPlayer a) {
        return true;
    }

    public void onSlotChanged() {
        Slot a;
        a.inventory.markDirty();
    }

    public static String method2304(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3;
        int cfr_ignored_0 = 2 << 3 ^ 1;
        int n4 = n2;
        int n5 = 4 << 3 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void onCrafting(ItemStack a, int a2) {
    }
}

