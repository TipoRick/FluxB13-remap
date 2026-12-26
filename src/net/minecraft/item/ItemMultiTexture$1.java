/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.item.ItemStack;

public class ItemMultiTexture$1
implements Function {
    public final String[] field_179542_a;

    public ItemMultiTexture$1(String[] stringArray) {
        ItemMultiTexture$1 a;
        a.field_179542_a = stringArray;
    }

    public String apply(ItemStack a) {
        ItemMultiTexture$1 a2;
        int a3 = a.getMetadata();
        if (a3 < 0 || a3 >= a2.field_179542_a.length) {
            a3 = 0;
        }
        return a2.field_179542_a[a3];
    }
}

