/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.UnmodifiableIterator
 */
package net.minecraft.util;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import net.minecraft.item.crafting.RecipesBanners$1;
import net.minecraft.util.Cartesian;

public class Cartesian$Product$ProductIterator
extends UnmodifiableIterator {
    private int index;
    private final Iterator[] iterators;
    private final Iterable[] iterables;
    private final Object[] results;

    private void endOfData() {
        Cartesian$Product$ProductIterator a;
        Cartesian$Product$ProductIterator cartesian$Product$ProductIterator = a;
        cartesian$Product$ProductIterator.index = -1;
        Arrays.fill(cartesian$Product$ProductIterator.iterators, null);
        Arrays.fill(cartesian$Product$ProductIterator.results, null);
    }

    public Object[] next() {
        Cartesian$Product$ProductIterator a;
        if (!a.hasNext()) {
            throw new NoSuchElementException();
        }
        Cartesian$Product$ProductIterator cartesian$Product$ProductIterator = a;
        while (cartesian$Product$ProductIterator.index < a.iterators.length) {
            Cartesian$Product$ProductIterator cartesian$Product$ProductIterator2 = a;
            Cartesian$Product$ProductIterator cartesian$Product$ProductIterator3 = a;
            cartesian$Product$ProductIterator = cartesian$Product$ProductIterator3;
            Cartesian$Product$ProductIterator cartesian$Product$ProductIterator4 = a;
            cartesian$Product$ProductIterator2.results[cartesian$Product$ProductIterator3.index] = cartesian$Product$ProductIterator4.iterators[cartesian$Product$ProductIterator4.index].next();
            ++cartesian$Product$ProductIterator2.index;
        }
        return (Object[])a.results.clone();
    }

    /*
     * WARNING - void declaration
     */
    private Cartesian$Product$ProductIterator(Class clazz, Iterable[] iterableArray) {
        void a;
        int a2;
        Cartesian$Product$ProductIterator a3;
        Cartesian$Product$ProductIterator cartesian$Product$ProductIterator = this;
        cartesian$Product$ProductIterator.index = -2;
        cartesian$Product$ProductIterator.iterables = iterableArray;
        a3.iterators = (Iterator[])Cartesian.access$200(Iterator.class, a3.iterables.length);
        int n = a2 = 0;
        while (n < a3.iterables.length) {
            void a4;
            int n2 = a2++;
            a3.iterators[n2] = a4[n2].iterator();
            n = a2;
        }
        a3.results = Cartesian.access$200((Class)a, a3.iterators.length);
    }

    public boolean hasNext() {
        Cartesian$Product$ProductIterator cartesian$Product$ProductIterator;
        block9: {
            Cartesian$Product$ProductIterator a;
            if (a.index == -2) {
                int n;
                Cartesian$Product$ProductIterator cartesian$Product$ProductIterator2 = a;
                cartesian$Product$ProductIterator2.index = 0;
                Iterator[] iteratorArray = cartesian$Product$ProductIterator2.iterators;
                int n2 = cartesian$Product$ProductIterator2.iterators.length;
                int n3 = n = 0;
                while (n3 < n2) {
                    if (!iteratorArray[n].hasNext()) {
                        a.endOfData();
                        break;
                    }
                    n3 = ++n;
                }
                return true;
            }
            Cartesian$Product$ProductIterator cartesian$Product$ProductIterator3 = a;
            if (cartesian$Product$ProductIterator3.index >= cartesian$Product$ProductIterator3.iterators.length) {
                a.index = a.iterators.length - 1;
                Cartesian$Product$ProductIterator cartesian$Product$ProductIterator4 = a;
                while (cartesian$Product$ProductIterator4.index >= 0) {
                    Cartesian$Product$ProductIterator cartesian$Product$ProductIterator5 = a;
                    Iterator a2 = cartesian$Product$ProductIterator5.iterators[cartesian$Product$ProductIterator5.index];
                    if (a2.hasNext()) {
                        cartesian$Product$ProductIterator = a;
                        break block9;
                    }
                    Cartesian$Product$ProductIterator cartesian$Product$ProductIterator6 = a;
                    if (a.index == 0) {
                        cartesian$Product$ProductIterator6.endOfData();
                        cartesian$Product$ProductIterator = a;
                        break block9;
                    }
                    a2 = cartesian$Product$ProductIterator6.iterables[a.index].iterator();
                    Cartesian$Product$ProductIterator cartesian$Product$ProductIterator7 = a;
                    cartesian$Product$ProductIterator7.iterators[cartesian$Product$ProductIterator7.index] = a2;
                    Cartesian$Product$ProductIterator cartesian$Product$ProductIterator8 = a;
                    if (!cartesian$Product$ProductIterator7.iterators[cartesian$Product$ProductIterator7.index].hasNext()) {
                        cartesian$Product$ProductIterator8.endOfData();
                        cartesian$Product$ProductIterator = a;
                        break block9;
                    }
                    --cartesian$Product$ProductIterator8.index;
                    cartesian$Product$ProductIterator4 = a;
                }
            }
            cartesian$Product$ProductIterator = a;
        }
        if (cartesian$Product$ProductIterator.index >= 0) {
            return true;
        }
        return false;
    }

    public Cartesian$Product$ProductIterator(Class a, Iterable[] a2, RecipesBanners.1 a3) {
        a4(a, a2);
        Cartesian$Product$ProductIterator a4;
    }
}

