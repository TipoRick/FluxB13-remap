/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityFurnace;

public class SlotFurnaceFuel
extends Slot {
    public SlotFurnaceFuel(IInventory a, int a2, int a3, int a4) {
        super(a, a2, a3, a4);
        SlotFurnaceFuel a5;
    }

    @Override
    public int getItemStackLimit(ItemStack a) {
        SlotFurnaceFuel a2;
        if (SlotFurnaceFuel.isItemValid(a)) {
            return 1;
        }
        return super.getItemStackLimit(a);
    }

    public static boolean isItemValid(ItemStack a) {
        if (a != null && a.getItem() != null && a.getItem() == Items.record_mall) {
            return true;
        }
        return false;
    }

    public boolean isBucket(ItemStack a) {
        if (TileEntityFurnace.isItemFuel(a) || SlotFurnaceFuel.isItemValid(a)) {
            return true;
        }
        return false;
    }
}

