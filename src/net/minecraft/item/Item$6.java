/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockSandStone$EnumType;
import net.minecraft.item.ItemStack;

public final class Item$6
implements Function {
    public String apply(ItemStack a) {
        return BlockSandStone$EnumType.byMetadata(a.getMetadata()).getUnlocalizedName();
    }

    public Item$6() {
        Item$6 a;
    }
}

