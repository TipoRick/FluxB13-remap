/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 */
package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variant;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;

public class ModelBlockDefinition$Variant$Deserializer
implements JsonDeserializer {
    private boolean parseUvLock(JsonObject a) {
        return JsonUtils.getBoolean(a, "uvlock", false);
    }

    public ModelRotation parseRotation(JsonObject a) {
        JsonObject jsonObject = a;
        int a2 = JsonUtils.getInt(jsonObject, "x", 0);
        int a3 = JsonUtils.getInt(jsonObject, "y", 0);
        ModelRotation a4 = ModelRotation.getModelRotation(a2, a3);
        if (a4 == null) {
            throw new JsonParseException(new StringBuilder().insert(0, "Invalid BlockModelRotation x: ").append(a2).append(", y: ").append(a3).toString());
        }
        return a4;
    }

    public String parseModel(JsonObject a) {
        return JsonUtils.getString(a, "model");
    }

    public ModelBlockDefinition$Variant deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        ModelBlockDefinition$Variant$Deserializer a4;
        JsonObject a5 = a.getAsJsonObject();
        ModelBlockDefinition$Variant$Deserializer modelBlockDefinition$Variant$Deserializer = a4;
        String a6 = modelBlockDefinition$Variant$Deserializer.parseModel(a5);
        ModelRotation a7 = modelBlockDefinition$Variant$Deserializer.parseRotation(a5);
        boolean a8 = modelBlockDefinition$Variant$Deserializer.parseUvLock(a5);
        int a9 = modelBlockDefinition$Variant$Deserializer.parseWeight(a5);
        return new ModelBlockDefinition$Variant(a4.makeModelLocation(a6), a7, a8, a9);
    }

    public ModelBlockDefinition$Variant$Deserializer() {
        ModelBlockDefinition$Variant$Deserializer a;
    }

    public int parseWeight(JsonObject a) {
        return JsonUtils.getInt(a, "weight", 1);
    }

    private ResourceLocation makeModelLocation(String a) {
        ResourceLocation a2 = new ResourceLocation(a);
        a2 = new ResourceLocation(a2.toString(), new StringBuilder().insert(0, "block/").append(a2.getResourceDomain()).toString());
        return a2;
    }
}

