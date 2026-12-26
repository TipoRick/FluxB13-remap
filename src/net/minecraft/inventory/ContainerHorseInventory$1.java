/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerHorseInventory;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerHorseInventory$1
extends Slot {
    public final ContainerHorseInventory field_111239_a;

    @Override
    public boolean isItemValid(ItemStack a) {
        ContainerHorseInventory$1 a2;
        if (super.isItemValid(a) && a.getItem() == Items.oak_door && !a2.getHasStack()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerHorseInventory$1(ContainerHorseInventory containerHorseInventory, IInventory iInventory, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        ContainerHorseInventory$1 a4;
        void a5;
        a4.field_111239_a = a5;
        super(iInventory, (int)a3, (int)a2, (int)a);
    }
}

