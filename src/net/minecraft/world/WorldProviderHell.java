/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.util.Vec3;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldProviderHell$1;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.ChunkProviderHell;

public class WorldProviderHell
extends WorldProvider {
    public WorldProviderHell() {
        int a;
        float a2 = 0.1f;
        int n = a = 0;
        while (true) {
            if (n > 15) break;
            float a3 = 1.0f - (float)a / 15.0f;
            a.moonPhaseFactors[a++] = (1.0f - a3) / (a3 * 3.0f + 1.0f) * (1.0f - a2) + a2;
            n = a;
        }
    }

    @Override
    public String getDimensionName() {
        return "_nether";
    }

    @Override
    public WorldBorder getWorldBorder() {
        WorldProviderHell a;
        return new WorldProviderHell$1(a);
    }

    @Override
    public float calculateCelestialAngle(long a, float a2) {
        return 0.5f;
    }

    @Override
    public void registerWorldChunkManager() {
        WorldProviderHell a;
        WorldProviderHell worldProviderHell = a;
        WorldProviderHell worldProviderHell2 = a;
        WorldProviderHell worldProviderHell3 = a;
        worldProviderHell2.worldChunkMgr = new WorldChunkManagerHell(BiomeGenBase.mesaPlateau, 0.0f);
        worldProviderHell2.hasNoSky = true;
        worldProviderHell.isHellWorld = true;
        worldProviderHell.dimensionId = -1;
    }

    @Override
    public boolean canCoordinateBeSpawn(int a, int a2) {
        return false;
    }

    @Override
    public String getInternalNameSuffix() {
        return "Nether";
    }

    @Override
    public boolean doesXZShowFog(int a, int a2) {
        return true;
    }

    @Override
    public Vec3 getFogColor(float a, float a2) {
        return new Vec3(0.2f, 0.03f, 0.03f);
    }

    @Override
    public IChunkProvider createChunkGenerator() {
        WorldProviderHell a;
        WorldProviderHell worldProviderHell = a;
        return new ChunkProviderHell(worldProviderHell.worldObj, worldProviderHell.worldObj.getWorldInfo().isHardcoreModeEnabled(), a.worldObj.getSeed());
    }

    @Override
    public void generateLightBrightnessTable() {
        WorldProviderHell a;
        super.generateLightBrightnessTable();
    }

    @Override
    public boolean isSurfaceWorld() {
        return false;
    }

    @Override
    public boolean canRespawnHere() {
        return false;
    }
}

