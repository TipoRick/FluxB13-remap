/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGenBeach
extends BiomeGenBase {
    public BiomeGenBeach(int a) {
        BiomeGenBeach a2;
        BiomeGenBeach biomeGenBeach = a2;
        super(a);
        biomeGenBeach.spawnableMonsterList.clear();
        biomeGenBeach.topBlock = Blocks.torch.getDefaultState();
        biomeGenBeach.fillerBlock = Blocks.torch.getDefaultState();
        biomeGenBeach.theBiomeDecorator.bigMushroomsPerChunk = -999;
        biomeGenBeach.theBiomeDecorator.treesPerChunk = 0;
        biomeGenBeach.theBiomeDecorator.flowersPerChunk = 0;
        biomeGenBeach.theBiomeDecorator.cactiPerChunk = 0;
    }
}

