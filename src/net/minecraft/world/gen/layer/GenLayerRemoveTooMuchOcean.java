/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerRemoveTooMuchOcean
extends GenLayer {
    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerRemoveTooMuchOcean a6;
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
                int[] nArray;
                int a14 = a11[a13 + 0 + (a5 + 1) * a9];
                int a15 = a11[a13 + 2 + (a5 + 1) * a9];
                int a16 = a11[a13 + 1 + (a5 + 0) * a9];
                int a17 = a11[a13 + 1 + (a5 + 2) * a9];
                int a18 = a11[a13 + 1 + (a5 + 1) * a9];
                if (a14 == a15 && a16 == a17) {
                    GenLayerRemoveTooMuchOcean genLayerRemoveTooMuchOcean = a6;
                    genLayerRemoveTooMuchOcean.initChunkSeed(a13 + a, a5 + a2);
                    if (genLayerRemoveTooMuchOcean.nextInt(2) == 0) {
                        a18 = a14;
                        nArray = a12;
                    } else {
                        a18 = a16;
                        nArray = a12;
                    }
                } else {
                    if (a14 == a15) {
                        a18 = a14;
                    }
                    if (a16 == a17) {
                        a18 = a16;
                    }
                    nArray = a12;
                }
                int n3 = a13 + a5 * a3;
                nArray[n3] = a18;
                n2 = ++a13;
            }
            n = ++a5;
        }
        return a12;
    }

    /*
     * WARNING - void declaration
     */
    public GenLayerRemoveTooMuchOcean(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerRemoveTooMuchOcean a2;
        a2.parent = genLayer;
    }
}

