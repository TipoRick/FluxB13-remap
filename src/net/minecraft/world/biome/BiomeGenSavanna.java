/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$SpawnListEntry;
import net.minecraft.world.biome.BiomeGenSavanna$Mutated;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.gen.feature.WorldGenSavannaTree;

public class BiomeGenSavanna
extends BiomeGenBase {
    private static final WorldGenSavannaTree field_150627_aC = new WorldGenSavannaTree(false);

    public BiomeGenSavanna(int a) {
        BiomeGenSavanna a2;
        BiomeGenSavanna biomeGenSavanna = a2;
        super(a);
        biomeGenSavanna.spawnableMonsterList.add(new BiomeGenBase$SpawnListEntry(EntityHorse.class, 1, 2, 6));
        BiomeGenSavanna biomeGenSavanna2 = a2;
        biomeGenSavanna2.theBiomeDecorator.bigMushroomsPerChunk = 1;
        biomeGenSavanna2.theBiomeDecorator.reedsPerChunk = 4;
        biomeGenSavanna2.theBiomeDecorator.waterlilyPerChunk = 20;
    }

    @Override
    public BiomeGenBase createMutatedBiome(int a) {
        BiomeGenSavanna a2;
        BiomeGenSavanna$Mutated a3 = new BiomeGenSavanna$Mutated(a, a2);
        BiomeGenSavanna biomeGenSavanna = a2;
        a3.rainfall = (biomeGenSavanna.rainfall + 1.0f) * 0.5f;
        a3.minHeight = biomeGenSavanna.minHeight * 0.5f + 0.3f;
        a3.temperature = a2.temperature * 0.5f + 1.2f;
        return a3;
    }

    @Override
    public void decorate(World a, Random a2, BlockPos a3) {
        BiomeGenSavanna a4;
        int a5;
        DOUBLE_PLANT_GENERATOR.setPlantType(BlockDoublePlant$EnumPlantType.PAEONIA);
        int n = a5 = 0;
        while (true) {
            if (n >= 7) break;
            Random random = a2;
            int a6 = random.nextInt(16) + 8;
            int a7 = random.nextInt(16) + 8;
            int a8 = random.nextInt(a.getHeight(a3.add(a6, 0, a7)).getX() + 32);
            DOUBLE_PLANT_GENERATOR.generate(a, a2, a3.add(a6, a8, a7));
            n = ++a5;
        }
        super.decorate(a, a2, a3);
    }

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random a) {
        BiomeGenSavanna a2;
        if (a.nextInt(5) > 0) {
            return field_150627_aC;
        }
        return a2.worldGeneratorTrees;
    }
}

