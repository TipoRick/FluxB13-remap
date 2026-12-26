/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerRareBiome
extends GenLayer {
    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerRareBiome a6;
        int[] a7 = a6.parent.getInts(a - 1, a2 - 1, a3 + 2, a4 + 2);
        int[] a8 = IntCache.getIntCache(a3 * a4);
        int n = a5 = 0;
        while (n < a4) {
            int a9;
            int n2 = a9 = 0;
            while (n2 < a3) {
                GenLayerRareBiome genLayerRareBiome = a6;
                genLayerRareBiome.initChunkSeed(a9 + a, a5 + a2);
                int a10 = a7[a9 + 1 + (a5 + 1) * (a3 + 2)];
                a8[a9 + a5 * a3] = genLayerRareBiome.nextInt(57) == 0 ? (a10 == BiomeGenBase.mushroomIsland.fillerBlockMetadata ? BiomeGenBase.mushroomIsland.fillerBlockMetadata + 128 : a10) : a10;
                n2 = ++a9;
            }
            n = ++a5;
        }
        return a8;
    }

    /*
     * WARNING - void declaration
     */
    public GenLayerRareBiome(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerRareBiome a2;
        a2.parent = genLayer;
    }
}

