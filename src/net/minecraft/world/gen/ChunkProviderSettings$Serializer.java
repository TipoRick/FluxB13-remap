/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 */
package net.minecraft.world.gen;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.util.JsonUtils;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.ChunkProviderSettings$Factory;

public class ChunkProviderSettings$Serializer
implements JsonDeserializer,
JsonSerializer {
    public ChunkProviderSettings$Serializer() {
        ChunkProviderSettings$Serializer a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ChunkProviderSettings$Factory deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        ChunkProviderSettings$Factory chunkProviderSettings$Factory;
        JsonObject a4 = a.getAsJsonObject();
        chunkProviderSettings$Factory.func_177863_a();
        ChunkProviderSettings$Factory a5 = chunkProviderSettings$Factory;
        try {
            block5: {
                ChunkProviderSettings$Factory chunkProviderSettings$Factory2;
                block4: {
                    block3: {
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory3 = a5;
                        JsonObject jsonObject = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory4 = a5;
                        JsonObject jsonObject2 = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory5 = a5;
                        JsonObject jsonObject3 = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory6 = a5;
                        JsonObject jsonObject4 = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory7 = a5;
                        JsonObject jsonObject5 = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory8 = a5;
                        JsonObject jsonObject6 = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory9 = a5;
                        JsonObject jsonObject7 = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory10 = a5;
                        JsonObject jsonObject8 = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory11 = a5;
                        JsonObject jsonObject9 = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory12 = a5;
                        JsonObject jsonObject10 = a4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory13 = a5;
                        chunkProviderSettings$Factory13.biomeDepthOffset = JsonUtils.getFloat(a4, "coordinateScale", a5.biomeDepthOffset);
                        chunkProviderSettings$Factory13.mainNoiseScaleZ = JsonUtils.getFloat(a4, "heightScale", a5.mainNoiseScaleZ);
                        a5.lowerLimitScale = JsonUtils.getFloat(jsonObject10, "lowerLimitScale", a5.lowerLimitScale);
                        chunkProviderSettings$Factory12.upperLimitScale = JsonUtils.getFloat(jsonObject10, "upperLimitScale", a5.upperLimitScale);
                        chunkProviderSettings$Factory12.coordinateScale = JsonUtils.getFloat(a4, "depthNoiseScaleX", a5.coordinateScale);
                        a5.baseSize = JsonUtils.getFloat(jsonObject9, "depthNoiseScaleZ", a5.baseSize);
                        chunkProviderSettings$Factory11.depthNoiseScaleX = JsonUtils.getFloat(jsonObject9, "depthNoiseScaleExponent", a5.depthNoiseScaleX);
                        chunkProviderSettings$Factory11.biomeDepthWeight = JsonUtils.getFloat(a4, "mainNoiseScaleX", a5.biomeDepthWeight);
                        a5.stretchY = JsonUtils.getFloat(jsonObject8, "mainNoiseScaleY", a5.stretchY);
                        chunkProviderSettings$Factory10.heightScale = JsonUtils.getFloat(jsonObject8, "mainNoiseScaleZ", a5.heightScale);
                        chunkProviderSettings$Factory10.mainNoiseScaleX = JsonUtils.getFloat(a4, "baseSize", a5.mainNoiseScaleX);
                        a5.biomeScaleWeight = JsonUtils.getFloat(jsonObject7, "stretchY", a5.biomeScaleWeight);
                        chunkProviderSettings$Factory9.biomeScaleOffset = JsonUtils.getFloat(jsonObject7, "biomeDepthWeight", a5.biomeScaleOffset);
                        chunkProviderSettings$Factory9.depthNoiseScaleExponent = JsonUtils.getFloat(a4, "biomeDepthOffset", a5.depthNoiseScaleExponent);
                        a5.depthNoiseScaleZ = JsonUtils.getFloat(jsonObject6, "biomeScaleWeight", a5.depthNoiseScaleZ);
                        chunkProviderSettings$Factory8.mainNoiseScaleY = JsonUtils.getFloat(jsonObject6, "biomeScaleOffset", a5.mainNoiseScaleY);
                        chunkProviderSettings$Factory8.redstoneMaxHeight = JsonUtils.getInt(a4, "seaLevel", a5.redstoneMaxHeight);
                        a5.useVillages = JsonUtils.getBoolean(jsonObject5, "useCaves", a5.useVillages);
                        chunkProviderSettings$Factory7.useMineShafts = JsonUtils.getBoolean(jsonObject5, "useDungeons", a5.useMineShafts);
                        chunkProviderSettings$Factory7.graniteCount = JsonUtils.getInt(a4, "dungeonChance", a5.graniteCount);
                        a5.useMonuments = JsonUtils.getBoolean(jsonObject4, "useStrongholds", a5.useMonuments);
                        chunkProviderSettings$Factory6.useLavaOceans = JsonUtils.getBoolean(jsonObject4, "useVillages", a5.useLavaOceans);
                        chunkProviderSettings$Factory6.useCaves = JsonUtils.getBoolean(a4, "useMineShafts", a5.useCaves);
                        a5.useLavaLakes = JsonUtils.getBoolean(jsonObject3, "useTemples", a5.useLavaLakes);
                        chunkProviderSettings$Factory5.useDungeons = JsonUtils.getBoolean(jsonObject3, "useMonuments", a5.useDungeons);
                        chunkProviderSettings$Factory5.useTemples = JsonUtils.getBoolean(a4, "useRavines", a5.useTemples);
                        a5.useStrongholds = JsonUtils.getBoolean(jsonObject2, "useWaterLakes", a5.useStrongholds);
                        chunkProviderSettings$Factory4.coalCount = JsonUtils.getInt(jsonObject2, "waterLakeChance", a5.coalCount);
                        chunkProviderSettings$Factory4.useWaterLakes = JsonUtils.getBoolean(a4, "useLavaLakes", a5.useWaterLakes);
                        a5.waterLakeChance = JsonUtils.getInt(jsonObject, "lavaLakeChance", a5.waterLakeChance);
                        chunkProviderSettings$Factory3.useRavines = JsonUtils.getBoolean(jsonObject, "useLavaOceans", a5.useRavines);
                        chunkProviderSettings$Factory3.andesiteSize = JsonUtils.getInt(a4, "fixedBiome", a5.andesiteSize);
                        if (a5.andesiteSize >= 38) break block3;
                        if (a5.andesiteSize < -1) break block3;
                        if (a5.andesiteSize < BiomeGenBase.mesaPlateau.fillerBlockMetadata) break block4;
                        ChunkProviderSettings$Factory chunkProviderSettings$Factory14 = a5;
                        chunkProviderSettings$Factory2 = chunkProviderSettings$Factory14;
                        chunkProviderSettings$Factory14.andesiteSize += 2;
                        break block5;
                    }
                    a5.andesiteSize = -1;
                }
                chunkProviderSettings$Factory2 = a5;
            }
            chunkProviderSettings$Factory2.dirtSize = JsonUtils.getInt(a4, "biomeSize", a5.dirtSize);
            ChunkProviderSettings$Factory chunkProviderSettings$Factory15 = a5;
            JsonObject jsonObject = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory16 = a5;
            JsonObject jsonObject11 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory17 = a5;
            JsonObject jsonObject12 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory18 = a5;
            JsonObject jsonObject13 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory19 = a5;
            JsonObject jsonObject14 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory20 = a5;
            JsonObject jsonObject15 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory21 = a5;
            JsonObject jsonObject16 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory22 = a5;
            JsonObject jsonObject17 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory23 = a5;
            JsonObject jsonObject18 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory24 = a5;
            JsonObject jsonObject19 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory25 = a5;
            JsonObject jsonObject20 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory26 = a5;
            JsonObject jsonObject21 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory27 = a5;
            JsonObject jsonObject22 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory28 = a5;
            JsonObject jsonObject23 = a4;
            ChunkProviderSettings$Factory chunkProviderSettings$Factory29 = a5;
            JsonObject jsonObject24 = a4;
            a5.diamondMaxHeight = JsonUtils.getInt(jsonObject24, "riverSize", a5.diamondMaxHeight);
            chunkProviderSettings$Factory29.ironCount = JsonUtils.getInt(jsonObject24, "dirtSize", a5.ironCount);
            chunkProviderSettings$Factory29.goldCount = JsonUtils.getInt(a4, "dirtCount", a5.goldCount);
            a5.dioriteMaxHeight = JsonUtils.getInt(jsonObject23, "dirtMinHeight", a5.dioriteMaxHeight);
            chunkProviderSettings$Factory28.fixedBiome = JsonUtils.getInt(jsonObject23, "dirtMaxHeight", a5.fixedBiome);
            chunkProviderSettings$Factory28.gravelCount = JsonUtils.getInt(a4, "gravelSize", a5.gravelCount);
            a5.dioriteCount = JsonUtils.getInt(jsonObject22, "gravelCount", a5.dioriteCount);
            chunkProviderSettings$Factory27.lapisCenterHeight = JsonUtils.getInt(jsonObject22, "gravelMinHeight", a5.lapisCenterHeight);
            chunkProviderSettings$Factory27.gravelSize = JsonUtils.getInt(a4, "gravelMaxHeight", a5.gravelSize);
            a5.lavaLakeChance = JsonUtils.getInt(jsonObject21, "graniteSize", a5.lavaLakeChance);
            chunkProviderSettings$Factory26.lapisSpread = JsonUtils.getInt(jsonObject21, "graniteCount", a5.lapisSpread);
            chunkProviderSettings$Factory26.andesiteMaxHeight = JsonUtils.getInt(a4, "graniteMinHeight", a5.andesiteMaxHeight);
            a5.redstoneCount = JsonUtils.getInt(jsonObject20, "graniteMaxHeight", a5.redstoneCount);
            chunkProviderSettings$Factory25.ironMinHeight = JsonUtils.getInt(jsonObject20, "dioriteSize", a5.ironMinHeight);
            chunkProviderSettings$Factory25.biomeSize = JsonUtils.getInt(a4, "dioriteCount", a5.biomeSize);
            a5.goldMaxHeight = JsonUtils.getInt(jsonObject19, "dioriteMinHeight", a5.goldMaxHeight);
            chunkProviderSettings$Factory24.gravelMinHeight = JsonUtils.getInt(jsonObject19, "dioriteMaxHeight", a5.gravelMinHeight);
            chunkProviderSettings$Factory24.lapisSize = JsonUtils.getInt(a4, "andesiteSize", a5.lapisSize);
            a5.goldMinHeight = JsonUtils.getInt(jsonObject18, "andesiteCount", a5.goldMinHeight);
            chunkProviderSettings$Factory23.redstoneMinHeight = JsonUtils.getInt(jsonObject18, "andesiteMinHeight", a5.redstoneMinHeight);
            chunkProviderSettings$Factory23.coalSize = JsonUtils.getInt(a4, "andesiteMaxHeight", a5.coalSize);
            a5.diamondMinHeight = JsonUtils.getInt(jsonObject17, "coalSize", a5.diamondMinHeight);
            chunkProviderSettings$Factory22.goldSize = JsonUtils.getInt(jsonObject17, "coalCount", a5.goldSize);
            chunkProviderSettings$Factory22.andesiteCount = JsonUtils.getInt(a4, "coalMinHeight", a5.andesiteCount);
            a5.diamondCount = JsonUtils.getInt(jsonObject16, "coalMaxHeight", a5.diamondCount);
            chunkProviderSettings$Factory21.riverSize = JsonUtils.getInt(jsonObject16, "ironSize", a5.riverSize);
            chunkProviderSettings$Factory21.gravelMaxHeight = JsonUtils.getInt(a4, "ironCount", a5.gravelMaxHeight);
            a5.graniteSize = JsonUtils.getInt(jsonObject15, "ironMinHeight", a5.graniteSize);
            chunkProviderSettings$Factory20.dirtCount = JsonUtils.getInt(jsonObject15, "ironMaxHeight", a5.dirtCount);
            chunkProviderSettings$Factory20.lapisCount = JsonUtils.getInt(a4, "goldSize", a5.lapisCount);
            a5.graniteMaxHeight = JsonUtils.getInt(jsonObject14, "goldCount", a5.graniteMaxHeight);
            chunkProviderSettings$Factory19.andesiteMinHeight = JsonUtils.getInt(jsonObject14, "goldMinHeight", a5.andesiteMinHeight);
            chunkProviderSettings$Factory19.seaLevel = JsonUtils.getInt(a4, "goldMaxHeight", a5.seaLevel);
            a5.dirtMaxHeight = JsonUtils.getInt(jsonObject13, "redstoneSize", a5.dirtMaxHeight);
            chunkProviderSettings$Factory18.dungeonChance = JsonUtils.getInt(jsonObject13, "redstoneCount", a5.dungeonChance);
            chunkProviderSettings$Factory18.redstoneSize = JsonUtils.getInt(a4, "redstoneMinHeight", a5.redstoneSize);
            a5.ironMaxHeight = JsonUtils.getInt(jsonObject12, "redstoneMaxHeight", a5.ironMaxHeight);
            chunkProviderSettings$Factory17.coalMaxHeight = JsonUtils.getInt(jsonObject12, "diamondSize", a5.coalMaxHeight);
            chunkProviderSettings$Factory17.coalMinHeight = JsonUtils.getInt(a4, "diamondCount", a5.coalMinHeight);
            a5.dirtMinHeight = JsonUtils.getInt(jsonObject11, "diamondMinHeight", a5.dirtMinHeight);
            chunkProviderSettings$Factory16.dioriteMinHeight = JsonUtils.getInt(jsonObject11, "diamondMaxHeight", a5.dioriteMinHeight);
            chunkProviderSettings$Factory16.diamondSize = JsonUtils.getInt(a4, "lapisSize", a5.diamondSize);
            a5.ironSize = JsonUtils.getInt(jsonObject, "lapisCount", a5.ironSize);
            chunkProviderSettings$Factory15.graniteMinHeight = JsonUtils.getInt(jsonObject, "lapisCenterHeight", a5.graniteMinHeight);
            chunkProviderSettings$Factory15.dioriteSize = JsonUtils.getInt(a4, "lapisSpread", a5.dioriteSize);
            return a5;
        }
        catch (Exception exception) {
            return a5;
        }
    }

    /*
     * WARNING - void declaration
     */
    public JsonElement serialize(ChunkProviderSettings$Factory a, Type a2, JsonSerializationContext a3) {
        void a4;
        JsonObject jsonObject = new JsonObject();
        void v0 = a4;
        void v1 = a4;
        void v2 = a4;
        void v3 = a4;
        void v4 = a4;
        void v5 = a4;
        void v6 = a4;
        void v7 = a4;
        void v8 = a4;
        void v9 = a4;
        void v10 = a4;
        void v11 = a4;
        void v12 = a4;
        void v13 = a4;
        void v14 = a4;
        void v15 = a4;
        void v16 = a4;
        void v17 = a4;
        void v18 = a4;
        void v19 = a4;
        void v20 = a4;
        void v21 = a4;
        void v22 = a4;
        void v23 = a4;
        void v24 = a4;
        void v25 = a4;
        void v26 = a4;
        void v27 = a4;
        void v28 = a4;
        void v29 = a4;
        void v30 = a4;
        void v31 = a4;
        void v32 = a4;
        void v33 = a4;
        void v34 = a4;
        void v35 = a4;
        void v36 = a4;
        void v37 = a4;
        void v38 = a4;
        v38.addProperty("coordinateScale", (Number)Float.valueOf(a.biomeDepthOffset));
        v38.addProperty("heightScale", (Number)Float.valueOf(a.mainNoiseScaleZ));
        v37.addProperty("lowerLimitScale", (Number)Float.valueOf(a.lowerLimitScale));
        v37.addProperty("upperLimitScale", (Number)Float.valueOf(a.upperLimitScale));
        v36.addProperty("depthNoiseScaleX", (Number)Float.valueOf(a.coordinateScale));
        v36.addProperty("depthNoiseScaleZ", (Number)Float.valueOf(a.baseSize));
        v35.addProperty("depthNoiseScaleExponent", (Number)Float.valueOf(a.depthNoiseScaleX));
        v35.addProperty("mainNoiseScaleX", (Number)Float.valueOf(a.biomeDepthWeight));
        v34.addProperty("mainNoiseScaleY", (Number)Float.valueOf(a.stretchY));
        v34.addProperty("mainNoiseScaleZ", (Number)Float.valueOf(a.heightScale));
        v33.addProperty("baseSize", (Number)Float.valueOf(a.mainNoiseScaleX));
        v33.addProperty("stretchY", (Number)Float.valueOf(a.biomeScaleWeight));
        v32.addProperty("biomeDepthWeight", (Number)Float.valueOf(a.biomeScaleOffset));
        v32.addProperty("biomeDepthOffset", (Number)Float.valueOf(a.depthNoiseScaleExponent));
        v31.addProperty("biomeScaleWeight", (Number)Float.valueOf(a.depthNoiseScaleZ));
        v31.addProperty("biomeScaleOffset", (Number)Float.valueOf(a.mainNoiseScaleY));
        v30.addProperty("seaLevel", (Number)a.redstoneMaxHeight);
        v30.addProperty("useCaves", Boolean.valueOf(a.useVillages));
        v29.addProperty("useDungeons", Boolean.valueOf(a.useMineShafts));
        v29.addProperty("dungeonChance", (Number)a.graniteCount);
        v28.addProperty("useStrongholds", Boolean.valueOf(a.useMonuments));
        v28.addProperty("useVillages", Boolean.valueOf(a.useLavaOceans));
        v27.addProperty("useMineShafts", Boolean.valueOf(a.useCaves));
        v27.addProperty("useTemples", Boolean.valueOf(a.useLavaLakes));
        v26.addProperty("useMonuments", Boolean.valueOf(a.useDungeons));
        v26.addProperty("useRavines", Boolean.valueOf(a.useTemples));
        v25.addProperty("useWaterLakes", Boolean.valueOf(a.useStrongholds));
        v25.addProperty("waterLakeChance", (Number)a.coalCount);
        v24.addProperty("useLavaLakes", Boolean.valueOf(a.useWaterLakes));
        v24.addProperty("lavaLakeChance", (Number)a.waterLakeChance);
        v23.addProperty("useLavaOceans", Boolean.valueOf(a.useRavines));
        v23.addProperty("fixedBiome", (Number)a.andesiteSize);
        v22.addProperty("biomeSize", (Number)a.dirtSize);
        v22.addProperty("riverSize", (Number)a.diamondMaxHeight);
        v21.addProperty("dirtSize", (Number)a.ironCount);
        v21.addProperty("dirtCount", (Number)a.goldCount);
        v20.addProperty("dirtMinHeight", (Number)a.dioriteMaxHeight);
        v20.addProperty("dirtMaxHeight", (Number)a.fixedBiome);
        v19.addProperty("gravelSize", (Number)a.gravelCount);
        v19.addProperty("gravelCount", (Number)a.dioriteCount);
        v18.addProperty("gravelMinHeight", (Number)a.lapisCenterHeight);
        v18.addProperty("gravelMaxHeight", (Number)a.gravelSize);
        v17.addProperty("graniteSize", (Number)a.lavaLakeChance);
        v17.addProperty("graniteCount", (Number)a.lapisSpread);
        v16.addProperty("graniteMinHeight", (Number)a.andesiteMaxHeight);
        v16.addProperty("graniteMaxHeight", (Number)a.redstoneCount);
        v15.addProperty("dioriteSize", (Number)a.ironMinHeight);
        v15.addProperty("dioriteCount", (Number)a.biomeSize);
        v14.addProperty("dioriteMinHeight", (Number)a.goldMaxHeight);
        v14.addProperty("dioriteMaxHeight", (Number)a.gravelMinHeight);
        v13.addProperty("andesiteSize", (Number)a.lapisSize);
        v13.addProperty("andesiteCount", (Number)a.goldMinHeight);
        v12.addProperty("andesiteMinHeight", (Number)a.redstoneMinHeight);
        v12.addProperty("andesiteMaxHeight", (Number)a.coalSize);
        v11.addProperty("coalSize", (Number)a.diamondMinHeight);
        v11.addProperty("coalCount", (Number)a.goldSize);
        v10.addProperty("coalMinHeight", (Number)a.andesiteCount);
        v10.addProperty("coalMaxHeight", (Number)a.diamondCount);
        v9.addProperty("ironSize", (Number)a.riverSize);
        v9.addProperty("ironCount", (Number)a.gravelMaxHeight);
        v8.addProperty("ironMinHeight", (Number)a.graniteSize);
        v8.addProperty("ironMaxHeight", (Number)a.dirtCount);
        v7.addProperty("goldSize", (Number)a.lapisCount);
        v7.addProperty("goldCount", (Number)a.graniteMaxHeight);
        v6.addProperty("goldMinHeight", (Number)a.andesiteMinHeight);
        v6.addProperty("goldMaxHeight", (Number)a.seaLevel);
        v5.addProperty("redstoneSize", (Number)a.dirtMaxHeight);
        v5.addProperty("redstoneCount", (Number)a.dungeonChance);
        v4.addProperty("redstoneMinHeight", (Number)a.redstoneSize);
        v4.addProperty("redstoneMaxHeight", (Number)a.ironMaxHeight);
        v3.addProperty("diamondSize", (Number)a.coalMaxHeight);
        v3.addProperty("diamondCount", (Number)a.coalMinHeight);
        v2.addProperty("diamondMinHeight", (Number)a.dirtMinHeight);
        v2.addProperty("diamondMaxHeight", (Number)a.dioriteMinHeight);
        v1.addProperty("lapisSize", (Number)a.diamondSize);
        v1.addProperty("lapisCount", (Number)a.ironSize);
        v0.addProperty("lapisCenterHeight", (Number)a.graniteMinHeight);
        v0.addProperty("lapisSpread", (Number)a.dioriteSize);
        return v0;
    }
}

