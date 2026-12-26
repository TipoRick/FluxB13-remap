/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGenStoneBeach
extends BiomeGenBase {
    public BiomeGenStoneBeach(int a) {
        BiomeGenStoneBeach a2;
        BiomeGenStoneBeach biomeGenStoneBeach = a2;
        super(a);
        biomeGenStoneBeach.spawnableMonsterList.clear();
        biomeGenStoneBeach.topBlock = Blocks.sand.getDefaultState();
        biomeGenStoneBeach.fillerBlock = Blocks.sand.getDefaultState();
        biomeGenStoneBeach.theBiomeDecorator.bigMushroomsPerChunk = -999;
        biomeGenStoneBeach.theBiomeDecorator.treesPerChunk = 0;
        biomeGenStoneBeach.theBiomeDecorator.flowersPerChunk = 0;
        biomeGenStoneBeach.theBiomeDecorator.cactiPerChunk = 0;
    }
}

