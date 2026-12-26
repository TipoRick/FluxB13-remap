/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.util;

import com.google.common.base.Function;
import java.util.Arrays;
import java.util.List;
import net.minecraft.item.crafting.RecipesBanners$1;

public class Cartesian$GetList
implements Function {
    private Cartesian$GetList() {
        Cartesian$GetList a;
    }

    public Cartesian$GetList(RecipesBanners$1 a) {
        a2();
        Cartesian$GetList a2;
    }

    public List apply(Object[] a) {
        return Arrays.asList(a);
    }
}

