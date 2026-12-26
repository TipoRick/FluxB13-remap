/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public class IntegerCache {
    private static final Integer[] CACHE = new Integer[65535];

    static {
        int a = 0;
        int a2 = CACHE.length;
        int n = a;
        while (n < a2) {
            int n2 = a++;
            IntegerCache.CACHE[n2] = n2;
            n = a;
        }
    }

    public IntegerCache() {
        IntegerCache a;
    }

    public static Integer getInteger(int a) {
        if (a > 0 && a < CACHE.length) {
            return CACHE[a];
        }
        return a;
    }
}

