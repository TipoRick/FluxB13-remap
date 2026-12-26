/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.util.BlockPos;
import net.minecraft.world.biome.BiomeColorHelper$ColorResolver;
import net.minecraft.world.biome.BiomeGenBase;

public final class BiomeColorHelper$3
implements BiomeColorHelper$ColorResolver {
    @Override
    public int getColorAtPos(BiomeGenBase a, BlockPos a2) {
        return a.field_150609_ah;
    }

    public BiomeColorHelper$3() {
        BiomeColorHelper$3 a;
    }
}

