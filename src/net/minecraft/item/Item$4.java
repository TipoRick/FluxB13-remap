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

public final class Item$4
implements Function {
    public Item$4() {
        Item$4 a;
    }

    public String apply(ItemStack a) {
        return BlockPlanks$EnumType.byMetadata(a.getMetadata() + 4).getName();
    }
}

