/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.util.WeightedRandom$Item;

public class WeightedRandom {
    public WeightedRandom() {
        WeightedRandom a;
    }

    public static String method133(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 2 << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 5 << 3 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public static WeightedRandom$Item getRandomItem(Random a, Collection a2, int a3) {
        if (a3 <= 0) {
            throw new IllegalArgumentException();
        }
        int a4 = a.nextInt(a3);
        return WeightedRandom.getRandomItem(a2, a4);
    }

    public static int getTotalWeight(Collection a) {
        Iterator iterator;
        int a2 = 0;
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            WeightedRandom$Item a3 = (WeightedRandom$Item)iterator.next();
            a2 += a3.itemWeight;
            iterator2 = iterator;
        }
        return a2;
    }

    public static WeightedRandom$Item getRandomItem(Random a, Collection a2) {
        Collection collection = a2;
        return WeightedRandom.getRandomItem(a, collection, WeightedRandom.getTotalWeight(collection));
    }

    public static WeightedRandom$Item getRandomItem(Collection a, int a2) {
        for (WeightedRandom$Item a3 : a) {
            if ((a2 -= a3.itemWeight) >= 0) continue;
            return a3;
        }
        return null;
    }
}

