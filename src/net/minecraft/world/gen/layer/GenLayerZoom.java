/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerZoom
extends GenLayer {
    public static GenLayer magnify(long a, GenLayer a2, int a3) {
        int a4;
        GenLayer a5 = a2;
        int n = a4 = 0;
        while (n < a3) {
            long l = a + (long)a4;
            a5 = new GenLayerZoom(l, a5);
            n = ++a4;
        }
        return a5;
    }

    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        int a6;
        GenLayerZoom a7;
        int a8 = a >> 1;
        int a9 = a2 >> 1;
        int a10 = (a3 >> 1) + 2;
        int a11 = (a4 >> 1) + 2;
        int[] a12 = a7.parent.getInts(a8, a9, a10, a11);
        int a13 = a10 - 1 << 1;
        int a14 = a11 - 1 << 1;
        int[] a15 = IntCache.getIntCache(a13 * a14);
        int n = a6 = 0;
        while (true) {
            if (n >= a11 - 1) break;
            a5 = (a6 << 1) * a13;
            int a16 = 0;
            int a17 = a12[a16 + 0 + (a6 + 0) * a10];
            int a18 = a12[a16 + 0 + (a6 + 1) * a10];
            int n2 = a16;
            while (true) {
                if (n2 >= a10 - 1) break;
                a7.initChunkSeed(a16 + a8 << 1, a6 + a9 << 1);
                int a19 = a12[a16 + 1 + (a6 + 0) * a10];
                int a20 = a12[a16 + 1 + (a6 + 1) * a10];
                int[] nArray = a15;
                int n3 = a5++;
                a15[n3] = a17;
                int[] nArray2 = new int[2];
                nArray2[0] = a17;
                nArray2[1] = a18;
                nArray[n3 + a13] = a7.selectRandom(nArray2);
                int[] nArray3 = new int[2];
                nArray3[0] = a17;
                nArray3[1] = a19;
                a15[a5] = a7.selectRandom(nArray3);
                int n4 = a5 + a13;
                ++a5;
                nArray[n4] = a7.selectModeOrRandom(a17, a19, a18, a20);
                a17 = a19;
                a18 = a20;
                n2 = ++a16;
            }
            n = ++a6;
        }
        int[] a22 = IntCache.getIntCache(a3 * a4);
        int n5 = a5 = 0;
        while (n5 < a4) {
            System.arraycopy(a15, (a5 + (a2 & 1)) * a13 + (a & 1), a22, a5++ * a3, a3);
            n5 = a5;
        }
        return a22;
    }

    /*
     * WARNING - void declaration
     */
    public GenLayerZoom(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerZoom a2;
        a2.parent = genLayer;
    }
}

