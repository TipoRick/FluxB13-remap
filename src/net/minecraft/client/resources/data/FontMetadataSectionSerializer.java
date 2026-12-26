/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  org.apache.commons.lang3.Validate
 */
package net.minecraft.client.resources.data;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.client.resources.data.BaseMetadataSectionSerializer;
import net.minecraft.client.resources.data.FontMetadataSection;
import net.minecraft.util.JsonUtils;
import org.apache.commons.lang3.Validate;

public class FontMetadataSectionSerializer
extends BaseMetadataSectionSerializer {
    public FontMetadataSection deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        JsonObject a4 = a.getAsJsonObject();
        float[] a5 = new float[256];
        float[] a6 = new float[256];
        float[] a7 = new float[256];
        float a8 = 1.0f;
        float a9 = 0.0f;
        float a10 = 0.0f;
        if (a4.has("characters")) {
            int a11;
            if (!a4.get("characters").isJsonObject()) {
                throw new JsonParseException(new StringBuilder().insert(0, "Invalid font->characters: expected object, was ").append(a4.get("characters")).toString());
            }
            JsonObject a12 = a4.getAsJsonObject("characters");
            if (a12.has("default")) {
                if (!a12.get("default").isJsonObject()) {
                    throw new JsonParseException(new StringBuilder().insert(0, "Invalid font->characters->default: expected object, was ").append(a12.get("default")).toString());
                }
                JsonObject a13 = a12.getAsJsonObject("default");
                a8 = JsonUtils.getFloat(a13, "width", a8);
                Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)a8, (String)"Invalid default width");
                a9 = JsonUtils.getFloat(a13, "spacing", a9);
                Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)a9, (String)"Invalid default spacing");
                a10 = JsonUtils.getFloat(a13, "left", a9);
                Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)a10, (String)"Invalid default left");
            }
            int n = a11 = 0;
            while (true) {
                if (n >= 256) break;
                JsonElement a14 = a12.get(Integer.toString(a11));
                float a15 = a8;
                float a16 = a9;
                float a17 = a10;
                if (a14 != null) {
                    JsonObject jsonObject = JsonUtils.getJsonObject(a14, "characters[" + a11 + "]");
                    a15 = JsonUtils.getFloat(jsonObject, "width", a8);
                    Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)a15, (String)"Invalid width");
                    a16 = JsonUtils.getFloat(jsonObject, "spacing", a9);
                    Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)a16, (String)"Invalid spacing");
                    a17 = JsonUtils.getFloat(jsonObject, "left", a10);
                    Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)a17, (String)"Invalid left");
                }
                a5[a11] = a15;
                int n2 = a11++;
                a6[n2] = a16;
                a7[n2] = a17;
                n = a11;
            }
        }
        return new FontMetadataSection(a5, a7, a6);
    }

    @Override
    public String getSectionName() {
        return "font";
    }

    public FontMetadataSectionSerializer() {
        FontMetadataSectionSerializer a;
    }
}

