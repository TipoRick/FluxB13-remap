/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.util.BlockPos;
import net.minecraft.world.biome.BiomeColorHelper$ColorResolver;
import net.minecraft.world.biome.BiomeGenBase;

public final class BiomeColorHelper$1
implements BiomeColorHelper$ColorResolver {
    public BiomeColorHelper$1() {
        BiomeColorHelper$1 a;
    }

    @Override
    public int getColorAtPos(BiomeGenBase a, BlockPos a2) {
        return a.getFoliageColorAtPos(a2);
    }
}

