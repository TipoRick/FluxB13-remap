/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.item.ItemStack;

public final class Item$14
implements Function {
    public Item$14() {
        Item$14 a;
    }

    public String apply(ItemStack a) {
        return BlockDoublePlant$EnumPlantType.byMetadata(a.getMetadata()).getName();
    }
}

