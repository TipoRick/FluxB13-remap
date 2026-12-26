/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.WorldProviderSurface;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.ChunkProviderDebug;
import net.minecraft.world.gen.ChunkProviderFlat;
import net.minecraft.world.gen.ChunkProviderGenerate;

public abstract class WorldProvider {
    private WorldType terrainType;
    public boolean isHellWorld;
    public int dimensionId;
    public final float[] moonPhaseFactors;
    private final float[] lightBrightnessTable;
    public World worldObj;
    public boolean hasNoSky;
    public static final float[] colorsSunriseSunset;
    public WorldChunkManager worldChunkMgr;
    private String generatorSettings;

    public BlockPos getSpawnCoordinate() {
        return null;
    }

    public float[] calcSunriseSunsetColors(float a, float a2) {
        float a3;
        float a4 = 0.4f;
        float a5 = MathHelper.sqrt_float(a * (float)Math.PI * 2.0f) - 0.0f;
        if (a5 >= (a3 = -0.0f) - a4 && a5 <= a3 + a4) {
            WorldProvider a6;
            float a7 = (a5 - a3) / a4 * 0.5f + 0.5f;
            float a8 = 1.0f - (1.0f - MathHelper.cos(a7 * (float)Math.PI)) * 0.99f;
            a8 *= a8;
            WorldProvider worldProvider = a6;
            worldProvider.lightBrightnessTable[0] = a7 * 0.3f + 0.7f;
            float f = a7;
            worldProvider.lightBrightnessTable[1] = f * f * 0.7f + 0.2f;
            float f2 = a7;
            worldProvider.lightBrightnessTable[2] = f2 * f2 * 0.0f + 0.2f;
            worldProvider.lightBrightnessTable[3] = a8;
            return worldProvider.lightBrightnessTable;
        }
        return null;
    }

    public float getCloudHeight() {
        return 128.0f;
    }

    public boolean canCoordinateBeSpawn(int a, int a2) {
        WorldProvider a3;
        if (a3.worldObj.getGroundAboveSeaLevel(new BlockPos(a, 0, a2)) == Blocks.grass) {
            return true;
        }
        return false;
    }

    public boolean isSurfaceWorld() {
        WorldProvider a;
        return a.hasNoSky;
    }

    public Vec3 getFogColor(float a, float a2) {
        float a3 = MathHelper.sqrt_float(a * (float)Math.PI * 2.0f) * 2.0f + 0.5f;
        a3 = MathHelper.clamp_float(a3, 0.0f, 1.0f);
        float a4 = 0.7529412f;
        float a5 = 0.84705883f;
        float a6 = 1.0f;
        return new Vec3(a4 *= a3 * 0.94f + 0.06f, a5 *= a3 * 0.94f + 0.06f, a6 *= a3 * 0.91f + 0.09f);
    }

    public boolean canRespawnHere() {
        return true;
    }

    public double getVoidFogYFactor() {
        WorldProvider a;
        if (a.terrainType == WorldType.CUSTOMIZED) {
            return 1.0;
        }
        return 0.03125;
    }

    public boolean isSkyColored() {
        return true;
    }

    public abstract String getDimensionName();

    public int getMoonPhase(long a) {
        return (int)(a / 24000L % 8L + 8L) % 8;
    }

    public static WorldProvider() {
        float[] fArray = new float[8];
        fArray[0] = 1.0f;
        fArray[1] = 0.75f;
        fArray[2] = 0.5f;
        fArray[3] = 0.25f;
        fArray[4] = 0.0f;
        fArray[5] = 0.25f;
        fArray[6] = 0.5f;
        fArray[7] = 0.75f;
        colorsSunriseSunset = fArray;
    }

    public final void registerWorld(World a) {
        WorldProvider a2;
        a2.worldObj = a;
        a2.terrainType = a2.worldObj.getWorldInfo().getTerrainType();
        a2.generatorSettings = a.getWorldInfo().getWorldName();
        a2.<clinit>();
        a2.registerWorldChunkManager();
    }

    public void generateLightBrightnessTable() {
        WorldProvider a;
        WorldProvider worldProvider = a;
        ((Object)a)();
        worldProvider.moonPhaseFactors = new float[16];
        worldProvider.lightBrightnessTable = new float[4];
    }

    public boolean doesWaterVaporize() {
        WorldProvider a;
        return a.isHellWorld;
    }

    public float calculateCelestialAngle(long a, float a2) {
        float f;
        float a3 = ((float)((int)(a % 24000L)) + a2) / 24000.0f - 0.25f;
        if (f < 0.0f) {
            a3 += 1.0f;
        }
        if (a3 > 1.0f) {
            a3 -= 1.0f;
        }
        a3 = 1.0f - (float)((Math.cos((double)a3 * Math.PI) + 1.0) / 2.0);
        a3 += (a3 - a3) / 3.0f;
        return a3;
    }

    public IChunkProvider createChunkGenerator() {
        WorldProvider a;
        if (a.terrainType == WorldType.CUSTOMIZED) {
            WorldProvider worldProvider = a;
            return new ChunkProviderFlat(worldProvider.worldObj, worldProvider.worldObj.getSeed(), a.worldObj.getWorldInfo().isHardcoreModeEnabled(), a.generatorSettings);
        }
        if (a.terrainType == WorldType.LARGE_BIOMES) {
            return new ChunkProviderDebug(a.worldObj);
        }
        if (a.terrainType == WorldType.DEFAULT_1_1) {
            WorldProvider worldProvider = a;
            return new ChunkProviderGenerate(worldProvider.worldObj, worldProvider.worldObj.getSeed(), a.worldObj.getWorldInfo().isHardcoreModeEnabled(), a.generatorSettings);
        }
        WorldProvider worldProvider = a;
        return new ChunkProviderGenerate(worldProvider.worldObj, worldProvider.worldObj.getSeed(), a.worldObj.getWorldInfo().isHardcoreModeEnabled(), a.generatorSettings);
    }

    public int getAverageGroundLevel() {
        WorldProvider a;
        return a.dimensionId;
    }

    public boolean doesXZShowFog(int a, int a2) {
        return false;
    }

    public void registerWorldChunkManager() {
        int a;
        float a2 = 0.0f;
        int n = a = 0;
        while (true) {
            if (n > 15) break;
            float a3 = 1.0f - (float)a / 15.0f;
            a.moonPhaseFactors[a++] = (1.0f - a3) / (a3 * 3.0f + 1.0f) * (1.0f - a2) + a2;
            n = a;
        }
    }

    public static WorldProvider getProviderForDimension(int a) {
        if (a == -1) {
            WorldProviderHell worldProviderHell;
            worldProviderHell.generateLightBrightnessTable();
            return worldProviderHell;
        }
        if (a == 0) {
            return new WorldProviderSurface();
        }
        if (a == 1) {
            WorldProviderEnd worldProviderEnd;
            worldProviderEnd.registerWorldChunkManager();
            return worldProviderEnd;
        }
        return null;
    }

    public WorldBorder getWorldBorder() {
        return new WorldBorder();
    }

    public int getDimensionId() {
        WorldProvider a;
        if (a.terrainType == WorldType.CUSTOMIZED) {
            return 4;
        }
        return a.worldObj.getSkylightSubtracted() + 1;
    }

    public float[] getLightBrightnessTable() {
        WorldProvider a;
        return a.moonPhaseFactors;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public boolean getHasNoSky() {
        return true;
    }

    public abstract String getInternalNameSuffix();

    public WorldChunkManager getWorldChunkManager() {
        WorldProvider a;
        return a.worldChunkMgr;
    }
}

