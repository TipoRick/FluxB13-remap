/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerAddIsland
extends GenLayer {
    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerAddIsland a6;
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
                int a14 = a11[a13 + 0 + (a5 + 0) * a9];
                int a15 = a11[a13 + 2 + (a5 + 0) * a9];
                int a16 = a11[a13 + 0 + (a5 + 2) * a9];
                int a17 = a11[a13 + 2 + (a5 + 2) * a9];
                int a18 = a11[a13 + 1 + (a5 + 1) * a9];
                a6.initChunkSeed(a13 + a, a5 + a2);
                if (a18 != 0 || a14 == 0 && a15 == 0 && a16 == 0 && a17 == 0) {
                    a12[a13 + a5 * a3] = a18 > 0 && (a14 == 0 || a15 == 0 || a16 == 0 || a17 == 0) ? (a6.nextInt(5) == 0 ? (a18 == 4 ? 4 : 0) : a18) : a18;
                } else {
                    int a19 = 1;
                    int a20 = 1;
                    if (a14 != 0) {
                        int n3 = a6.nextInt(a19);
                        ++a19;
                        if (n3 == 0) {
                            a20 = a14;
                        }
                    }
                    if (a15 != 0) {
                        int n4 = a6.nextInt(a19);
                        ++a19;
                        if (n4 == 0) {
                            a20 = a15;
                        }
                    }
                    if (a16 != 0) {
                        int n5 = a6.nextInt(a19);
                        ++a19;
                        if (n5 == 0) {
                            a20 = a16;
                        }
                    }
                    if (a17 != 0) {
                        int n6 = a6.nextInt(a19);
                        ++a19;
                        if (n6 == 0) {
                            a20 = a17;
                        }
                    }
                    a12[a13 + a5 * a3] = a6.nextInt(3) == 0 ? a20 : (a20 == 4 ? 4 : 0);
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
    public GenLayerAddIsland(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerAddIsland a2;
        a2.parent = genLayer;
    }
}

