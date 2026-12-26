/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockWall$EnumType;
import net.minecraft.item.ItemStack;

public final class Item$13
implements Function {
    public Item$13() {
        Item$13 a;
    }

    public String apply(ItemStack a) {
        return BlockWall$EnumType.byMetadata(a.getMetadata()).getUnlocalizedName();
    }
}

