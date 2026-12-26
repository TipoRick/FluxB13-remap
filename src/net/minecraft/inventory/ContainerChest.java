/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerChest
extends Container {
    private int numRows;
    private IInventory lowerChestInventory;

    public IInventory getLowerChestInventory() {
        ContainerChest a;
        return a.lowerChestInventory;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a2) {
        ContainerChest a3;
        ItemStack a4 = null;
        Slot a5 = (Slot)a3.lowerChestInventory.get(a2);
        if (a5 != null && a5.getHasStack()) {
            ItemStack a6 = a5.getStack();
            a4 = a6.copy();
            if (a2 < a3.numRows * 9) {
                ContainerChest containerChest = a3;
                if (!containerChest.mergeItemStack(a6, a3.numRows * 9, containerChest.lowerChestInventory.size(), true)) {
                    return null;
                }
            } else if (!a3.mergeItemStack(a6, 0, a3.numRows * 9, false)) {
                return null;
            }
            Slot slot = a5;
            if (a6.itemDamage == 0) {
                slot.putStack(null);
                return a4;
            }
            slot.onSlotChanged();
        }
        return a4;
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerChest a2;
        return a2.lowerChestInventory.isUseableByPlayer(a);
    }

    /*
     * WARNING - void declaration
     */
    public ContainerChest(IInventory iInventory, IInventory iInventory2, EntityPlayer entityPlayer) {
        void a;
        int a2;
        int a3;
        void a4;
        void a5;
        ContainerChest a6;
        a6.lowerChestInventory = a5;
        a6.numRows = a6.lowerChestInventory.getInventoryStackLimit() / 9;
        iInventory2.openInventory((EntityPlayer)a4);
        int a7 = (a6.numRows - 4) * 18;
        int n = a3 = 0;
        while (n < a6.numRows) {
            int n2 = a2 = 0;
            while (true) {
                if (n2 >= 9) break;
                int n3 = a2 + a3 * 9;
                int n4 = 8 + a2 * 18;
                a6.addSlotToContainer(new Slot((IInventory)a5, n3, n4, 18 + a3 * 18));
                n2 = ++a2;
            }
            n = ++a3;
        }
        int n5 = a3 = 0;
        while (true) {
            if (n5 >= 3) break;
            int n6 = a2 = 0;
            while (true) {
                if (n6 >= 9) break;
                int n7 = a2 + a3 * 9 + 9;
                int n8 = 8 + a2 * 18;
                a6.addSlotToContainer(new Slot((IInventory)a, n7, n8, 103 + a3 * 18 + a7));
                n6 = ++a2;
            }
            n5 = ++a3;
        }
        int n9 = a3 = 0;
        while (true) {
            if (n9 >= 9) break;
            int n10 = a3++;
            a6.addSlotToContainer(new Slot((IInventory)a, n10, 8 + n10 * 18, 161 + a7));
            n9 = a3;
        }
    }

    @Override
    public void onContainerClosed(EntityPlayer a) {
        ContainerChest a2;
        ContainerChest containerChest = a2;
        super.onContainerClosed(a);
        containerChest.lowerChestInventory.closeInventory(a);
    }
}

