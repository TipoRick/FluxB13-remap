/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockStoneBrick$EnumType;
import net.minecraft.item.ItemStack;

public final class Item$11
implements Function {
    public String apply(ItemStack a) {
        return BlockStoneBrick$EnumType.byMetadata(a.getMetadata()).getUnlocalizedName();
    }

    public Item$11() {
        Item$11 a;
    }
}

