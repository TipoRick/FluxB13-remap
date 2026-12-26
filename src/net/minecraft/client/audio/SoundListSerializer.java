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
 *  org.apache.commons.lang3.Validate
 */
package net.minecraft.client.audio;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundList;
import net.minecraft.client.audio.SoundList$SoundEntry;
import net.minecraft.client.audio.SoundList$SoundEntry$Type;
import net.minecraft.util.JsonUtils;
import org.apache.commons.lang3.Validate;

public class SoundListSerializer
implements JsonDeserializer {
    public SoundListSerializer() {
        SoundListSerializer a;
    }

    /*
     * WARNING - void declaration
     */
    public SoundList deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        void a4;
        JsonObject a5 = JsonUtils.getJsonObject(a, "entry");
        SoundList soundList = new SoundList();
        void v0 = a4;
        v0.setReplaceExisting(JsonUtils.getBoolean(a5, "replace", false));
        SoundCategory a6 = SoundCategory.getCategory(JsonUtils.getString(a5, "category", SoundCategory.MASTER.getCategoryName()));
        v0.setSoundCategory(a6);
        Validate.notNull((Object)((Object)a6), (String)"Invalid category", (Object[])new Object[0]);
        if (a5.has("sounds")) {
            int a7;
            JsonArray a8 = JsonUtils.getJsonArray(a5, "sounds");
            int n = a7 = 0;
            while (n < a8.size()) {
                void v2;
                JsonElement a9 = a8.get(a7);
                SoundList$SoundEntry a10 = new SoundList$SoundEntry();
                if (JsonUtils.isString(a9)) {
                    v2 = a4;
                    a10.setSoundEntryName(JsonUtils.getString(a9, "sound"));
                } else {
                    void a11;
                    JsonObject jsonObject = JsonUtils.getJsonObject(a9, "sound");
                    void v3 = a11;
                    a10.setSoundEntryName(JsonUtils.getString((JsonObject)v3, "name"));
                    if (v3.has("type")) {
                        SoundList$SoundEntry$Type a12 = SoundList$SoundEntry$Type.getType(JsonUtils.getString((JsonObject)a11, "type"));
                        Validate.notNull((Object)((Object)a12), (String)"Invalid type", (Object[])new Object[0]);
                        a10.setSoundEntryType(a12);
                    }
                    if (a11.has("volume")) {
                        float f;
                        float a13 = JsonUtils.getFloat((JsonObject)a11, "volume");
                        Validate.isTrue((f > 0.0f ? 1 : 0) != 0, (String)"Invalid volume", (Object[])new Object[0]);
                        a10.setSoundEntryVolume(a13);
                    }
                    if (a11.has("pitch")) {
                        float f;
                        float a14 = JsonUtils.getFloat((JsonObject)a11, "pitch");
                        Validate.isTrue((f > 0.0f ? 1 : 0) != 0, (String)"Invalid pitch", (Object[])new Object[0]);
                        a10.setSoundEntryPitch(a14);
                    }
                    if (a11.has("weight")) {
                        int a15 = JsonUtils.getInt((JsonObject)a11, "weight");
                        Validate.isTrue((a15 > 0 ? 1 : 0) != 0, (String)"Invalid weight", (Object[])new Object[0]);
                        a10.setSoundEntryWeight(a15);
                    }
                    if (a11.has("stream")) {
                        a10.setStreaming(JsonUtils.isBoolean((JsonObject)a11, "stream"));
                    }
                    v2 = a4;
                }
                v2.getSoundList().add(a10);
                n = ++a7;
            }
        }
        return a4;
    }
}

