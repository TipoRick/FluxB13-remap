/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemBook
extends Item {
    @Override
    public boolean isItemTool(ItemStack a) {
        if (a.itemDamage == 1) {
            return true;
        }
        return false;
    }

    public ItemBook() {
        ItemBook a;
    }

    @Override
    public int getItemEnchantability() {
        return 1;
    }
}

