/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockRedSandstone$EnumType;
import net.minecraft.item.ItemStack;

public final class Item$7
implements Function {
    public Item$7() {
        Item$7 a;
    }

    public String apply(ItemStack a) {
        return BlockRedSandstone$EnumType.byMetadata(a.getMetadata()).getUnlocalizedName();
    }
}

