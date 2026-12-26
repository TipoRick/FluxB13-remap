/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerSmooth
extends GenLayer {
    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerSmooth a6;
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
                int a14 = a11[a13 + 1 + (a5 + 1) * a9];
                a6.initChunkSeed(a13 + a, a5 + a2);
                if (a14 == 0) {
                    a12[a13 + a5 * a3] = 0;
                } else {
                    int[] nArray;
                    int a15 = a6.nextInt(6);
                    if (a15 == 0) {
                        a15 = 4;
                        nArray = a12;
                    } else if (a15 <= 1) {
                        a15 = 3;
                        nArray = a12;
                    } else {
                        a15 = 1;
                        nArray = a12;
                    }
                    nArray[a13 + a5 * a3] = a15;
                }
                n2 = ++a13;
            }
            n = ++a5;
        }
        return a12;
    }

    /*
     * WARNING - void declaration
     */
    public GenLayerSmooth(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerSmooth a2;
        a2.parent = genLayer;
    }
}

