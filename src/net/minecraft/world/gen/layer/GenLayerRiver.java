/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerRiver
extends GenLayer {
    private int func_151630_c(int a) {
        if (a >= 2) {
            return 2 + (a & 1);
        }
        return a;
    }

    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerRiver a6;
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
                GenLayerRiver genLayerRiver = a6;
                GenLayerRiver genLayerRiver2 = a6;
                int a14 = genLayerRiver2.func_151630_c(a11[a13 + 0 + (a5 + 1) * a9]);
                int a15 = genLayerRiver2.func_151630_c(a11[a13 + 2 + (a5 + 1) * a9]);
                int a16 = a6.func_151630_c(a11[a13 + 1 + (a5 + 0) * a9]);
                int a17 = genLayerRiver.func_151630_c(a11[a13 + 1 + (a5 + 2) * a9]);
                int a18 = genLayerRiver.func_151630_c(a11[a13 + 1 + (a5 + 1) * a9]);
                a12[a13 + a5 * a3] = a18 == a14 && a18 == a16 && a18 == a15 && a18 == a17 ? -1 : BiomeGenBase.mesaPlateau_F.fillerBlockMetadata;
                n2 = ++a13;
            }
            n = ++a5;
        }
        return a12;
    }

    /*
     * WARNING - void declaration
     */
    public GenLayerRiver(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerRiver a2;
        a2.parent = genLayer;
    }
}

