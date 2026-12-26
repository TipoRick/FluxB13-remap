/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.util.BlockPos;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;

public class WorldChunkManagerHell
extends WorldChunkManager {
    private float rainfall;
    private BiomeGenBase biomeGenerator;

    @Override
    public BiomeGenBase getBiomeGenerator(BlockPos a) {
        WorldChunkManagerHell a2;
        return a2.biomeGenerator;
    }

    @Override
    public boolean areBiomesViable(int a, int a2, int a3, List a4) {
        WorldChunkManagerHell a5;
        return a4.contains(a5.biomeGenerator);
    }

    @Override
    public BiomeGenBase[] getBiomesForGeneration(BiomeGenBase[] a, int a2, int a3, int a4, int a5) {
        WorldChunkManagerHell a6;
        if (a == null || a.length < a4 * a5) {
            a = new BiomeGenBase[a4 * a5];
        }
        Arrays.fill(a, 0, a4 * a5, a6.biomeGenerator);
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public WorldChunkManagerHell(BiomeGenBase biomeGenBase, float f) {
        void a;
        WorldChunkManagerHell a2;
        WorldChunkManagerHell worldChunkManagerHell = a2;
        worldChunkManagerHell.biomeGenerator = a;
        worldChunkManagerHell.rainfall = f;
    }

    @Override
    public BiomeGenBase[] getBiomeGenAt(BiomeGenBase[] a, int a2, int a3, int a4, int a5, boolean a6) {
        WorldChunkManagerHell a7;
        return a7.loadBlockGeneratorData(a, a2, a3, a4, a5);
    }

    @Override
    public BiomeGenBase[] loadBlockGeneratorData(BiomeGenBase[] a, int a2, int a3, int a4, int a5) {
        WorldChunkManagerHell a6;
        if (a == null || a.length < a4 * a5) {
            a = new BiomeGenBase[a4 * a5];
        }
        Arrays.fill(a, 0, a4 * a5, a6.biomeGenerator);
        return a;
    }

    @Override
    public float[] getRainfall(float[] a, int a2, int a3, int a4, int a5) {
        WorldChunkManagerHell a6;
        if (a == null || a.length < a4 * a5) {
            a = new float[a4 * a5];
        }
        Arrays.fill(a, 0, a4 * a5, a6.rainfall);
        return a;
    }

    @Override
    public BlockPos findBiomePosition(int a, int a2, int a3, List a4, Random a5) {
        WorldChunkManagerHell a6;
        if (a4.contains(a6.biomeGenerator)) {
            return new BlockPos(a - a3 + a5.nextInt(a3 * 2 + 1), 0, a2 - a3 + a5.nextInt(a3 * 2 + 1));
        }
        return null;
    }
}

