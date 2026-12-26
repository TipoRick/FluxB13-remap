/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockFlower$EnumFlowerColor;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.item.ItemStack;

public final class Item$2
implements Function {
    public String apply(ItemStack a) {
        return BlockFlower$EnumFlowerType.getType(BlockFlower$EnumFlowerColor.RED, a.getMetadata()).getUnlocalizedName();
    }

    public Item$2() {
        Item$2 a;
    }
}

