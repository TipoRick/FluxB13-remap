/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.creativetab;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;

public final class CreativeTabs$4
extends CreativeTabs {
    public CreativeTabs$4(int a, String a2) {
        super(a, a2);
        CreativeTabs$4 a3;
    }

    @Override
    public Item getTabIconItem() {
        return Item.getItemFromBlock(Blocks.trapped_chest);
    }
}

