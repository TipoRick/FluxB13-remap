/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerVoronoiZoom
extends GenLayer {
    /*
     * WARNING - void declaration
     */
    public GenLayerVoronoiZoom(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerVoronoiZoom a2;
        a2.parent = genLayer;
    }

    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        int a6;
        GenLayerVoronoiZoom a7;
        a -= 2;
        a2 -= 2;
        int a8 = a >> 2;
        int a9 = a2 >> 2;
        int a10 = (a3 >> 2) + 2;
        int a11 = (a4 >> 2) + 2;
        int[] a12 = a7.parent.getInts(a8, a9, a10, a11);
        int a13 = a10 - 1 << 2;
        int a14 = a11 - 1 << 2;
        int[] a15 = IntCache.getIntCache(a13 * a14);
        int n = a6 = 0;
        while (true) {
            if (n >= a11 - 1) break;
            a5 = 0;
            int a16 = a12[a5 + 0 + (a6 + 0) * a10];
            int a17 = a12[a5 + 0 + (a6 + 1) * a10];
            int n2 = a5;
            while (true) {
                int a18;
                if (n2 >= a10 - 1) break;
                double d = 3.6;
                GenLayerVoronoiZoom genLayerVoronoiZoom = a7;
                GenLayerVoronoiZoom genLayerVoronoiZoom2 = a7;
                genLayerVoronoiZoom2.initChunkSeed(a5 + a8 << 2, a6 + a9 << 2);
                double a19 = ((double)genLayerVoronoiZoom.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                double a20 = ((double)genLayerVoronoiZoom2.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                genLayerVoronoiZoom.initChunkSeed(a5 + a8 + 1 << 2, a6 + a9 << 2);
                double a21 = ((double)genLayerVoronoiZoom.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                double a22 = ((double)genLayerVoronoiZoom.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                genLayerVoronoiZoom.initChunkSeed(a5 + a8 << 2, a6 + a9 + 1 << 2);
                double a23 = ((double)genLayerVoronoiZoom.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                double a24 = ((double)genLayerVoronoiZoom.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                genLayerVoronoiZoom.initChunkSeed(a5 + a8 + 1 << 2, a6 + a9 + 1 << 2);
                double a25 = ((double)genLayerVoronoiZoom.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                double a26 = ((double)genLayerVoronoiZoom.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                int a27 = a12[a5 + 1 + (a6 + 0) * a10] & 0xFF;
                int a28 = a12[a5 + 1 + (a6 + 1) * a10] & 0xFF;
                int n3 = a18 = 0;
                while (true) {
                    int a29;
                    if (n3 >= 4) break;
                    int a30 = ((a6 << 2) + a18) * a13 + (a5 << 2);
                    int n4 = a29 = 0;
                    while (true) {
                        if (n4 >= 4) break;
                        double a31 = ((double)a18 - a20) * ((double)a18 - a20) + ((double)a29 - a19) * ((double)a29 - a19);
                        double a32 = ((double)a18 - a22) * ((double)a18 - a22) + ((double)a29 - a21) * ((double)a29 - a21);
                        double a33 = ((double)a18 - a24) * ((double)a18 - a24) + ((double)a29 - a23) * ((double)a29 - a23);
                        double a34 = ((double)a18 - a26) * ((double)a18 - a26) + ((double)a29 - a25) * ((double)a29 - a25);
                        a15[a30++] = a31 < a32 && a31 < a33 && a31 < a34 ? a16 : (a32 < a31 && a32 < a33 && a32 < a34 ? a27 : (a33 < a31 && a33 < a32 && a33 < a34 ? a17 : a28));
                        n4 = ++a29;
                    }
                    n3 = ++a18;
                }
                a16 = a27;
                a17 = a28;
                n2 = ++a5;
            }
            n = ++a6;
        }
        int[] a22 = IntCache.getIntCache(a3 * a4);
        int n5 = a5 = 0;
        while (n5 < a4) {
            System.arraycopy(a15, (a5 + (a2 & 3)) * a13 + (a & 3), a22, a5++ * a3, a3);
            n5 = a5;
        }
        return a22;
    }
}

