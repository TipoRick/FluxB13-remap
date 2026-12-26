/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.ChunkProviderEnd;

public class WorldProviderEnd
extends WorldProvider {
    @Override
    public IChunkProvider createChunkGenerator() {
        WorldProviderEnd a;
        WorldProviderEnd worldProviderEnd = a;
        return new ChunkProviderEnd(worldProviderEnd.worldObj, worldProviderEnd.worldObj.getSeed());
    }

    public WorldProviderEnd() {
        WorldProviderEnd a;
        WorldProviderEnd worldProviderEnd = a;
        WorldProviderEnd worldProviderEnd2 = a;
        worldProviderEnd2.worldChunkMgr = new WorldChunkManagerHell(BiomeGenBase.forestHills, 0.0f);
        worldProviderEnd.dimensionId = 1;
        worldProviderEnd.isHellWorld = true;
    }

    @Override
    public BlockPos getSpawnCoordinate() {
        return new BlockPos(100, 50, 0);
    }

    @Override
    public boolean isSkyColored() {
        return false;
    }

    @Override
    public boolean canRespawnHere() {
        return false;
    }

    @Override
    public String getDimensionName() {
        return "The End";
    }

    @Override
    public int getAverageGroundLevel() {
        return 50;
    }

    @Override
    public boolean canCoordinateBeSpawn(int a, int a2) {
        return true;
    }

    @Override
    public String getInternalNameSuffix() {
        return "_end";
    }

    @Override
    public boolean isSurfaceWorld() {
        return false;
    }

    @Override
    public boolean doesXZShowFog(int a, int a2) {
        WorldProviderEnd a3;
        return a3.worldObj.getGroundAboveSeaLevel(new BlockPos(a, 0, a2)).getMaterial().isLiquid();
    }

    @Override
    public void registerWorldChunkManager() {
        WorldProviderEnd a;
        super.generateLightBrightnessTable();
    }

    @Override
    public float getCloudHeight() {
        return 8.0f;
    }

    @Override
    public float[] calcSunriseSunsetColors(float a, float a2) {
        return null;
    }

    @Override
    public float calculateCelestialAngle(long a, float a2) {
        return 0.0f;
    }

    @Override
    public Vec3 getFogColor(float a, float a2) {
        int a3 = 0xA080A0;
        float a4 = MathHelper.sqrt_float(a * (float)Math.PI * 2.0f) * 2.0f + 0.5f;
        a4 = MathHelper.clamp_float(a4, 0.0f, 1.0f);
        float a5 = (float)(a3 >> 16 & 0xFF) / 255.0f;
        float a6 = (float)(a3 >> 8 & 0xFF) / 255.0f;
        float a7 = (float)(a3 & 0xFF) / 255.0f;
        return new Vec3(a5 *= a4 * 0.0f + 0.15f, a6 *= a4 * 0.0f + 0.15f, a7 *= a4 * 0.0f + 0.15f);
    }
}

