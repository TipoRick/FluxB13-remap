/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 */
package net.minecraft.world.gen;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.world.gen.ChunkProviderSettings;
import net.minecraft.world.gen.ChunkProviderSettings$Serializer;

public class ChunkProviderSettings$Factory {
    public int seaLevel;
    public int dungeonChance;
    public int waterLakeChance;
    public int lavaLakeChance;
    public int fixedBiome;
    public int biomeSize;
    public boolean useCaves;
    public static final Gson JSON_ADAPTER = new GsonBuilder().registerTypeAdapter(ChunkProviderSettings$Factory.class, (Object)new ChunkProviderSettings$Serializer()).create();
    public boolean useDungeons;
    public float coordinateScale;
    public boolean useStrongholds;
    public int riverSize;
    public int dirtSize;
    public int dirtCount;
    public boolean useVillages;
    public int dirtMinHeight;
    public float heightScale;
    public float upperLimitScale;
    public int dirtMaxHeight;
    public boolean useMineShafts;
    public int gravelSize;
    public float lowerLimitScale;
    public int gravelCount;
    public float depthNoiseScaleX;
    public int gravelMinHeight;
    public float depthNoiseScaleZ;
    public float depthNoiseScaleExponent;
    public float mainNoiseScaleX;
    public int gravelMaxHeight;
    public float mainNoiseScaleY;
    public int graniteSize;
    public float mainNoiseScaleZ;
    public float baseSize;
    public int graniteCount;
    public boolean useTemples;
    public boolean useMonuments;
    public int graniteMinHeight;
    public int graniteMaxHeight;
    public int dioriteSize;
    public int dioriteCount;
    public int dioriteMinHeight;
    public boolean useRavines;
    public int dioriteMaxHeight;
    public int andesiteSize;
    public int andesiteCount;
    public boolean useWaterLakes;
    public int andesiteMinHeight;
    public int andesiteMaxHeight;
    public int coalSize;
    public int coalCount;
    public int coalMinHeight;
    public int coalMaxHeight;
    public int ironSize;
    public int ironCount;
    public int ironMinHeight;
    public int ironMaxHeight;
    public boolean useLavaLakes;
    public float stretchY;
    public int goldSize;
    public int goldCount;
    public int goldMinHeight;
    public float biomeDepthWeight;
    public int goldMaxHeight;
    public int redstoneSize;
    public boolean useLavaOceans;
    public int redstoneCount;
    public int redstoneMinHeight;
    public int redstoneMaxHeight;
    public float biomeDepthOffset;
    public int diamondSize;
    public int diamondCount;
    public int diamondMinHeight;
    public int diamondMaxHeight;
    public float biomeScaleWeight;
    public int lapisSize;
    public float biomeScaleOffset;
    public int lapisCount;
    public int lapisCenterHeight;
    public int lapisSpread;

