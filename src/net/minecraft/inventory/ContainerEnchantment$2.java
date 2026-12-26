/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.inventory.ContainerEnchantment;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerEnchantment$2
extends Slot {
    public final ContainerEnchantment field_75227_a;

    @Override
    public int getSlotStackLimit() {
        return 1;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerEnchantment$2(ContainerEnchantment containerEnchantment, IInventory iInventory, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        ContainerEnchantment$2 a4;
        void a5;
        a4.field_75227_a = a5;
        super(iInventory, (int)a3, (int)a2, (int)a);
    }

    @Override
    public boolean isItemValid(ItemStack a) {
        return true;
    }
}

