/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.item.ItemStack;

public final class Item$16
implements Function {
    public String apply(ItemStack a) {
        if ((a.getMetadata() & 1) == 1) {
            return "wet";
        }
        return "dry";
    }

    public Item$16() {
        Item$16 a;
    }
}

