/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenJungle;
import net.minecraft.world.biome.BiomeGenMesa;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerShore
extends GenLayer {
    private void func_151632_a(int[] a, int[] a2, int a3, int a4, int a5, int a6, int a7) {
        if (GenLayerShore.isBiomeOceanic(a6)) {
            a2[a3 + a4 * a5] = a6;
            return;
        }
        int a8 = a[a3 + 1 + (a4 + 1 - 1) * (a5 + 2)];
        int a9 = a[a3 + 1 + 1 + (a4 + 1) * (a5 + 2)];
        int a10 = a[a3 + 1 - 1 + (a4 + 1) * (a5 + 2)];
        int a11 = a[a3 + 1 + (a4 + 1 + 1) * (a5 + 2)];
        if (!(GenLayerShore.isBiomeOceanic(a8) || GenLayerShore.isBiomeOceanic(a9) || GenLayerShore.isBiomeOceanic(a10) || GenLayerShore.isBiomeOceanic(a11))) {
            a2[a3 + a4 * a5] = a6;
            return;
        }
        a2[a3 + a4 * a5] = a7;
    }

    private boolean func_151631_c(int a) {
        return BiomeGenBase.getBiome(a) instanceof BiomeGenMesa;
    }

    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerShore a6;
        int[] a7 = a6.parent.getInts(a - 1, a2 - 1, a3 + 2, a4 + 2);
        int[] a8 = IntCache.getIntCache(a3 * a4);
        int n = a5 = 0;
        while (n < a4) {
            int a9;
            int n2 = a9 = 0;
            while (n2 < a3) {
                int a10;
                int a11;
                int a12;
                int a13;
                int n3 = a9;
                a6.initChunkSeed(n3 + a, a5 + a2);
                int a14 = a7[n3 + 1 + (a5 + 1) * (a3 + 2)];
                BiomeGenBase a15 = BiomeGenBase.getBiome(a14);
                if (a14 == BiomeGenBase.mushroomIslandShore.fillerBlockMetadata) {
                    a13 = a7[a9 + 1 + (a5 + 1 - 1) * (a3 + 2)];
                    a12 = a7[a9 + 1 + 1 + (a5 + 1) * (a3 + 2)];
                    a11 = a7[a9 + 1 - 1 + (a5 + 1) * (a3 + 2)];
                    a10 = a7[a9 + 1 + (a5 + 1 + 1) * (a3 + 2)];
                    a8[a9 + a5 * a3] = a13 != BiomeGenBase.taigaHills.fillerBlockMetadata && a12 != BiomeGenBase.taigaHills.fillerBlockMetadata && a11 != BiomeGenBase.taigaHills.fillerBlockMetadata && a10 != BiomeGenBase.taigaHills.fillerBlockMetadata ? a14 : BiomeGenBase.roofedForest.fillerBlockMetadata;
                } else if (a15 != null && a15.getBiomeClass() == BiomeGenJungle.class) {
                    a13 = a7[a9 + 1 + (a5 + 1 - 1) * (a3 + 2)];
                    a12 = a7[a9 + 1 + 1 + (a5 + 1) * (a3 + 2)];
                    a11 = a7[a9 + 1 - 1 + (a5 + 1) * (a3 + 2)];
                    a10 = a7[a9 + 1 + (a5 + 1 + 1) * (a3 + 2)];
                    a8[a9 + a5 * a3] = a6.func_151633_d(a13) && a6.func_151633_d(a12) && a6.func_151633_d(a11) && a6.func_151633_d(a10) ? (!(GenLayerShore.isBiomeOceanic(a13) || GenLayerShore.isBiomeOceanic(a12) || GenLayerShore.isBiomeOceanic(a11) || GenLayerShore.isBiomeOceanic(a10)) ? a14 : BiomeGenBase.taiga.fillerBlockMetadata) : BiomeGenBase.extremeHillsEdge.fillerBlockMetadata;
                } else if (a14 != BiomeGenBase.desertHills.fillerBlockMetadata && a14 != BiomeGenBase.birchForest.fillerBlockMetadata && a14 != BiomeGenBase.icePlains.fillerBlockMetadata) {
                    if (a15 != null && a15.isSnowyBiome()) {
                        a6.func_151632_a(a7, a8, a9, a5, a3, a14, BiomeGenBase.desert.fillerBlockMetadata);
                    } else if (a14 != BiomeGenBase.coldTaiga.fillerBlockMetadata && a14 != BiomeGenBase.coldBeach.fillerBlockMetadata) {
                        if (a14 != BiomeGenBase.taigaHills.fillerBlockMetadata && a14 != BiomeGenBase.coldTaigaHills.fillerBlockMetadata && a14 != BiomeGenBase.mesaPlateau_F.fillerBlockMetadata && a14 != BiomeGenBase.ocean.fillerBlockMetadata) {
                            a13 = a7[a9 + 1 + (a5 + 1 - 1) * (a3 + 2)];
                            a12 = a7[a9 + 1 + 1 + (a5 + 1) * (a3 + 2)];
                            a11 = a7[a9 + 1 - 1 + (a5 + 1) * (a3 + 2)];
                            a10 = a7[a9 + 1 + (a5 + 1 + 1) * (a3 + 2)];
                            a8[a9 + a5 * a3] = !(GenLayerShore.isBiomeOceanic(a13) || GenLayerShore.isBiomeOceanic(a12) || GenLayerShore.isBiomeOceanic(a11) || GenLayerShore.isBiomeOceanic(a10)) ? a14 : BiomeGenBase.taiga.fillerBlockMetadata;
                        } else {
                            a8[a9 + a5 * a3] = a14;
                        }
                    } else {
                        a13 = a7[a9 + 1 + (a5 + 1 - 1) * (a3 + 2)];
                        a12 = a7[a9 + 1 + 1 + (a5 + 1) * (a3 + 2)];
                        a11 = a7[a9 + 1 - 1 + (a5 + 1) * (a3 + 2)];
                        a10 = a7[a9 + 1 + (a5 + 1 + 1) * (a3 + 2)];
                        a8[a9 + a5 * a3] = !(GenLayerShore.isBiomeOceanic(a13) || GenLayerShore.isBiomeOceanic(a12) || GenLayerShore.isBiomeOceanic(a11) || GenLayerShore.isBiomeOceanic(a10)) ? (a6.func_151631_c(a13) && a6.func_151631_c(a12) && a6.func_151631_c(a11) && a6.func_151631_c(a10) ? a14 : BiomeGenBase.deepOcean.fillerBlockMetadata) : a14;
                    }
                } else {
                    a6.func_151632_a(a7, a8, a9, a5, a3, a14, BiomeGenBase.iceMountains.fillerBlockMetadata);
                }
                n2 = ++a9;
            }
            n = ++a5;
        }
        return a8;
    }

    private boolean func_151633_d(int a) {
        if (BiomeGenBase.getBiome(a) != null && BiomeGenBase.getBiome(a).getBiomeClass() == BiomeGenJungle.class) {
            return true;
        }
        if (a == BiomeGenBase.extremeHillsEdge.fillerBlockMetadata || a == BiomeGenBase.mesa.fillerBlockMetadata || a == BiomeGenBase.hell.fillerBlockMetadata || a == BiomeGenBase.frozenOcean.fillerBlockMetadata || a == BiomeGenBase.jungle.fillerBlockMetadata || GenLayerShore.isBiomeOceanic(a)) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public GenLayerShore(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerShore a2;
        a2.parent = genLayer;
    }
}

