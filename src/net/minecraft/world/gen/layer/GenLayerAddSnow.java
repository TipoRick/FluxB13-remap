/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerAddSnow
extends GenLayer {
    /*
     * WARNING - void declaration
     */
    public GenLayerAddSnow(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerAddSnow a2;
        a2.parent = genLayer;
    }

    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerAddSnow a6;
        int[] a7 = a6.parent.getInts(a, a2, a3, a4);
        int[] a8 = IntCache.getIntCache(a3 * a4);
        int n = a5 = 0;
        while (n < a4) {
            int a9;
            int n2 = a9 = 0;
            while (n2 < a3) {
                int n3 = a9;
                a6.initChunkSeed(n3 + a, a5 + a2);
                a8[n3 + a5 * a3] = a7[a9 + a5 * a3] > 0 ? a6.nextInt(299999) + 2 : 0;
                n2 = ++a9;
            }
            n = ++a5;
        }
        return a8;
    }
}

