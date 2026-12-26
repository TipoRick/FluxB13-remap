/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  org.lwjgl.util.vector.Vector3f
 */
package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.MathHelper;
import org.lwjgl.util.vector.Vector3f;

public class BlockPart$Deserializer
implements JsonDeserializer {
    private BlockPartRotation parseRotation(JsonObject a) {
        BlockPartRotation a2 = null;
        if (a.has("rotation")) {
            BlockPart$Deserializer a3;
            JsonObject a4 = JsonUtils.getJsonObject(a, "rotation");
            Vector3f a5 = a3.parsePosition(a4, "origin");
            a5.scale(0.0625f);
            BlockPart$Deserializer blockPart$Deserializer = a3;
            EnumFacing$Axis a6 = blockPart$Deserializer.parseAxis(a4);
            float a7 = blockPart$Deserializer.parseAngle(a4);
            boolean a8 = JsonUtils.getBoolean(a4, "rescale", false);
            a2 = new BlockPartRotation(a5, a6, a7, a8);
        }
        return a2;
    }

    private Vector3f parsePositionTo(JsonObject a) {
        Vector3f vector3f;
        BlockPart$Deserializer a2;
        Vector3f a3 = a2.parsePosition(a, "to");
        if (vector3f.x >= -16.0f && a3.y >= -16.0f && a3.z >= -16.0f && a3.x <= 32.0f && a3.y <= 32.0f && a3.z <= 32.0f) {
            return a3;
        }
        throw new JsonParseException(new StringBuilder().insert(0, "'to' specifier exceeds the allowed boundaries: ").append(a3).toString());
    }

    private EnumFacing$Axis parseAxis(JsonObject a) {
        String a2 = JsonUtils.getString(a, "axis");
        EnumFacing$Axis a3 = EnumFacing$Axis.byName(a2.toLowerCase());
        if (a3 == null) {
            throw new JsonParseException(new StringBuilder().insert(0, "Invalid rotation axis: ").append(a2).toString());
        }
        return a3;
    }

    public BlockPart deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        BlockPart$Deserializer a4;
        JsonObject a5 = a.getAsJsonObject();
        BlockPart$Deserializer blockPart$Deserializer = a4;
        Vector3f a6 = blockPart$Deserializer.parsePositionFrom(a5);
        Vector3f a7 = blockPart$Deserializer.parsePositionTo(a5);
        BlockPartRotation a8 = blockPart$Deserializer.parseRotation(a5);
        Map a9 = blockPart$Deserializer.parseFaces(a3, a5);
        if (a5.has("shade") && !JsonUtils.hasField(a5, "shade")) {
            throw new JsonParseException("Expected shade to be a Boolean");
        }
        boolean a10 = JsonUtils.getBoolean(a5, "shade", true);
        return new BlockPart(a6, a7, a9, a8, a10);
    }

    private Vector3f parsePosition(JsonObject a, String a2) {
        int a3;
        JsonArray a4 = JsonUtils.getJsonArray(a, a2);
        if (a4.size() != 3) {
            throw new JsonParseException(new StringBuilder().insert(0, "Expected 3 ").append(a2).append(" values, found: ").append(a4.size()).toString());
        }
        float[] a5 = new float[3];
        int n = a3 = 0;
        while (n < a5.length) {
            int n2 = a3;
            float f = JsonUtils.getFloat(a4.get(a3), new StringBuilder().insert(0, a2).append("[").append(n2).append("]").toString());
            a5[n2] = f;
            n = ++a3;
        }
        return new Vector3f(a5[0], a5[1], a5[2]);
    }

    private EnumFacing parseEnumFacing(String a) {
        EnumFacing a2 = EnumFacing.byName(a);
        if (a2 == null) {
            throw new JsonParseException(new StringBuilder().insert(0, "Unknown facing: ").append(a).toString());
        }
        return a2;
    }

    private Map parseFacesCheck(JsonDeserializationContext a, JsonObject a2) {
        Iterator iterator;
        EnumMap a3 = Maps.newEnumMap(EnumFacing.class);
        Iterator iterator2 = iterator = JsonUtils.getJsonObject(a2, "faces").entrySet().iterator();
        while (iterator2.hasNext()) {
            BlockPart$Deserializer a4;
            Map.Entry a5 = (Map.Entry)iterator.next();
            EnumFacing a6 = a4.parseEnumFacing((String)a5.getKey());
            a3.put(a6, (BlockPartFace)a.deserialize((JsonElement)a5.getValue(), BlockPartFace.class));
            iterator2 = iterator;
        }
        return a3;
    }

    private Map parseFaces(JsonDeserializationContext a, JsonObject a2) {
        BlockPart$Deserializer a3;
        Map a4 = a3.parseFacesCheck(a, a2);
        if (a4.isEmpty()) {
            throw new JsonParseException("Expected between 1 and 6 unique faces, got 0");
        }
        return a4;
    }

    private Vector3f parsePositionFrom(JsonObject a) {
        Vector3f vector3f;
        BlockPart$Deserializer a2;
        Vector3f a3 = a2.parsePosition(a, "from");
        if (vector3f.x >= -16.0f && a3.y >= -16.0f && a3.z >= -16.0f && a3.x <= 32.0f && a3.y <= 32.0f && a3.z <= 32.0f) {
            return a3;
        }
        throw new JsonParseException(new StringBuilder().insert(0, "'from' specifier exceeds the allowed boundaries: ").append(a3).toString());
    }

    private float parseAngle(JsonObject a) {
        float a2 = JsonUtils.getFloat(a, "angle");
        if (a2 != 0.0f && MathHelper.wrapAngleTo180_float(a2) != 22.5f && MathHelper.wrapAngleTo180_float(a2) != 45.0f) {
            throw new JsonParseException(new StringBuilder().insert(0, "Invalid rotation ").append(a2).append(" found, only -45/-22.5/0/22.5/45 allowed").toString());
        }
        return a2;
    }

    public BlockPart$Deserializer() {
        BlockPart$Deserializer a;
    }
}

