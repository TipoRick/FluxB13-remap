/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class ItemCloth
extends ItemBlock {
    /*
     * WARNING - void declaration
     */
    public ItemCloth(Block block) {
        void a;
        ItemCloth a2;
        ItemCloth itemCloth = a2;
        super((Block)a);
        itemCloth.setMaxDamage(0);
        a2.setHasSubtypes(true);
    }

    @Override
    public int getMetadata(int a) {
        return a;
    }

    @Override
    public String getUnlocalizedName(ItemStack a) {
        ItemCloth a2;
        return new StringBuilder().insert(0, super.getUnlocalizedName()).append(".").append(EnumDyeColor.byMetadata(a.getMetadata()).getName()).toString();
    }
}

