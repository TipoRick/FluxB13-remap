/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.feature.WorldGenDesertWells;

public class BiomeGenDesert
extends BiomeGenBase {
    public BiomeGenDesert(int a) {
        BiomeGenDesert a2;
        BiomeGenDesert biomeGenDesert = a2;
        super(a);
        biomeGenDesert.spawnableMonsterList.clear();
        biomeGenDesert.topBlock = Blocks.sand.getDefaultState();
        biomeGenDesert.fillerBlock = Blocks.sand.getDefaultState();
        biomeGenDesert.theBiomeDecorator.bigMushroomsPerChunk = -999;
        biomeGenDesert.theBiomeDecorator.treesPerChunk = 2;
        biomeGenDesert.theBiomeDecorator.flowersPerChunk = 50;
        biomeGenDesert.theBiomeDecorator.cactiPerChunk = 10;
        biomeGenDesert.spawnableMonsterList.clear();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void decorate(World world, Random random, BlockPos blockPos) {
        void a;
        void a2;
        void a3;
        BiomeGenDesert a4;
        super.decorate((World)a3, (Random)a2, (BlockPos)a);
        if (random.nextInt(1000) == 0) {
            void v0 = a2;
            int a5 = v0.nextInt(16) + 8;
            int a6 = v0.nextInt(16) + 8;
            BlockPos a7 = a3.getHeight(a.add(a5, 0, a6)).east();
            new WorldGenDesertWells().generate((World)a3, (Random)a2, a7);
        }
    }
}

