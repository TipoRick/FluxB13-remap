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
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;

public class ItemCameraTransforms$Deserializer
implements JsonDeserializer {
    public ItemCameraTransforms deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        ItemCameraTransforms$Deserializer a4;
        JsonObject a5 = a.getAsJsonObject();
        ItemCameraTransforms$Deserializer itemCameraTransforms$Deserializer = a4;
        ItemTransformVec3f a6 = itemCameraTransforms$Deserializer.func_181683_a(a3, a5, "thirdperson");
        ItemTransformVec3f a7 = itemCameraTransforms$Deserializer.func_181683_a(a3, a5, "firstperson");
        ItemTransformVec3f a8 = itemCameraTransforms$Deserializer.func_181683_a(a3, a5, "head");
        ItemTransformVec3f a9 = itemCameraTransforms$Deserializer.func_181683_a(a3, a5, "gui");
        ItemTransformVec3f a10 = itemCameraTransforms$Deserializer.func_181683_a(a3, a5, "ground");
        ItemTransformVec3f a11 = itemCameraTransforms$Deserializer.func_181683_a(a3, a5, "fixed");
        return new ItemCameraTransforms(a6, a7, a8, a9, a10, a11);
    }

    private ItemTransformVec3f func_181683_a(JsonDeserializationContext a, JsonObject a2, String a3) {
        if (a2.has(a3)) {
            return (ItemTransformVec3f)a.deserialize(a2.get(a3), ItemTransformVec3f.class);
        }
        return ItemTransformVec3f.DEFAULT;
    }

    public ItemCameraTransforms$Deserializer() {
        ItemCameraTransforms$Deserializer a;
    }
}

