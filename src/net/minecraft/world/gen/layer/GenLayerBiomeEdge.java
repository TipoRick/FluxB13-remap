/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$TempCategory;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerBiomeEdge
extends GenLayer {
    /*
     * WARNING - void declaration
     */
    public GenLayerBiomeEdge(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerBiomeEdge a2;
        a2.parent = genLayer;
    }

    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerBiomeEdge a6;
        int[] a7 = a6.parent.getInts(a - 1, a2 - 1, a3 + 2, a4 + 2);
        int[] a8 = IntCache.getIntCache(a3 * a4);
        int n = a5 = 0;
        while (n < a4) {
            int a9;
            int n2 = a9 = 0;
            while (n2 < a3) {
                GenLayerBiomeEdge genLayerBiomeEdge = a6;
                genLayerBiomeEdge.initChunkSeed(a9 + a, a5 + a2);
                int a10 = a7[a9 + 1 + (a5 + 1) * (a3 + 2)];
                if (!(genLayerBiomeEdge.replaceBiomeEdge(a7, a8, a9, a5, a3, a10, BiomeGenBase.desertHills.fillerBlockMetadata, BiomeGenBase.icePlains.fillerBlockMetadata) || a6.replaceBiomeEdgeIfNecessary(a7, a8, a9, a5, a3, a10, BiomeGenBase.coldBeach.fillerBlockMetadata, BiomeGenBase.coldTaiga.fillerBlockMetadata) || a6.replaceBiomeEdgeIfNecessary(a7, a8, a9, a5, a3, a10, BiomeGenBase.forest.fillerBlockMetadata, BiomeGenBase.coldTaiga.fillerBlockMetadata) || a6.replaceBiomeEdgeIfNecessary(a7, a8, a9, a5, a3, a10, BiomeGenBase.field_180279_ad.fillerBlockMetadata, BiomeGenBase.jungle.fillerBlockMetadata))) {
                    int a11;
                    int a12;
                    int a13;
                    int a14;
                    if (a10 == BiomeGenBase.deepOcean.fillerBlockMetadata) {
                        a14 = a7[a9 + 1 + (a5 + 1 - 1) * (a3 + 2)];
                        a13 = a7[a9 + 1 + 1 + (a5 + 1) * (a3 + 2)];
                        a12 = a7[a9 + 1 - 1 + (a5 + 1) * (a3 + 2)];
                        a11 = a7[a9 + 1 + (a5 + 1 + 1) * (a3 + 2)];
                        a8[a9 + a5 * a3] = a14 != BiomeGenBase.river.fillerBlockMetadata && a13 != BiomeGenBase.river.fillerBlockMetadata && a12 != BiomeGenBase.river.fillerBlockMetadata && a11 != BiomeGenBase.river.fillerBlockMetadata ? a10 : BiomeGenBase.birchForest.fillerBlockMetadata;
                    } else if (a10 == BiomeGenBase.ocean.fillerBlockMetadata) {
                        a14 = a7[a9 + 1 + (a5 + 1 - 1) * (a3 + 2)];
                        a13 = a7[a9 + 1 + 1 + (a5 + 1) * (a3 + 2)];
                        a12 = a7[a9 + 1 - 1 + (a5 + 1) * (a3 + 2)];
                        a11 = a7[a9 + 1 + (a5 + 1 + 1) * (a3 + 2)];
                        a8[a9 + a5 * a3] = a14 != BiomeGenBase.deepOcean.fillerBlockMetadata && a13 != BiomeGenBase.deepOcean.fillerBlockMetadata && a12 != BiomeGenBase.deepOcean.fillerBlockMetadata && a11 != BiomeGenBase.deepOcean.fillerBlockMetadata && a14 != BiomeGenBase.savannaPlateau.fillerBlockMetadata && a13 != BiomeGenBase.savannaPlateau.fillerBlockMetadata && a12 != BiomeGenBase.savannaPlateau.fillerBlockMetadata && a11 != BiomeGenBase.savannaPlateau.fillerBlockMetadata && a14 != BiomeGenBase.river.fillerBlockMetadata && a13 != BiomeGenBase.river.fillerBlockMetadata && a12 != BiomeGenBase.river.fillerBlockMetadata && a11 != BiomeGenBase.river.fillerBlockMetadata ? (a14 != BiomeGenBase.mesa.fillerBlockMetadata && a11 != BiomeGenBase.mesa.fillerBlockMetadata && a13 != BiomeGenBase.mesa.fillerBlockMetadata && a12 != BiomeGenBase.mesa.fillerBlockMetadata ? a10 : BiomeGenBase.extremeHillsEdge.fillerBlockMetadata) : BiomeGenBase.mushroomIsland.fillerBlockMetadata;
                    } else {
                        a8[a9 + a5 * a3] = a10;
                    }
                }
                n2 = ++a9;
            }
            n = ++a5;
        }
        return a8;
    }

    private boolean replaceBiomeEdgeIfNecessary(int[] a, int[] a2, int a3, int a4, int a5, int a6, int a7, int a8) {
        if (a6 != a7) {
            return false;
        }
        int a9 = a[a3 + 1 + (a4 + 1 - 1) * (a5 + 2)];
        int a10 = a[a3 + 1 + 1 + (a4 + 1) * (a5 + 2)];
        int a11 = a[a3 + 1 - 1 + (a4 + 1) * (a5 + 2)];
        int a12 = a[a3 + 1 + (a4 + 1 + 1) * (a5 + 2)];
        a2[a3 + a4 * a5] = GenLayerBiomeEdge.biomesEqualOrMesaPlateau(a9, a7) && GenLayerBiomeEdge.biomesEqualOrMesaPlateau(a10, a7) && GenLayerBiomeEdge.biomesEqualOrMesaPlateau(a11, a7) && GenLayerBiomeEdge.biomesEqualOrMesaPlateau(a12, a7) ? a6 : a8;
        return true;
    }

    private boolean canBiomesBeNeighbors(int a, int a2) {
        if (GenLayerBiomeEdge.biomesEqualOrMesaPlateau(a, a2)) {
            return true;
        }
        BiomeGenBase a3 = BiomeGenBase.getBiome(a);
        BiomeGenBase a4 = BiomeGenBase.getBiome(a2);
        if (a3 != null && a4 != null) {
            BiomeGenBase$TempCategory a5;
            BiomeGenBase$TempCategory a6 = a3.getTempCategory();
            if (a6 == (a5 = a4.getTempCategory()) || a6 == BiomeGenBase$TempCategory.COLD || a5 == BiomeGenBase$TempCategory.COLD) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean replaceBiomeEdge(int[] a, int[] a2, int a3, int a4, int a5, int a6, int a7, int a8) {
        GenLayerBiomeEdge a9;
        if (!GenLayerBiomeEdge.biomesEqualOrMesaPlateau(a6, a7)) {
            return false;
        }
        int a10 = a[a3 + 1 + (a4 + 1 - 1) * (a5 + 2)];
        int a11 = a[a3 + 1 + 1 + (a4 + 1) * (a5 + 2)];
        int a12 = a[a3 + 1 - 1 + (a4 + 1) * (a5 + 2)];
        int a13 = a[a3 + 1 + (a4 + 1 + 1) * (a5 + 2)];
        a2[a3 + a4 * a5] = a9.canBiomesBeNeighbors(a10, a7) && a9.canBiomesBeNeighbors(a11, a7) && a9.canBiomesBeNeighbors(a12, a7) && a9.canBiomesBeNeighbors(a13, a7) ? a6 : a8;
        return true;
    }
}

