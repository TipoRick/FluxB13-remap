/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerEnchantment;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;

public class ContainerEnchantment$3
extends Slot {
    public final ContainerEnchantment field_178172_a;

    @Override
    public boolean isItemValid(ItemStack a) {
        if (a.getItem() == Items.flint_and_steel && EnumDyeColor.byDyeDamage(a.getMetadata()) == EnumDyeColor.GREEN) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerEnchantment$3(ContainerEnchantment containerEnchantment, IInventory iInventory, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        ContainerEnchantment$3 a4;
        void a5;
        a4.field_178172_a = a5;
        super(iInventory, (int)a3, (int)a2, (int)a);
    }
}

