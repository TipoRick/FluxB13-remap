/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$TempCategory;
import net.minecraft.world.chunk.ChunkPrimer;

public class BiomeGenOcean
extends BiomeGenBase {
    @Override
    public void genTerrainBlocks(World a, Random a2, ChunkPrimer a3, int a4, int a5, double a6) {
        BiomeGenOcean a7;
        super.generateBiomeTerrain(a, a2, a3, a4, a5, a6);
    }

    public BiomeGenOcean(int a) {
        BiomeGenOcean a2;
        BiomeGenOcean biomeGenOcean = a2;
        super(a);
        biomeGenOcean.spawnableMonsterList.clear();
    }

    @Override
    public BiomeGenBase$TempCategory getTempCategory() {
        return BiomeGenBase$TempCategory.WARM;
    }
}

