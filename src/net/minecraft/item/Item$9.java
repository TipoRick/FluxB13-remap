/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.item.ItemStack;

public final class Item$9
implements Function {
    public String apply(ItemStack a) {
        return BlockDirt$DirtType.byMetadata(a.getMetadata()).getName();
    }

    public Item$9() {
        Item$9 a;
    }
}

