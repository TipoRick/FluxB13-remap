/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 */
package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.MovementInput;

public class BlockFaceUV$Deserializer
implements JsonDeserializer {
    public int parseRotation(JsonObject a) {
        int a2 = JsonUtils.getInt(a, MovementInput.method163("\u0013i\u0015g\u0015o\u000eh"), 0);
        if (a2 >= 0) {
            if (a2 % 90 == 0) {
                if (a2 / 90 <= 3) {
                    return a2;
                }
            }
        }
        throw new JsonParseException(new StringBuilder().insert(0, "Invalid rotation ").append(a2).append(MovementInput.method163("&\u0007i\u0014h\u0005*Ai\u000fj\u0018&Q)X6N7Y6N4V6Ag\rj\u000eq\u0004b")).toString());
    }

    public BlockFaceUV$Deserializer() {
        BlockFaceUV$Deserializer a;
    }

    private float[] parseUV(JsonObject a) {
        int a2;
        if (!a.has("uv")) {
            return null;
        }
        JsonArray a3 = JsonUtils.getJsonArray(a, MovementInput.method163("\u0014p"));
        if (a3.size() != 4) {
            throw new JsonParseException(new StringBuilder().insert(0, "Expected 4 uv values, found: ").append(a3.size()).toString());
        }
        float[] a4 = new float[4];
        int n = a2 = 0;
        while (n < a4.length) {
            int n2 = a2;
            float f = JsonUtils.getFloat(a3.get(a2), new StringBuilder().insert(0, MovementInput.method163("s\u0017]")).append(n2).append("]").toString());
            a4[n2] = f;
            n = ++a2;
        }
        return a4;
    }

    public BlockFaceUV deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        BlockFaceUV$Deserializer a4;
        JsonObject a5 = a.getAsJsonObject();
        BlockFaceUV$Deserializer blockFaceUV$Deserializer = a4;
        float[] a6 = blockFaceUV$Deserializer.parseUV(a5);
        int a7 = blockFaceUV$Deserializer.parseRotation(a5);
        return new BlockFaceUV(a6, a7);
    }
}

