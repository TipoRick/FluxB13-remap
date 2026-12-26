/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 */
package net.minecraft.client.resources.data;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.client.resources.data.BaseMetadataSectionSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.JsonUtils;

public class PackMetadataSectionSerializer
extends BaseMetadataSectionSerializer
implements JsonSerializer {
    @Override
    public String getSectionName() {
        return "pack";
    }

    /*
     * WARNING - void declaration
     */
    public JsonElement serialize(PackMetadataSection a, Type a2, JsonSerializationContext a3) {
        void a4;
        JsonObject jsonObject = new JsonObject();
        void v0 = a4;
        v0.addProperty("pack_format", (Number)a.getPackFormat());
        v0.add("description", a3.serialize((Object)a.getPackDescription()));
        return v0;
    }

    public PackMetadataSectionSerializer() {
        PackMetadataSectionSerializer a;
    }

    public PackMetadataSection deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        JsonObject a4 = a.getAsJsonObject();
        IChatComponent a5 = (IChatComponent)a3.deserialize(a4.get("description"), IChatComponent.class);
        if (a5 == null) {
            throw new JsonParseException("Invalid/missing description!");
        }
        int a6 = JsonUtils.getInt(a4, "pack_format");
        return new PackMetadataSection(a5, a6);
    }
}

