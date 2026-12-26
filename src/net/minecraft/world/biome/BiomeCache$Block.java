/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.world.biome.BiomeCache;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeCache$Block {
    public int xPosition;
    public int zPosition;
    public final BiomeCache field_76887_g;
    public long lastAccessTime;
    public BiomeGenBase[] biomes;
    public float[] rainfallValues;

    /*
     * WARNING - void declaration
     */
    public BiomeCache$Block(BiomeCache biomeCache, int n, int n2) {
        void a;
        void a2;
        void a3;
        BiomeCache$Block a4;
        BiomeCache$Block biomeCache$Block = a4;
        a4.field_76887_g = a3;
        biomeCache$Block.rainfallValues = new float[256];
        biomeCache$Block.biomes = new BiomeGenBase[256];
        BiomeCache$Block biomeCache$Block2 = a4;
        biomeCache$Block2.xPosition = a2;
        biomeCache$Block2.zPosition = a;
        BiomeCache.access$000((BiomeCache)a3).getRainfall(a4.rainfallValues, (int)(a2 << 4), (int)(a << 4), 16, 16);
        BiomeCache.access$000((BiomeCache)a3).getBiomeGenAt(a4.biomes, (int)(a2 << 4), (int)(a << 4), 16, 16, false);
    }

    public BiomeGenBase getBiomeGenAt(int a, int a2) {
        BiomeCache$Block a3;
        return a3.biomes[a & 0xF | (a2 & 0xF) << 4];
    }
}

