/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import java.util.Random;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$TempCategory;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;

public class BiomeGenMutated
extends BiomeGenBase {
    public BiomeGenBase baseBiome;

    @Override
    public int getFoliageColorAtPos(BlockPos a) {
        BiomeGenMutated a2;
        return a2.baseBiome.getFoliageColorAtPos(a);
    }

    @Override
    public BiomeGenBase.TempCategory getTempCategory() {
        BiomeGenMutated a;
        return a.baseBiome.getTempCategory();
    }

    @Override
    public float getSpawningChance() {
        BiomeGenMutated a;
        return a.baseBiome.getFloatRainfall();
    }

    @Override
    public Class getBiomeClass() {
        BiomeGenMutated a;
        return a.baseBiome.getBiomeClass();
    }

    @Override
    public void genTerrainBlocks(World a, Random a2, ChunkPrimer a3, int a4, int a5, double a6) {
        BiomeGenMutated a7;
        a7.baseBiome.generateBiomeTerrain(a, a2, a3, a4, a5, a6);
    }

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random a) {
        BiomeGenMutated a2;
        return a2.baseBiome.genBigTreeChance(a);
    }

    /*
     * WARNING - void declaration
     */
    public BiomeGenMutated(int n, BiomeGenBase biomeGenBase) {
        super((int)a2);
        void a;
        void a2;
        BiomeGenMutated a3;
        a3.baseBiome = a;
        a3.func_150557_a(biomeGenBase.biomeID, true);
        BiomeGenMutated biomeGenMutated = a3;
        void v1 = a;
        BiomeGenMutated biomeGenMutated2 = a3;
        void v3 = a;
        BiomeGenMutated biomeGenMutated3 = a3;
        void v5 = a;
        BiomeGenMutated biomeGenMutated4 = a3;
        void v7 = a;
        BiomeGenMutated biomeGenMutated5 = a3;
        void v9 = a;
        BiomeGenMutated biomeGenMutated6 = a3;
        void v11 = a;
        BiomeGenMutated biomeGenMutated7 = a3;
        biomeGenMutated7.biomeName = a.biomeName + " M";
        a3.topBlock = v11.topBlock;
        biomeGenMutated6.fillerBlock = v11.fillerBlock;
        biomeGenMutated6.waterColorMultiplier = a.waterColorMultiplier;
        a3.minHeight = v9.minHeight;
        biomeGenMutated5.temperature = v9.temperature;
        biomeGenMutated5.rainfall = a.rainfall;
        a3.maxHeight = v7.maxHeight;
        biomeGenMutated4.field_150609_ah = v7.field_150609_ah;
        biomeGenMutated4.enableSnow = a.enableSnow;
        a3.enableRain = v5.enableRain;
        biomeGenMutated3.spawnableMonsterList = Lists.newArrayList((Iterable)v5.spawnableMonsterList);
        biomeGenMutated3.spawnableWaterCreatureList = Lists.newArrayList((Iterable)a.spawnableWaterCreatureList);
        a3.spawnableCreatureList = Lists.newArrayList((Iterable)v3.spawnableCreatureList);
        biomeGenMutated2.spawnableCaveCreatureList = Lists.newArrayList((Iterable)v3.spawnableCaveCreatureList);
        biomeGenMutated2.rainfall = a.rainfall;
        a3.maxHeight = v1.maxHeight;
        biomeGenMutated.minHeight = v1.minHeight + 0.1f;
        biomeGenMutated.temperature = a.temperature + 0.2f;
    }

    @Override
    public boolean isEqualTo(BiomeGenBase a) {
        BiomeGenMutated a2;
        return a2.baseBiome.isEqualTo(a);
    }

    @Override
    public void decorate(World a, Random a2, BlockPos a3) {
        BiomeGenMutated a4;
        a4.baseBiome.theBiomeDecorator.decorate(a, a2, a4, a3);
    }

    @Override
    public int getGrassColorAtPos(BlockPos a) {
        BiomeGenMutated a2;
        return a2.baseBiome.getGrassColorAtPos(a);
    }
}

