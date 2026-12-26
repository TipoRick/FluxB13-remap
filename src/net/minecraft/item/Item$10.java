/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockPrismarine$EnumType;
import net.minecraft.item.ItemStack;

public final class Item$10
implements Function {
    public String apply(ItemStack a) {
        return BlockPrismarine$EnumType.byMetadata(a.getMetadata()).getUnlocalizedName();
    }

    public Item$10() {
        Item$10 a;
    }
}

