/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerBeacon$BeaconSlot
extends Slot {
    public final ContainerBeacon field_82876_a;

    @Override
    public int getSlotStackLimit() {
        return 1;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerBeacon$BeaconSlot(ContainerBeacon containerBeacon, IInventory iInventory, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        ContainerBeacon$BeaconSlot a4;
        void a5;
        a4.field_82876_a = a5;
        super(iInventory, (int)a3, (int)a2, (int)a);
    }

    @Override
    public boolean isItemValid(ItemStack a) {
        if (a == null) {
            return false;
        }
        if (a.getItem() == Items.iron_sword || a.getItem() == Items.blaze_powder || a.getItem() == Items.record_13 || a.getItem() == Items.magma_cream) {
            return true;
        }
        return false;
    }
}

