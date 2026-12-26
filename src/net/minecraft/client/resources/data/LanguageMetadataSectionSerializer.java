/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 */
package net.minecraft.client.resources.data;

import com.google.common.collect.Sets;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Map;
import net.minecraft.client.resources.Language;
import net.minecraft.client.resources.data.BaseMetadataSectionSerializer;
import net.minecraft.util.JsonUtils;
import today.flux.misc.Class2557;

public class LanguageMetadataSectionSerializer
extends BaseMetadataSectionSerializer {
    @Override
    public String getSectionName() {
        return "language";
    }

    public Class2557 method1895(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        JsonObject a4 = a.getAsJsonObject();
        HashSet a5 = Sets.newHashSet();
        for (Map.Entry a6 : a4.entrySet()) {
            String a7 = (String)a6.getKey();
            JsonObject jsonObject = JsonUtils.getJsonObject((JsonElement)a6.getValue(), "language");
            String a8 = JsonUtils.getString(jsonObject, "region");
            String a9 = JsonUtils.getString(jsonObject, "name");
            boolean a10 = JsonUtils.getBoolean(jsonObject, "bidirectional", false);
            if (a8.isEmpty()) {
                throw new JsonParseException(new StringBuilder().insert(0, "Invalid language->'").append(a7).append("'->region: empty value").toString());
            }
            if (a9.isEmpty()) {
                throw new JsonParseException(new StringBuilder().insert(0, "Invalid language->'").append(a7).append("'->name: empty value").toString());
            }
            if (a5.add(new Language(a7, a8, a9, a10))) continue;
            throw new JsonParseException(new StringBuilder().insert(0, "Duplicate language->'").append(a7).append("' defined").toString());
        }
        return new Class2557(a5);
    }

    public LanguageMetadataSectionSerializer() {
        LanguageMetadataSectionSerializer a;
    }
}

