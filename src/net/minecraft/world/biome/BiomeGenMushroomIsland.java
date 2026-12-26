/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$SpawnListEntry;

public class BiomeGenMushroomIsland
extends BiomeGenBase {
    public BiomeGenMushroomIsland(int a) {
        BiomeGenMushroomIsland a2;
        BiomeGenMushroomIsland biomeGenMushroomIsland = a2;
        super(a);
        biomeGenMushroomIsland.theBiomeDecorator.bigMushroomsPerChunk = -100;
        biomeGenMushroomIsland.theBiomeDecorator.reedsPerChunk = -100;
        biomeGenMushroomIsland.theBiomeDecorator.waterlilyPerChunk = -100;
        biomeGenMushroomIsland.theBiomeDecorator.clayPerChunk = 1;
        biomeGenMushroomIsland.theBiomeDecorator.grassPerChunk = 1;
        biomeGenMushroomIsland.topBlock = Blocks.mycelium.getDefaultState();
        biomeGenMushroomIsland.spawnableWaterCreatureList.clear();
        biomeGenMushroomIsland.spawnableMonsterList.clear();
        biomeGenMushroomIsland.spawnableCaveCreatureList.clear();
        biomeGenMushroomIsland.spawnableMonsterList.add(new BiomeGenBase$SpawnListEntry(EntityMooshroom.class, 8, 4, 8));
    }
}

