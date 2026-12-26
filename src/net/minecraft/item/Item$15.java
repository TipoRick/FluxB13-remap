/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.item.ItemStack;

public final class Item$15
implements Function {
    public String apply(ItemStack a) {
        return BlockPlanks$EnumType.byMetadata(a.getMetadata()).getName();
    }

    public Item$15() {
        Item$15 a;
    }
}

