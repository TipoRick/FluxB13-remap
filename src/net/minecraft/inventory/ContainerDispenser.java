/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerDispenser
extends Container {
    private IInventory dispenserInventory;

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerDispenser a2;
        return a2.dispenserInventory.isUseableByPlayer(a);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a2) {
        ContainerDispenser a3;
        ItemStack a4 = null;
        Slot a5 = (Slot)a3.dispenserInventory.get(a2);
        if (a5 != null && a5.getHasStack()) {
            ItemStack itemStack;
            ItemStack a6 = a5.getStack();
            a4 = a6.copy();
            if (a2 < 9) {
                if (!a3.mergeItemStack(a6, 9, 45, true)) {
                    return null;
                }
            } else if (!a3.mergeItemStack(a6, 0, 9, false)) {
                return null;
            }
            Slot slot = a5;
            if (a6.itemDamage == 0) {
                slot.putStack(null);
                itemStack = a6;
            } else {
                slot.onSlotChanged();
                itemStack = a6;
            }
            if (itemStack.itemDamage == a4.itemDamage) {
                return null;
            }
            a5.onPickupFromSlot(a, a6);
        }
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerDispenser(IInventory iInventory, IInventory iInventory2) {
        void a;
        int a2;
        int a3;
        void a4;
        ContainerDispenser a5;
        a5.dispenserInventory = a4;
        int n = a3 = 0;
        while (true) {
            if (n >= 3) break;
            int n2 = a2 = 0;
            while (true) {
                if (n2 >= 3) break;
                int n3 = a2 + a3 * 3;
                int n4 = 62 + a2 * 18;
                a5.addSlotToContainer(new Slot((IInventory)a4, n3, n4, 17 + a3 * 18));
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
                a5.addSlotToContainer(new Slot((IInventory)a, n7, n8, 84 + a3 * 18));
                n6 = ++a2;
            }
            n5 = ++a3;
        }
        int n9 = a3 = 0;
        while (true) {
            if (n9 >= 9) break;
            int n10 = a3++;
            a5.addSlotToContainer(new Slot((IInventory)a, n10, 8 + n10 * 18, 142));
            n9 = a3;
        }
    }
}

