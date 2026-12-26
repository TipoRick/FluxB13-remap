/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerIsland
extends GenLayer {
    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        int[] a6 = IntCache.getIntCache(a3 * a4);
        int n = a5 = 0;
        while (n < a4) {
            int a7;
            int n2 = a7 = 0;
            while (n2 < a3) {
                GenLayerIsland a8;
                int n3 = a7;
                a8.initChunkSeed(a + n3, a2 + a5);
                a6[n3 + a5 * a3] = a8.nextInt(10) == 0 ? 1 : 0;
                n2 = ++a7;
            }
            n = ++a5;
        }
        if (a > -a3 && a <= 0 && a2 > -a4 && a2 <= 0) {
            a6[-a + -a2 * a3] = 1;
        }
        return a6;
    }

    public GenLayerIsland(long a) {
        super.initWorldGenSeed(a);
        GenLayerIsland a2;
    }
}

