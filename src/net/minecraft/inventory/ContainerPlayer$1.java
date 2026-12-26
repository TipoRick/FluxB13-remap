/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ContainerPlayer$1
extends Slot {
    public final ContainerPlayer field_75235_b;
    public final int field_75236_a;

    @Override
    public boolean isItemValid(ItemStack a) {
        ContainerPlayer$1 a2;
        if (a == null) {
            return false;
        }
        if (a.getItem() instanceof ItemArmor) {
            if (((ItemArmor)a.getItem()).renderIndex == a2.field_75236_a) {
                return true;
            }
            return false;
        }
        if (a.getItem() != Item.getItemFromBlock(Blocks.sandstone) && a.getItem() != Items.record_strad) {
            return false;
        }
        if (a2.field_75236_a == 0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerPlayer$1(ContainerPlayer containerPlayer, IInventory iInventory, int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        ContainerPlayer$1 a4;
        void a5;
        a4.field_75235_b = a5;
        a4.field_75236_a = n4;
        super(iInventory, (int)a3, (int)a2, (int)a);
    }

    @Override
    public int getSlotStackLimit() {
        return 1;
    }

    @Override
    public String getSlotTexture() {
        ContainerPlayer$1 a;
        return ItemArmor.EMPTY_SLOT_NAMES[a.field_75236_a];
    }
}