    public boolean equals(Object a) {
        ChunkProviderSettings$Factory a2;
        if (a2 == a) {
            return true;
        }
        if (a != null && a2.getClass() == a.getClass()) {
            ChunkProviderSettings$Factory a3 = (ChunkProviderSettings$Factory)a;
            if (a2.goldMinHeight != a3.goldMinHeight) {
                return false;
            }
            if (a2.coalSize != a3.coalSize) {
                return false;
            }
            if (a2.redstoneMinHeight != a3.redstoneMinHeight) {
                return false;
            }
            if (a2.lapisSize != a3.lapisSize) {
                return false;
            }
            if (Float.compare(a3.mainNoiseScaleX, a2.mainNoiseScaleX) != 0) {
                return false;
            }
            if (Float.compare(a3.depthNoiseScaleExponent, a2.depthNoiseScaleExponent) != 0) {
                return false;
            }
            if (Float.compare(a3.biomeScaleOffset, a2.biomeScaleOffset) != 0) {
                return false;
            }
            if (Float.compare(a3.mainNoiseScaleY, a2.mainNoiseScaleY) != 0) {
                return false;
            }
            if (Float.compare(a3.depthNoiseScaleZ, a2.depthNoiseScaleZ) != 0) {
                return false;
            }
            if (a2.dirtSize != a3.dirtSize) {
                return false;
            }
            if (a2.goldSize != a3.goldSize) {
                return false;
            }
            if (a2.diamondCount != a3.diamondCount) {
                return false;
            }
            if (a2.andesiteCount != a3.andesiteCount) {
                return false;
            }
            if (a2.diamondMinHeight != a3.diamondMinHeight) {
                return false;
            }
            if (Float.compare(a3.biomeDepthOffset, a2.biomeDepthOffset) != 0) {
                return false;
            }
            if (Float.compare(a3.depthNoiseScaleX, a2.depthNoiseScaleX) != 0) {
                return false;
            }
            if (Float.compare(a3.coordinateScale, a2.coordinateScale) != 0) {
                return false;
            }
            if (Float.compare(a3.baseSize, a2.baseSize) != 0) {
                return false;
            }
            if (a2.coalMinHeight != a3.coalMinHeight) {
                return false;
            }
            if (a2.dioriteMinHeight != a3.dioriteMinHeight) {
                return false;
            }
            if (a2.dirtMinHeight != a3.dirtMinHeight) {
                return false;
            }
            if (a2.coalMaxHeight != a3.coalMaxHeight) {
                return false;
            }
            if (a2.biomeSize != a3.biomeSize) {
                return false;
            }
            if (a2.gravelMinHeight != a3.gravelMinHeight) {
                return false;
            }
            if (a2.goldMaxHeight != a3.goldMaxHeight) {
                return false;
            }
            if (a2.ironMinHeight != a3.ironMinHeight) {
                return false;
            }
            if (a2.goldCount != a3.goldCount) {
                return false;
            }
            if (a2.fixedBiome != a3.fixedBiome) {
                return false;
            }
            if (a2.dioriteMaxHeight != a3.dioriteMaxHeight) {
                return false;
            }
            if (a2.ironCount != a3.ironCount) {
                return false;
            }
            if (a2.graniteCount != a3.graniteCount) {
                return false;
            }
            if (a2.andesiteSize != a3.andesiteSize) {
                return false;
            }
            if (a2.graniteMaxHeight != a3.graniteMaxHeight) {
                return false;
            }
            if (a2.seaLevel != a3.seaLevel) {
                return false;
            }
            if (a2.andesiteMinHeight != a3.andesiteMinHeight) {
                return false;
            }
            if (a2.lapisCount != a3.lapisCount) {
                return false;
            }
            if (a2.lapisSpread != a3.lapisSpread) {
                return false;
            }
            if (a2.redstoneCount != a3.redstoneCount) {
                return false;
            }
            if (a2.andesiteMaxHeight != a3.andesiteMaxHeight) {
                return false;
            }
            if (a2.lavaLakeChance != a3.lavaLakeChance) {
                return false;
            }
            if (a2.dioriteCount != a3.dioriteCount) {
                return false;
            }
            if (a2.gravelSize != a3.gravelSize) {
                return false;
            }
            if (a2.lapisCenterHeight != a3.lapisCenterHeight) {
                return false;
            }
            if (a2.gravelCount != a3.gravelCount) {
                return false;
            }
            if (Float.compare(a3.mainNoiseScaleZ, a2.mainNoiseScaleZ) != 0) {
                return false;
            }
            if (a2.gravelMaxHeight != a3.gravelMaxHeight) {
                return false;
            }
            if (a2.dirtCount != a3.dirtCount) {
                return false;
            }
            if (a2.graniteSize != a3.graniteSize) {
                return false;
            }
            if (a2.riverSize != a3.riverSize) {
                return false;
            }
            if (a2.graniteMinHeight != a3.graniteMinHeight) {
                return false;
            }
            if (a2.ironSize != a3.ironSize) {
                return false;
            }
            if (a2.diamondSize != a3.diamondSize) {
                return false;
            }
            if (a2.dioriteSize != a3.dioriteSize) {
                return false;
            }
            if (a2.waterLakeChance != a3.waterLakeChance) {
                return false;
            }
            if (Float.compare(a3.lowerLimitScale, a2.lowerLimitScale) != 0) {
                return false;
            }
            if (Float.compare(a3.biomeDepthWeight, a2.biomeDepthWeight) != 0) {
                return false;
            }
            if (Float.compare(a3.stretchY, a2.stretchY) != 0) {
                return false;
            }
            if (Float.compare(a3.heightScale, a2.heightScale) != 0) {
                return false;
            }
            if (a2.dungeonChance != a3.dungeonChance) {
                return false;
            }
            if (a2.ironMaxHeight != a3.ironMaxHeight) {
                return false;
            }
            if (a2.redstoneSize != a3.redstoneSize) {
                return false;
            }
            if (a2.dirtMaxHeight != a3.dirtMaxHeight) {
                return false;
            }
            if (a2.diamondMaxHeight != a3.diamondMaxHeight) {
                return false;
            }
            if (a2.redstoneMaxHeight != a3.redstoneMaxHeight) {
                return false;
            }
            if (Float.compare(a3.biomeScaleWeight, a2.biomeScaleWeight) != 0) {
                return false;
            }
            if (Float.compare(a3.upperLimitScale, a2.upperLimitScale) != 0) {
                return false;
            }
            if (a2.useVillages != a3.useVillages) {
                return false;
            }
            if (a2.useMineShafts != a3.useMineShafts) {
                return false;
            }
            if (a2.useWaterLakes != a3.useWaterLakes) {
                return false;
            }
            if (a2.useRavines != a3.useRavines) {
                return false;
            }
            if (a2.useCaves != a3.useCaves) {
                return false;
            }
            if (a2.useTemples != a3.useTemples) {
                return false;
            }
            if (a2.useMonuments != a3.useMonuments) {
                return false;
            }
            if (a2.useLavaLakes != a3.useLavaLakes) {
                return false;
            }
            if (a2.useDungeons != a3.useDungeons) {
                return false;
            }
            if (a2.useLavaOceans != a3.useLavaOceans) {
                return false;
            }
            if (a2.useStrongholds != a3.useStrongholds) {
                return false;
            }
            if (a2.coalCount == a3.coalCount) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ChunkProviderSettings$Factory jsonToFactory(String a) {
        if (a.length() == 0) {
            ChunkProviderSettings$Factory chunkProviderSettings$Factory;
            chunkProviderSettings$Factory.func_177863_a();
            return chunkProviderSettings$Factory;
        }
        try {
            return (ChunkProviderSettings$Factory)JSON_ADAPTER.fromJson(a, ChunkProviderSettings$Factory.class);
        }
        catch (Exception a2) {
            ChunkProviderSettings$Factory chunkProviderSettings$Factory;
            chunkProviderSettings$Factory.func_177863_a();
            return chunkProviderSettings$Factory;
        }
    }

    public ChunkProviderSettings func_177864_b() {
        ChunkProviderSettings$Factory a;
        return new ChunkProviderSettings(a, null);
    }

    public ChunkProviderSettings$Factory() {
        ChunkProviderSettings$Factory a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory2 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory3 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory4 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory5 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory6 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory7 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory8 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory9 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory10 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory11 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory12 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory13 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory14 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory15 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory16 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory17 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory18 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory19 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory20 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory21 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory22 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory23 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory24 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory25 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory26 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory27 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory28 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory29 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory30 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory31 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory32 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory33 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory34 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory35 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory36 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory37 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory38 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory39 = a;
        chunkProviderSettings$Factory39.biomeDepthOffset = 684.412f;
        chunkProviderSettings$Factory39.mainNoiseScaleZ = 684.412f;
        chunkProviderSettings$Factory38.upperLimitScale = 512.0f;
        chunkProviderSettings$Factory38.lowerLimitScale = 512.0f;
        chunkProviderSettings$Factory37.coordinateScale = 200.0f;
        chunkProviderSettings$Factory37.baseSize = 200.0f;
        chunkProviderSettings$Factory36.depthNoiseScaleX = 0.5f;
        chunkProviderSettings$Factory36.biomeDepthWeight = 80.0f;
        chunkProviderSettings$Factory35.stretchY = 160.0f;
        chunkProviderSettings$Factory35.heightScale = 80.0f;
        chunkProviderSettings$Factory34.mainNoiseScaleX = 8.5f;
        chunkProviderSettings$Factory34.biomeScaleWeight = 12.0f;
        chunkProviderSettings$Factory33.biomeScaleOffset = 1.0f;
        chunkProviderSettings$Factory33.depthNoiseScaleExponent = 0.0f;
        chunkProviderSettings$Factory32.depthNoiseScaleZ = 1.0f;
        chunkProviderSettings$Factory32.mainNoiseScaleY = 0.0f;
        chunkProviderSettings$Factory31.redstoneMaxHeight = 63;
        chunkProviderSettings$Factory31.useVillages = true;
        chunkProviderSettings$Factory30.useMineShafts = true;
        chunkProviderSettings$Factory30.graniteCount = 8;
        chunkProviderSettings$Factory29.useMonuments = true;
        chunkProviderSettings$Factory29.useLavaOceans = true;
        chunkProviderSettings$Factory28.useCaves = true;
        chunkProviderSettings$Factory28.useLavaLakes = true;
        chunkProviderSettings$Factory27.useDungeons = true;
        chunkProviderSettings$Factory27.useTemples = true;
        chunkProviderSettings$Factory26.useStrongholds = true;
        chunkProviderSettings$Factory26.coalCount = 4;
        chunkProviderSettings$Factory25.useWaterLakes = true;
        chunkProviderSettings$Factory25.waterLakeChance = 80;
        chunkProviderSettings$Factory24.useRavines = false;
        chunkProviderSettings$Factory24.andesiteSize = -1;
        chunkProviderSettings$Factory23.dirtSize = 4;
        chunkProviderSettings$Factory23.diamondMaxHeight = 4;
        chunkProviderSettings$Factory22.ironCount = 33;
        chunkProviderSettings$Factory22.goldCount = 10;
        chunkProviderSettings$Factory21.dioriteMaxHeight = 0;
        chunkProviderSettings$Factory21.fixedBiome = 256;
        chunkProviderSettings$Factory20.gravelCount = 33;
        chunkProviderSettings$Factory20.dioriteCount = 8;
        chunkProviderSettings$Factory19.lapisCenterHeight = 0;
        chunkProviderSettings$Factory19.gravelSize = 256;
        chunkProviderSettings$Factory18.lavaLakeChance = 33;
        chunkProviderSettings$Factory18.lapisSpread = 10;
        chunkProviderSettings$Factory17.andesiteMaxHeight = 0;
        chunkProviderSettings$Factory17.redstoneCount = 80;
        chunkProviderSettings$Factory16.ironMinHeight = 33;
        chunkProviderSettings$Factory16.biomeSize = 10;
        chunkProviderSettings$Factory15.goldMaxHeight = 0;
        chunkProviderSettings$Factory15.gravelMinHeight = 80;
        chunkProviderSettings$Factory14.lapisSize = 33;
        chunkProviderSettings$Factory14.goldMinHeight = 10;
        chunkProviderSettings$Factory13.redstoneMinHeight = 0;
        chunkProviderSettings$Factory13.coalSize = 80;
        chunkProviderSettings$Factory12.diamondMinHeight = 17;
        chunkProviderSettings$Factory12.goldSize = 20;
        chunkProviderSettings$Factory11.andesiteCount = 0;
        chunkProviderSettings$Factory11.diamondCount = 128;
        chunkProviderSettings$Factory10.riverSize = 9;
        chunkProviderSettings$Factory10.gravelMaxHeight = 20;
        chunkProviderSettings$Factory9.graniteSize = 0;
        chunkProviderSettings$Factory9.dirtCount = 64;
        chunkProviderSettings$Factory8.lapisCount = 9;
        chunkProviderSettings$Factory8.graniteMaxHeight = 2;
        chunkProviderSettings$Factory7.andesiteMinHeight = 0;
        chunkProviderSettings$Factory7.seaLevel = 32;
        chunkProviderSettings$Factory6.dirtMaxHeight = 8;
        chunkProviderSettings$Factory6.dungeonChance = 8;
        chunkProviderSettings$Factory5.redstoneSize = 0;
        chunkProviderSettings$Factory5.ironMaxHeight = 16;
        chunkProviderSettings$Factory4.coalMaxHeight = 8;
        chunkProviderSettings$Factory4.coalMinHeight = 1;
        chunkProviderSettings$Factory3.dirtMinHeight = 0;
        chunkProviderSettings$Factory3.dioriteMinHeight = 16;
        chunkProviderSettings$Factory2.diamondSize = 7;
        chunkProviderSettings$Factory2.ironSize = 1;
        chunkProviderSettings$Factory.graniteMinHeight = 16;
        chunkProviderSettings$Factory.dioriteSize = 16;
    }

    public int hashCode() {
        ChunkProviderSettings$Factory a;
        int a2 = a.biomeDepthOffset != 0.0f ? Float.floatToIntBits(a.biomeDepthOffset) : 0;
        a2 = 31 * a2 + (a.mainNoiseScaleZ != 0.0f ? Float.floatToIntBits(a.mainNoiseScaleZ) : 0);
        a2 = 31 * a2 + (a.upperLimitScale != 0.0f ? Float.floatToIntBits(a.upperLimitScale) : 0);
        a2 = 31 * a2 + (a.lowerLimitScale != 0.0f ? Float.floatToIntBits(a.lowerLimitScale) : 0);
        a2 = 31 * a2 + (a.coordinateScale != 0.0f ? Float.floatToIntBits(a.coordinateScale) : 0);
        a2 = 31 * a2 + (a.baseSize != 0.0f ? Float.floatToIntBits(a.baseSize) : 0);
        a2 = 31 * a2 + (a.depthNoiseScaleX != 0.0f ? Float.floatToIntBits(a.depthNoiseScaleX) : 0);
        a2 = 31 * a2 + (a.biomeDepthWeight != 0.0f ? Float.floatToIntBits(a.biomeDepthWeight) : 0);
        a2 = 31 * a2 + (a.stretchY != 0.0f ? Float.floatToIntBits(a.stretchY) : 0);
        a2 = 31 * a2 + (a.heightScale != 0.0f ? Float.floatToIntBits(a.heightScale) : 0);
        a2 = 31 * a2 + (a.mainNoiseScaleX != 0.0f ? Float.floatToIntBits(a.mainNoiseScaleX) : 0);
        a2 = 31 * a2 + (a.biomeScaleWeight != 0.0f ? Float.floatToIntBits(a.biomeScaleWeight) : 0);
        a2 = 31 * a2 + (a.biomeScaleOffset != 0.0f ? Float.floatToIntBits(a.biomeScaleOffset) : 0);
        a2 = 31 * a2 + (a.depthNoiseScaleExponent != 0.0f ? Float.floatToIntBits(a.depthNoiseScaleExponent) : 0);
        a2 = 31 * a2 + (a.depthNoiseScaleZ != 0.0f ? Float.floatToIntBits(a.depthNoiseScaleZ) : 0);
        a2 = 31 * a2 + (a.mainNoiseScaleY != 0.0f ? Float.floatToIntBits(a.mainNoiseScaleY) : 0);
        a2 = 31 * a2 + a.redstoneMaxHeight;
        a2 = 31 * a2 + (a.useVillages ? 1 : 0);
        a2 = 31 * a2 + (a.useMineShafts ? 1 : 0);
        a2 = 31 * a2 + a.graniteCount;
        a2 = 31 * a2 + (a.useMonuments ? 1 : 0);
        a2 = 31 * a2 + (a.useLavaOceans ? 1 : 0);
        a2 = 31 * a2 + (a.useCaves ? 1 : 0);
        a2 = 31 * a2 + (a.useLavaLakes ? 1 : 0);
        a2 = 31 * a2 + (a.useDungeons ? 1 : 0);
        a2 = 31 * a2 + (a.useTemples ? 1 : 0);
        a2 = 31 * a2 + (a.useStrongholds ? 1 : 0);
        a2 = 31 * a2 + a.coalCount;
        a2 = 31 * a2 + (a.useWaterLakes ? 1 : 0);
        a2 = 31 * a2 + a.waterLakeChance;
        a2 = 31 * a2 + (a.useRavines ? 1 : 0);
        a2 = 31 * a2 + a.andesiteSize;
        a2 = 31 * a2 + a.dirtSize;
        a2 = 31 * a2 + a.diamondMaxHeight;
        a2 = 31 * a2 + a.ironCount;
        a2 = 31 * a2 + a.goldCount;
        a2 = 31 * a2 + a.dioriteMaxHeight;
        a2 = 31 * a2 + a.fixedBiome;
        a2 = 31 * a2 + a.gravelCount;
        a2 = 31 * a2 + a.dioriteCount;
        a2 = 31 * a2 + a.lapisCenterHeight;
        a2 = 31 * a2 + a.gravelSize;
        a2 = 31 * a2 + a.lavaLakeChance;
        a2 = 31 * a2 + a.lapisSpread;
        a2 = 31 * a2 + a.andesiteMaxHeight;
        a2 = 31 * a2 + a.redstoneCount;
        a2 = 31 * a2 + a.ironMinHeight;
        a2 = 31 * a2 + a.biomeSize;
        a2 = 31 * a2 + a.goldMaxHeight;
        a2 = 31 * a2 + a.gravelMinHeight;
        a2 = 31 * a2 + a.lapisSize;
        a2 = 31 * a2 + a.goldMinHeight;
        a2 = 31 * a2 + a.redstoneMinHeight;
        a2 = 31 * a2 + a.coalSize;
        a2 = 31 * a2 + a.diamondMinHeight;
        a2 = 31 * a2 + a.goldSize;
        a2 = 31 * a2 + a.andesiteCount;
        a2 = 31 * a2 + a.diamondCount;
        a2 = 31 * a2 + a.riverSize;
        a2 = 31 * a2 + a.gravelMaxHeight;
        a2 = 31 * a2 + a.graniteSize;
        a2 = 31 * a2 + a.dirtCount;
        a2 = 31 * a2 + a.lapisCount;
        a2 = 31 * a2 + a.graniteMaxHeight;
        a2 = 31 * a2 + a.andesiteMinHeight;
        a2 = 31 * a2 + a.seaLevel;
        a2 = 31 * a2 + a.dirtMaxHeight;
        a2 = 31 * a2 + a.dungeonChance;
        a2 = 31 * a2 + a.redstoneSize;
        a2 = 31 * a2 + a.ironMaxHeight;
        a2 = 31 * a2 + a.coalMaxHeight;
        a2 = 31 * a2 + a.coalMinHeight;
        a2 = 31 * a2 + a.dirtMinHeight;
        a2 = 31 * a2 + a.dioriteMinHeight;
        a2 = 31 * a2 + a.diamondSize;
        a2 = 31 * a2 + a.ironSize;
        a2 = 31 * a2 + a.graniteMinHeight;
        a2 = 31 * a2 + a.dioriteSize;
        return a2;
    }

    public String toString() {
        ChunkProviderSettings$Factory a;
        return JSON_ADAPTER.toJson((Object)a);
    }

    public void func_177863_a() {
        ChunkProviderSettings$Factory a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory2 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory3 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory4 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory5 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory6 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory7 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory8 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory9 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory10 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory11 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory12 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory13 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory14 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory15 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory16 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory17 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory18 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory19 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory20 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory21 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory22 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory23 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory24 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory25 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory26 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory27 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory28 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory29 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory30 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory31 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory32 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory33 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory34 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory35 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory36 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory37 = a;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory38 = a;
        a();
        chunkProviderSettings$Factory38.biomeDepthOffset = 684.412f;
        chunkProviderSettings$Factory38.mainNoiseScaleZ = 684.412f;
        chunkProviderSettings$Factory37.upperLimitScale = 512.0f;
        chunkProviderSettings$Factory37.lowerLimitScale = 512.0f;
        chunkProviderSettings$Factory36.coordinateScale = 200.0f;
        chunkProviderSettings$Factory36.baseSize = 200.0f;
        chunkProviderSettings$Factory35.depthNoiseScaleX = 0.5f;
        chunkProviderSettings$Factory35.biomeDepthWeight = 80.0f;
        chunkProviderSettings$Factory34.stretchY = 160.0f;
        chunkProviderSettings$Factory34.heightScale = 80.0f;
        chunkProviderSettings$Factory33.mainNoiseScaleX = 8.5f;
        chunkProviderSettings$Factory33.biomeScaleWeight = 12.0f;
        chunkProviderSettings$Factory32.biomeScaleOffset = 1.0f;
        chunkProviderSettings$Factory32.depthNoiseScaleExponent = 0.0f;
        chunkProviderSettings$Factory31.depthNoiseScaleZ = 1.0f;
        chunkProviderSettings$Factory31.mainNoiseScaleY = 0.0f;
        chunkProviderSettings$Factory30.redstoneMaxHeight = 63;
        chunkProviderSettings$Factory30.useVillages = true;
        chunkProviderSettings$Factory29.useMineShafts = true;
        chunkProviderSettings$Factory29.graniteCount = 8;
        chunkProviderSettings$Factory28.useMonuments = true;
        chunkProviderSettings$Factory28.useLavaOceans = true;
        chunkProviderSettings$Factory27.useCaves = true;
        chunkProviderSettings$Factory27.useLavaLakes = true;
        chunkProviderSettings$Factory26.useDungeons = true;
        chunkProviderSettings$Factory26.useTemples = true;
        chunkProviderSettings$Factory25.useStrongholds = true;
        chunkProviderSettings$Factory25.coalCount = 4;
        chunkProviderSettings$Factory24.useWaterLakes = true;
        chunkProviderSettings$Factory24.waterLakeChance = 80;
        chunkProviderSettings$Factory23.useRavines = false;
        chunkProviderSettings$Factory23.andesiteSize = -1;
        chunkProviderSettings$Factory22.dirtSize = 4;
        chunkProviderSettings$Factory22.diamondMaxHeight = 4;
        chunkProviderSettings$Factory21.ironCount = 33;
        chunkProviderSettings$Factory21.goldCount = 10;
        chunkProviderSettings$Factory20.dioriteMaxHeight = 0;
        chunkProviderSettings$Factory20.fixedBiome = 256;
        chunkProviderSettings$Factory19.gravelCount = 33;
        chunkProviderSettings$Factory19.dioriteCount = 8;
        chunkProviderSettings$Factory18.lapisCenterHeight = 0;
        chunkProviderSettings$Factory18.gravelSize = 256;
        chunkProviderSettings$Factory17.lavaLakeChance = 33;
        chunkProviderSettings$Factory17.lapisSpread = 10;
        chunkProviderSettings$Factory16.andesiteMaxHeight = 0;
        chunkProviderSettings$Factory16.redstoneCount = 80;
        chunkProviderSettings$Factory15.ironMinHeight = 33;
        chunkProviderSettings$Factory15.biomeSize = 10;
        chunkProviderSettings$Factory14.goldMaxHeight = 0;
        chunkProviderSettings$Factory14.gravelMinHeight = 80;
        chunkProviderSettings$Factory13.lapisSize = 33;
        chunkProviderSettings$Factory13.goldMinHeight = 10;
        chunkProviderSettings$Factory12.redstoneMinHeight = 0;
        chunkProviderSettings$Factory12.coalSize = 80;
        chunkProviderSettings$Factory11.diamondMinHeight = 17;
        chunkProviderSettings$Factory11.goldSize = 20;
        chunkProviderSettings$Factory10.andesiteCount = 0;
        chunkProviderSettings$Factory10.diamondCount = 128;
        chunkProviderSettings$Factory9.riverSize = 9;
        chunkProviderSettings$Factory9.gravelMaxHeight = 20;
        chunkProviderSettings$Factory8.graniteSize = 0;
        chunkProviderSettings$Factory8.dirtCount = 64;
        chunkProviderSettings$Factory7.lapisCount = 9;
        chunkProviderSettings$Factory7.graniteMaxHeight = 2;
        chunkProviderSettings$Factory6.andesiteMinHeight = 0;
        chunkProviderSettings$Factory6.seaLevel = 32;
        chunkProviderSettings$Factory5.dirtMaxHeight = 8;
        chunkProviderSettings$Factory5.dungeonChance = 8;
        chunkProviderSettings$Factory4.redstoneSize = 0;
        chunkProviderSettings$Factory4.ironMaxHeight = 16;
        chunkProviderSettings$Factory3.coalMaxHeight = 8;
        chunkProviderSettings$Factory3.coalMinHeight = 1;
        chunkProviderSettings$Factory2.dirtMinHeight = 0;
        chunkProviderSettings$Factory2.dioriteMinHeight = 16;
        chunkProviderSettings$Factory.diamondSize = 7;
        chunkProviderSettings$Factory.ironSize = 1;
        a.graniteMinHeight = 16;
        a.dioriteSize = 16;
        a();
    }
}

