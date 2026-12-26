/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockSand$EnumType;
import net.minecraft.item.ItemStack;

public final class Item$17
implements Function {
    public Item$17() {
        Item$17 a;
    }

    public String apply(ItemStack a) {
        return BlockSand$EnumType.byMetadata(a.getMetadata()).getName();
    }
}

