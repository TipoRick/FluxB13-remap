/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.layer;

import com.google.common.collect.Lists;
import java.util.List;

public class IntCache {
    private static List freeSmallArrays;
    private static List inUseSmallArrays;
    private static List freeLargeArrays;
    private static List inUseLargeArrays;
    private static int intCacheSize;

    public static synchronized String getCacheSizes() {
        return new StringBuilder().insert(0, "cache: ").append(inUseLargeArrays.size()).append(", tcache: ").append(freeSmallArrays.size()).append(", allocated: ").append(freeLargeArrays.size()).append(", tallocated: ").append(inUseSmallArrays.size()).toString();
    }

    public static void resetIntCache() {
        intCacheSize = 256;
        freeSmallArrays = Lists.newArrayList();
        inUseSmallArrays = Lists.newArrayList();
        inUseLargeArrays = Lists.newArrayList();
        freeLargeArrays = Lists.newArrayList();
    }

    static {
        if (!inUseLargeArrays.isEmpty()) {
            inUseLargeArrays.remove(inUseLargeArrays.size() - 1);
        }
        if (!freeSmallArrays.isEmpty()) {
            freeSmallArrays.remove(freeSmallArrays.size() - 1);
        }
        inUseLargeArrays.addAll(freeLargeArrays);
        freeSmallArrays.addAll(inUseSmallArrays);
        freeLargeArrays.clear();
        inUseSmallArrays.clear();
    }

    public IntCache() {
        IntCache a;
    }

    public static synchronized int[] getIntCache(int a) {
        if (a <= 256) {
            if (freeSmallArrays.isEmpty()) {
                int[] a2 = new int[256];
                inUseSmallArrays.add(a2);
                return a2;
            }
            int[] a3 = (int[])freeSmallArrays.remove(freeSmallArrays.size() - 1);
            inUseSmallArrays.add(a3);
            return a3;
        }
        if (a > intCacheSize) {
            intCacheSize = a;
            inUseLargeArrays.clear();
            freeLargeArrays.clear();
            int[] a4 = new int[intCacheSize];
            freeLargeArrays.add(a4);
            return a4;
        }
        if (inUseLargeArrays.isEmpty()) {
            int[] a5 = new int[intCacheSize];
            freeLargeArrays.add(a5);
            return a5;
        }
        int[] a6 = (int[])inUseLargeArrays.remove(inUseLargeArrays.size() - 1);
        freeLargeArrays.add(a6);
        return a6;
    }
}

