/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenForest;
import net.minecraft.world.biome.BiomeGenMutated;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;

public class BiomeGenForest$2
extends BiomeGenMutated {
    public final BiomeGenForest field_150612_aC;

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random a) {
        if (a.nextBoolean()) {
            return BiomeGenForest.field_150630_aD;
        }
        return BiomeGenForest.field_150629_aC;
    }

    /*
     * WARNING - void declaration
     */
    public BiomeGenForest$2(BiomeGenForest biomeGenForest, int n, BiomeGenBase biomeGenBase) {
        void a;
        BiomeGenForest$2 a2;
        void a3;
        a2.field_150612_aC = a3;
        super(n, (BiomeGenBase)a);
    }
}

