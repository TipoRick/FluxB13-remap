/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerRiverInit
extends GenLayer {
    /*
     * WARNING - void declaration
     */
    public GenLayerRiverInit(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerRiverInit a2;
        a2.parent = genLayer;
    }

    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerRiverInit a6;
        int a7 = a - 1;
        int a8 = a2 - 1;
        int a9 = a3 + 2;
        int a10 = a4 + 2;
        int[] a11 = a6.parent.getInts(a7, a8, a9, a10);
        int[] a12 = IntCache.getIntCache(a3 * a4);
        int n = a5 = 0;
        while (n < a4) {
            int a13;
            int n2 = a13 = 0;
            while (n2 < a3) {
                int a14;
                int a15 = a11[a13 + 1 + (a5 + 1 - 1) * (a3 + 2)];
                int a16 = a11[a13 + 1 + 1 + (a5 + 1) * (a3 + 2)];
                int a17 = a11[a13 + 1 - 1 + (a5 + 1) * (a3 + 2)];
                int a18 = a11[a13 + 1 + (a5 + 1 + 1) * (a3 + 2)];
                a12[a13 + a5 * a3] = a14 = a11[a13 + 1 + (a5 + 1) * a9];
                a6.initChunkSeed(a13 + a, a5 + a2);
                if (a14 == 0 && a15 == 0 && a16 == 0 && a17 == 0 && a18 == 0) {
                    if (a6.nextInt(2) == 0) {
                        a12[a13 + a5 * a3] = 1;
                    }
                }
                n2 = ++a13;
            }
            n = ++a5;
        }
        return a12;
    }
}

