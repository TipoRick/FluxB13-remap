/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerRiverMix
extends GenLayer {
    private GenLayer biomePatternGeneratorChain;
    private GenLayer riverPatternGeneratorChain;

    /*
     * WARNING - void declaration
     */
    @Override
    public void initWorldGenSeed(long l) {
        void a;
        GenLayerRiverMix a2;
        GenLayerRiverMix genLayerRiverMix = a2;
        a2.riverPatternGeneratorChain((long)a);
        genLayerRiverMix.biomePatternGeneratorChain((long)a);
        genLayerRiverMix(l);
    }

    /*
     * WARNING - void declaration
     */
    public GenLayerRiverMix(long l, GenLayer genLayer, GenLayer genLayer2) {
        void a;
        void a2;
        GenLayerRiverMix a3;
        GenLayerRiverMix genLayerRiverMix = a3;
        super.initWorldGenSeed((long)a2);
        genLayerRiverMix.riverPatternGeneratorChain = a;
        genLayerRiverMix.biomePatternGeneratorChain = genLayer2;
    }

    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerRiverMix a6;
        GenLayerRiverMix genLayerRiverMix = a6;
        int[] a7 = genLayerRiverMix.riverPatternGeneratorChain.getInts(a, a2, a3, a4);
        int[] a8 = genLayerRiverMix.biomePatternGeneratorChain.getInts(a, a2, a3, a4);
        int[] a9 = IntCache.getIntCache(a3 * a4);
        int n = a5 = 0;
        while (n < a3 * a4) {
            if (a7[a5] != BiomeGenBase.taigaHills.fillerBlockMetadata && a7[a5] != BiomeGenBase.coldTaigaHills.fillerBlockMetadata) {
                if (a8[a5] == BiomeGenBase.mesaPlateau_F.fillerBlockMetadata) {
                    if (a7[a5] == BiomeGenBase.river.fillerBlockMetadata) {
                        a9[a5] = BiomeGenBase.jungleHills.fillerBlockMetadata;
                    } else if (a7[a5] != BiomeGenBase.mushroomIslandShore.fillerBlockMetadata && a7[a5] != BiomeGenBase.roofedForest.fillerBlockMetadata) {
                        int n2 = a5;
                        a9[n2] = a8[n2] & 0xFF;
                    } else {
                        a9[a5] = BiomeGenBase.roofedForest.fillerBlockMetadata;
                    }
                } else {
                    int n3 = a5;
                    a9[n3] = a7[n3];
                }
            } else {
                int n4 = a5;
                a9[n4] = a7[n4];
            }
            n = ++a5;
        }
        return a9;
    }
}

