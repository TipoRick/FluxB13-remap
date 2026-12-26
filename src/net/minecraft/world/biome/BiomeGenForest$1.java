/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenForest;
import net.minecraft.world.biome.BiomeGenMutated;

public class BiomeGenForest$1
extends BiomeGenMutated {
    public final BiomeGenForest field_150613_aC;

    /*
     * WARNING - void declaration
     */
    public BiomeGenForest$1(BiomeGenForest biomeGenForest, int n, BiomeGenBase biomeGenBase) {
        void a;
        BiomeGenForest$1 a2;
        void a3;
        a2.field_150613_aC = a3;
        super(n, (BiomeGenBase)a);
    }

    @Override
    public void decorate(World a, Random a2, BlockPos a3) {
        BiomeGenForest$1 a4;
        ((BiomeGenBase)a4.field_150613_aC).decorate(a, a2, a3);
    }
}

