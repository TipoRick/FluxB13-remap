/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  org.apache.commons.lang3.Validate
 */
package net.minecraft.client.resources.data;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import net.minecraft.client.resources.data.AnimationFrame;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.BaseMetadataSectionSerializer;
import net.minecraft.util.JsonUtils;
import org.apache.commons.lang3.Validate;

public class AnimationMetadataSectionSerializer
extends BaseMetadataSectionSerializer
implements JsonSerializer {
    private AnimationFrame parseAnimationFrame(int a, JsonElement a2) {
        if (a2.isJsonPrimitive()) {
            return new AnimationFrame(JsonUtils.getInt(a2, "frames[" + a + "]"));
        }
        if (a2.isJsonObject()) {
            JsonObject a3 = JsonUtils.getJsonObject(a2, "frames[" + a + "]");
            int a4 = JsonUtils.getInt(a3, "time", -1);
            if (a3.has("time")) {
                Validate.inclusiveBetween((long)1L, (long)Integer.MAX_VALUE, (long)a4, (String)"Invalid frame time");
            }
            int a5 = JsonUtils.getInt(a3, "index");
            Validate.inclusiveBetween((long)0L, (long)Integer.MAX_VALUE, (long)a5, (String)"Invalid frame index");
            return new AnimationFrame(a5, a4);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public JsonElement serialize(AnimationMetadataSection a, Type a2, JsonSerializationContext a3) {
        JsonObject a4 = new JsonObject();
        AnimationMetadataSection animationMetadataSection = a;
        a4.addProperty("frametime", (Number)animationMetadataSection.getFrameCount());
        if (animationMetadataSection.getFrameWidth() != -1) {
            a4.addProperty("width", (Number)a.getFrameWidth());
        }
        if (a.getFrameTime() != -1) {
            a4.addProperty("height", (Number)a.getFrameTime());
        }
        if (a.getFrameHeight() > 0) {
            int a5;
            JsonArray a6 = new JsonArray();
            int n = a5 = 0;
            while (n < a.getFrameHeight()) {
                if (a.frameHasTime(a5)) {
                    void a7;
                    JsonObject jsonObject = new JsonObject();
                    void v2 = a7;
                    v2.addProperty("index", (Number)a.getFrameTimeSingle(a5));
                    v2.addProperty("time", (Number)a.getFrameIndex(a5));
                    a6.add((JsonElement)v2);
                } else {
                    a6.add((JsonElement)new JsonPrimitive((Number)a.getFrameTimeSingle(a5)));
                }
                n = ++a5;
            }
            a4.add("frames", (JsonElement)a6);
        }
        return a4;
    }

    @Override
    public String getSectionName() {
        return "animation";
    }

    public AnimationMetadataSectionSerializer() {
        AnimationMetadataSectionSerializer a;
    }

    public AnimationMetadataSection deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        int a4;
        ArrayList a5 = Lists.newArrayList();
        JsonObject a6 = JsonUtils.getJsonObject(a, "metadata section");
        int a7 = JsonUtils.getInt(a6, "frametime", 1);
        if (a7 != 1) {
            Validate.inclusiveBetween((long)1L, (long)Integer.MAX_VALUE, (long)a7, (String)"Invalid default frame time");
        }
        if (a6.has("frames")) {
            try {
                JsonArray a8 = JsonUtils.getJsonArray(a6, "frames");
                for (a4 = 0; a4 < a8.size(); ++a4) {
                    AnimationMetadataSectionSerializer a9;
                    JsonElement a10 = a8.get(a4);
                    AnimationFrame a11 = a9.parseAnimationFrame(a4, a10);
                    if (a11 == null) continue;
                    a5.add(a11);
                }
            }
            catch (ClassCastException a12) {
                throw new JsonParseException(new StringBuilder().insert(0, "Invalid animation->frames: expected array, was ").append(a6.get("frames")).toString(), (Throwable)a12);
            }
        }
        JsonObject jsonObject = a6;
        int a13 = JsonUtils.getInt(jsonObject, "width", -1);
        a4 = JsonUtils.getInt(jsonObject, "height", -1);
        if (a13 != -1) {
            Validate.inclusiveBetween((long)1L, (long)Integer.MAX_VALUE, (long)a13, (String)"Invalid width");
        }
        if (a4 != -1) {
            Validate.inclusiveBetween((long)1L, (long)Integer.MAX_VALUE, (long)a4, (String)"Invalid height");
        }
        boolean a14 = JsonUtils.getBoolean(a6, "interpolate", false);
        return new AnimationMetadataSection(a5, a13, a4, a7, a14);
    }
}

