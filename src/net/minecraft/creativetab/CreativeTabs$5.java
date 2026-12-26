/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.creativetab;

import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;

public final class CreativeTabs$5
extends CreativeTabs {
    @Override
    public Item getTabIconItem() {
        return Item.getItemFromBlock(Blocks.double_plant);
    }

    public CreativeTabs$5(int a, String a2) {
        super(a, a2);
        CreativeTabs$5 a3;
    }

    @Override
    public int getIconItemDamage() {
        return BlockDoublePlant$EnumPlantType.FERN.getMeta();
    }
}

