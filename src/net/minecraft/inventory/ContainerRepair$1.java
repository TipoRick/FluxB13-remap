/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.inventory.ContainerRepair;
import net.minecraft.inventory.InventoryBasic;

public class ContainerRepair$1
extends InventoryBasic {
    public final ContainerRepair field_135010_a;

    /*
     * WARNING - void declaration
     */
    public ContainerRepair$1(ContainerRepair containerRepair, String string, boolean bl, int n) {
        void a;
        void a2;
        ContainerRepair$1 a3;
        void a4;
        a3.field_135010_a = a4;
        super(string, (boolean)a2, (int)a);
    }

    @Override
    public void markDirty() {
        ContainerRepair$1 a;
        ContainerRepair$1 containerRepair$1 = a;
        super.markDirty();
        containerRepair$1.field_135010_a.onCraftMatrixChanged(a);
    }
}

