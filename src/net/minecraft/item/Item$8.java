/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.item.ItemStack;

public final class Item$8
implements Function {
    public String apply(ItemStack a) {
        return BlockStone$EnumType.byMetadata(a.getMetadata()).getName();
    }

    public Item$8() {
        Item$8 a;
    }
}

