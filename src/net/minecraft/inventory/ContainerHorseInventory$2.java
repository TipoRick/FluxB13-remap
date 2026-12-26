/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.inventory.ContainerHorseInventory;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerHorseInventory$2
extends Slot {
    public final EntityHorse field_111241_a;
    public final ContainerHorseInventory field_111240_b;

    /*
     * WARNING - void declaration
     */
    public ContainerHorseInventory$2(ContainerHorseInventory containerHorseInventory, IInventory iInventory, int n, int n2, int n3, EntityHorse entityHorse) {
        void a;
        void a2;
        void a3;
        ContainerHorseInventory$2 a4;
        void a5;
        a4.field_111240_b = a5;
        a4.field_111241_a = entityHorse;
        super(iInventory, (int)a3, (int)a2, (int)a);
    }

    @Override
    public boolean isItemValid(ItemStack a) {
        ContainerHorseInventory$2 a2;
        if (super.isItemValid(a) && a2.field_111241_a.isHorseSaddled() && EntityHorse.isArmorItem(a.getItem())) {
            return true;
        }
        return false;
    }

    @Override
    public boolean canBeHovered() {
        ContainerHorseInventory$2 a;
        return a.field_111241_a.isHorseSaddled();
    }
}

