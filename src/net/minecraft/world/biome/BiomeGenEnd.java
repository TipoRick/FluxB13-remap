/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeEndDecorator;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$SpawnListEntry;

public class BiomeGenEnd
extends BiomeGenBase {
    public BiomeGenEnd(int a) {
        BiomeGenEnd a2;
        BiomeGenEnd biomeGenEnd = a2;
        super(a);
        biomeGenEnd.spawnableWaterCreatureList.clear();
        biomeGenEnd.spawnableMonsterList.clear();
        biomeGenEnd.spawnableCaveCreatureList.clear();
        biomeGenEnd.spawnableCreatureList.clear();
        biomeGenEnd.spawnableWaterCreatureList.add(new BiomeGenBase$SpawnListEntry(EntityEnderman.class, 10, 4, 4));
        BiomeGenEnd biomeGenEnd2 = a2;
        biomeGenEnd2.topBlock = Blocks.hardened_clay.getDefaultState();
        biomeGenEnd2.fillerBlock = Blocks.hardened_clay.getDefaultState();
        BiomeGenEnd biomeGenEnd3 = a2;
        biomeGenEnd3.theBiomeDecorator = new BiomeEndDecorator();
    }

    @Override
    public int getSkyColorByTemp(float a) {
        return 0;
    }
}

