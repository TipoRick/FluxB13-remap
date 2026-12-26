/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.ChunkProviderSettings;
import net.minecraft.world.gen.ChunkProviderSettings$Factory;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerBiome
extends GenLayer {
    private BiomeGenBase[] field_151623_c;
    private BiomeGenBase[] field_151621_d;
    private BiomeGenBase[] field_151622_e;
    private BiomeGenBase[] field_151620_f;
    private final ChunkProviderSettings field_175973_g;

    /*
     * WARNING - void declaration
     */
    public GenLayerBiome(long l, GenLayer genLayer, WorldType worldType, String string) {
        super.initWorldGenSeed((long)a3);
        void a;
        void a2;
        void a3;
        GenLayerBiome a4;
        BiomeGenBase[] biomeGenBaseArray = new BiomeGenBase[6];
        biomeGenBaseArray[0] = BiomeGenBase.deepOcean;
        biomeGenBaseArray[1] = BiomeGenBase.deepOcean;
        biomeGenBaseArray[2] = BiomeGenBase.deepOcean;
        biomeGenBaseArray[3] = BiomeGenBase.megaTaigaHills;
        biomeGenBaseArray[4] = BiomeGenBase.megaTaigaHills;
        biomeGenBaseArray[5] = BiomeGenBase.mushroomIsland;
        a4.field_151622_e = biomeGenBaseArray;
        BiomeGenBase[] biomeGenBaseArray2 = new BiomeGenBase[6];
        biomeGenBaseArray2[0] = BiomeGenBase.frozenOcean;
        biomeGenBaseArray2[1] = BiomeGenBase.megaTaiga;
        biomeGenBaseArray2[2] = BiomeGenBase.desertHills;
        biomeGenBaseArray2[3] = BiomeGenBase.mushroomIsland;
        biomeGenBaseArray2[4] = BiomeGenBase.extremeHillsPlus;
        biomeGenBaseArray2[5] = BiomeGenBase.ocean;
        a4.field_151623_c = biomeGenBaseArray2;
        BiomeGenBase[] biomeGenBaseArray3 = new BiomeGenBase[4];
        biomeGenBaseArray3[0] = BiomeGenBase.frozenOcean;
        biomeGenBaseArray3[1] = BiomeGenBase.desertHills;
        biomeGenBaseArray3[2] = BiomeGenBase.jungle;
        biomeGenBaseArray3[3] = BiomeGenBase.mushroomIsland;
        a4.field_151621_d = biomeGenBaseArray3;
        BiomeGenBase[] biomeGenBaseArray4 = new BiomeGenBase[4];
        biomeGenBaseArray4[0] = BiomeGenBase.river;
        biomeGenBaseArray4[1] = BiomeGenBase.river;
        biomeGenBaseArray4[2] = BiomeGenBase.river;
        biomeGenBaseArray4[3] = BiomeGenBase.savannaPlateau;
        a4.field_151620_f = biomeGenBaseArray4;
        a4.field_151621_d = a2;
        if (a == WorldType.FLAT) {
            BiomeGenBase[] biomeGenBaseArray5 = new BiomeGenBase[6];
            biomeGenBaseArray5[0] = BiomeGenBase.deepOcean;
            biomeGenBaseArray5[1] = BiomeGenBase.frozenOcean;
            biomeGenBaseArray5[2] = BiomeGenBase.desertHills;
            biomeGenBaseArray5[3] = BiomeGenBase.ocean;
            biomeGenBaseArray5[4] = BiomeGenBase.mushroomIsland;
            biomeGenBaseArray5[5] = BiomeGenBase.jungle;
            a4.field_151622_e = biomeGenBaseArray5;
            a4.field_175973_g = null;
            return;
        }
        if (a == WorldType.DEFAULT_1_1) {
            void a5;
            a4.field_175973_g = ChunkProviderSettings$Factory.jsonToFactory((String)a5).func_177864_b();
            return;
        }
        a4.field_175973_g = null;
    }

    @Override
    public int[] getInts(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerBiome a6;
        int[] a7 = a6.field_151621_d.getInts(a, a2, a3, a4);
        int[] a8 = IntCache.getIntCache(a3 * a4);
        int n = a5 = 0;
        while (n < a4) {
            int a9;
            int n2 = a9 = 0;
            while (n2 < a3) {
                GenLayerBiome genLayerBiome = a6;
                genLayerBiome.initChunkSeed(a9 + a, a5 + a2);
                int a10 = a7[a9 + a5 * a3];
                int a11 = (a10 & 0xF00) >> 8;
                a10 &= 0xFFFFF0FF;
                if (genLayerBiome.field_175973_g != null && a6.field_175973_g.dirtSize >= 0) {
                    a8[a9 + a5 * a3] = a6.field_175973_g.dirtSize;
                } else if (GenLayerBiome.isBiomeOceanic(a10)) {
                    a8[a9 + a5 * a3] = a10;
                } else if (a10 == BiomeGenBase.mushroomIslandShore.fillerBlockMetadata) {
                    a8[a9 + a5 * a3] = a10;
                } else if (a10 == 1) {
                    if (a11 > 0) {
                        a8[a9 + a5 * a3] = a6.nextInt(3) == 0 ? BiomeGenBase.forest.fillerBlockMetadata : BiomeGenBase.coldBeach.fillerBlockMetadata;
                    } else {
                        GenLayerBiome genLayerBiome2 = a6;
                        a8[a9 + a5 * a3] = a6.field_151622_e[genLayerBiome2.nextInt((int)genLayerBiome2.field_151622_e.length)].fillerBlockMetadata;
                    }
                } else if (a10 == 2) {
                    int[] nArray = a8;
                    if (a11 > 0) {
                        nArray[a9 + a5 * a3] = BiomeGenBase.mesa.fillerBlockMetadata;
                    } else {
                        GenLayerBiome genLayerBiome3 = a6;
                        nArray[a9 + a5 * a3] = a6.field_151623_c[genLayerBiome3.nextInt((int)genLayerBiome3.field_151623_c.length)].fillerBlockMetadata;
                    }
                } else if (a10 == 3) {
                    int[] nArray = a8;
                    if (a11 > 0) {
                        nArray[a9 + a5 * a3] = BiomeGenBase.field_180279_ad.fillerBlockMetadata;
                    } else {
                        GenLayerBiome genLayerBiome4 = a6;
                        nArray[a9 + a5 * a3] = a6.field_151621_d[genLayerBiome4.nextInt((int)genLayerBiome4.field_151621_d.length)].fillerBlockMetadata;
                    }
                } else if (a10 == 4) {
                    GenLayerBiome genLayerBiome5 = a6;
                    a8[a9 + a5 * a3] = a6.field_151620_f[genLayerBiome5.nextInt((int)genLayerBiome5.field_151620_f.length)].fillerBlockMetadata;
                } else {
                    a8[a9 + a5 * a3] = BiomeGenBase.mushroomIslandShore.fillerBlockMetadata;
                }
                n2 = ++a9;
            }
            n = ++a5;
        }
        return a8;
    }
}

