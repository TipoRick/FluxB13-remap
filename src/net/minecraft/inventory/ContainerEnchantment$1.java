/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.inventory.ContainerEnchantment;
import net.minecraft.inventory.InventoryBasic;

public class ContainerEnchantment$1
extends InventoryBasic {
    public final ContainerEnchantment field_70484_a;

    @Override
    public void markDirty() {
        ContainerEnchantment$1 a;
        ContainerEnchantment$1 containerEnchantment$1 = a;
        super.markDirty();
        containerEnchantment$1.field_70484_a.onCraftMatrixChanged(a);
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerEnchantment$1(ContainerEnchantment containerEnchantment, String string, boolean bl, int n) {
        void a;
        void a2;
        ContainerEnchantment$1 a3;
        void a4;
        a3.field_70484_a = a4;
        super(string, (boolean)a2, (int)a);
    }
}

