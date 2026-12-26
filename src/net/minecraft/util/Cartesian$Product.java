/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Collections;
import java.util.Iterator;
import net.minecraft.item.crafting.RecipesBanners$1;
import net.minecraft.util.Cartesian;
import net.minecraft.util.Cartesian$Product$ProductIterator;

public class Cartesian$Product
implements Iterable {
    private final Iterable[] iterables;
    private final Class clazz;

    public Iterator iterator() {
        Cartesian$Product a;
        if (a.iterables.length <= 0) {
            return Collections.singletonList(Cartesian.access$200(a.clazz, 0)).iterator();
        }
        Cartesian$Product cartesian$Product = a;
        return new Cartesian$Product$ProductIterator(cartesian$Product.clazz, cartesian$Product.iterables, null);
    }

    public Cartesian$Product(Class a, Iterable[] a2, RecipesBanners$1 a3) {
        a4(a, a2);
        Cartesian$Product a4;
    }

    /*
     * WARNING - void declaration
     */
    private Cartesian$Product(Class clazz, Iterable[] iterableArray) {
        void a;
        Cartesian$Product a2;
        Cartesian$Product cartesian$Product = a2;
        cartesian$Product.clazz = a;
        cartesian$Product.iterables = iterableArray;
    }
}

