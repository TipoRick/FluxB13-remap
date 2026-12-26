/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerHorseInventory$1;
import net.minecraft.inventory.ContainerHorseInventory$2;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerHorseInventory
extends Container {
    private IInventory horseInventory;
    private EntityHorse theHorse;

    @Override
    public void onContainerClosed(EntityPlayer a) {
        ContainerHorseInventory a2;
        ContainerHorseInventory containerHorseInventory = a2;
        super.onContainerClosed(a);
        containerHorseInventory.horseInventory.closeInventory(a);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a2) {
        ItemStack a3;
        block8: {
            ItemStack a4;
            Slot a5;
            block10: {
                block13: {
                    ContainerHorseInventory a6;
                    block12: {
                        block11: {
                            block9: {
                                a3 = null;
                                a5 = (Slot)a6.theHorse.get(a2);
                                if (a5 == null || !a5.getHasStack()) break block8;
                                a4 = a5.getStack();
                                a3 = a4.copy();
                                if (a2 >= a6.horseInventory.getInventoryStackLimit()) break block9;
                                ContainerHorseInventory containerHorseInventory = a6;
                                if (!containerHorseInventory.mergeItemStack(a4, a6.horseInventory.getInventoryStackLimit(), containerHorseInventory.theHorse.size(), true)) {
                                    return null;
                                }
                                break block10;
                            }
                            if (!a6.getSlot(1).isItemValid(a4)) break block11;
                            if (a6.getSlot(1).getHasStack()) break block11;
                            if (!a6.mergeItemStack(a4, 1, 2, false)) {
                                return null;
                            }
                            break block10;
                        }
                        if (!a6.getSlot(0).isItemValid(a4)) break block12;
                        if (!a6.mergeItemStack(a4, 0, 1, false)) {
                            return null;
                        }
                        break block10;
                    }
                    if (a6.horseInventory.getInventoryStackLimit() <= 2) break block13;
                    ContainerHorseInventory containerHorseInventory = a6;
                    if (containerHorseInventory.mergeItemStack(a4, 2, containerHorseInventory.horseInventory.getInventoryStackLimit(), false)) break block10;
                }
                return null;
            }
            Slot slot = a5;
            if (a4.itemDamage == 0) {
                slot.putStack(null);
                return a3;
            }
            slot.onSlotChanged();
        }
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerHorseInventory(IInventory iInventory, IInventory iInventory2, EntityHorse entityHorse, EntityPlayer entityPlayer) {
        void a;
        int a2;
        int a3;
        void a4;
        void a5;
        void a6;
        ContainerHorseInventory a7;
        a7.horseInventory = a6;
        a7.theHorse = a5;
        int a8 = 3;
        a6.openInventory((EntityPlayer)a4);
        int a9 = (a8 - 4) * 18;
        ContainerHorseInventory containerHorseInventory = a7;
        a7.addSlotToContainer(new ContainerHorseInventory$1(a7, (IInventory)a6, 0, 8, 18));
        ContainerHorseInventory containerHorseInventory2 = a7;
        ContainerHorseInventory containerHorseInventory3 = a7;
        containerHorseInventory3.addSlotToContainer(new ContainerHorseInventory$2(containerHorseInventory3, (IInventory)a6, 1, 8, 36, (EntityHorse)a5));
        if (entityHorse.allowLeashing()) {
            int n = a3 = 0;
            while (n < a8) {
                int n2 = a2 = 0;
                while (true) {
                    if (n2 >= 5) break;
                    int n3 = 2 + a2 + a3 * 5;
                    int n4 = 80 + a2 * 18;
                    a7.addSlotToContainer(new Slot((IInventory)a6, n3, n4, 18 + a3 * 18));
                    n2 = ++a2;
                }
                n = ++a3;
            }
        }
        int n = a3 = 0;
        while (true) {
            if (n >= 3) break;
            int n5 = a2 = 0;
            while (true) {
                if (n5 >= 9) break;
                int n6 = a2 + a3 * 9 + 9;
                int n7 = 8 + a2 * 18;
                a7.addSlotToContainer(new Slot((IInventory)a, n6, n7, 102 + a3 * 18 + a9));
                n5 = ++a2;
            }
            n = ++a3;
        }
        int n8 = a3 = 0;
        while (true) {
            if (n8 >= 9) break;
            int n9 = a3++;
            a7.addSlotToContainer(new Slot((IInventory)a, n9, 8 + n9 * 18, 160 + a9));
            n8 = a3;
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerHorseInventory a2;
        if (a2.horseInventory.isUseableByPlayer(a) && a2.theHorse.isPlayerSleeping() && a2.theHorse.getDistanceToEntity(a) < 8.0f) {
            return true;
        }
        return false;
    }
}

