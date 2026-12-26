/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.item.ItemStack;

public final class Item$1
implements Function {
    public Item$1() {
        Item$1 a;
    }

    public String apply(ItemStack a) {
        return BlockSilverfish$EnumType.byMetadata(a.getMetadata()).getName();
    }
}

