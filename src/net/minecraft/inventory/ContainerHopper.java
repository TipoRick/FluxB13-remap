/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerHopper
extends Container {
    private final IInventory hopperInventory;

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerHopper a2;
        return a2.hopperInventory.isUseableByPlayer(a);
    }

    @Override
    public void onContainerClosed(EntityPlayer a) {
        ContainerHopper a2;
        ContainerHopper containerHopper = a2;
        super.onContainerClosed(a);
        containerHopper.hopperInventory.closeInventory(a);
    }

    /*
     * WARNING - void declaration
     */
    public ContainerHopper(InventoryPlayer inventoryPlayer, IInventory iInventory, EntityPlayer entityPlayer) {
        void a;
        int a2;
        void a3;
        void a4;
        ContainerHopper a5;
        a5.hopperInventory = a4;
        a5.hopperInventory.openInventory((EntityPlayer)a3);
        int a6 = 51;
        int n = a2 = 0;
        while (n < a4.getInventoryStackLimit()) {
            int n2 = a2++;
            a5.addSlotToContainer(new Slot((IInventory)a4, n2, 44 + n2 * 18, 20));
            n = a2;
        }
        int n3 = a2 = 0;
        while (true) {
            int a7;
            if (n3 >= 3) break;
            int n4 = a7 = 0;
            while (true) {
                if (n4 >= 9) break;
                int n5 = a7 + a2 * 9 + 9;
                int n6 = 8 + a7 * 18;
                a5.addSlotToContainer(new Slot((IInventory)a, n5, n6, a2 * 18 + a6));
                n4 = ++a7;
            }
            n3 = ++a2;
        }
        int n7 = a2 = 0;
        while (true) {
            if (n7 >= 9) break;
            int n8 = a2++;
            a5.addSlotToContainer(new Slot((IInventory)a, n8, 8 + n8 * 18, 58 + a6));
            n7 = a2;
        }
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a2) {
        ContainerHopper a3;
        ItemStack a4 = null;
        Slot a5 = (Slot)a3.hopperInventory.get(a2);
        if (a5 != null && a5.getHasStack()) {
            ItemStack a6 = a5.getStack();
            a4 = a6.copy();
            if (a2 < a3.hopperInventory.getInventoryStackLimit()) {
                ContainerHopper containerHopper = a3;
                if (!containerHopper.mergeItemStack(a6, a3.hopperInventory.getInventoryStackLimit(), containerHopper.hopperInventory.size(), true)) {
                    return null;
                }
            } else if (!a3.mergeItemStack(a6, 0, a3.hopperInventory.getInventoryStackLimit(), false)) {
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
}

