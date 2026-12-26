/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 */
package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Lists;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variant;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variants;
import net.minecraft.util.JsonUtils;

public class ModelBlockDefinition$Deserializer
implements JsonDeserializer {
    public ModelBlockDefinition$Variants parseVariants(JsonDeserializationContext a, Map.Entry a2) {
        String a3 = (String)a2.getKey();
        ArrayList a4 = Lists.newArrayList();
        JsonElement a5 = (JsonElement)a2.getValue();
        if (a5.isJsonArray()) {
            Iterator iterator;
            Iterator iterator2 = iterator = a5.getAsJsonArray().iterator();
            while (iterator2.hasNext()) {
                JsonElement a6 = (JsonElement)iterator.next();
                a4.add((ModelBlockDefinition$Variant)a.deserialize(a6, ModelBlockDefinition$Variant.class));
                iterator2 = iterator;
            }
        } else {
            a4.add((ModelBlockDefinition$Variant)a.deserialize(a5, ModelBlockDefinition$Variant.class));
        }
        return new ModelBlockDefinition$Variants(a3, a4);
    }

    public ModelBlockDefinition deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        ModelBlockDefinition$Deserializer a4;
        JsonObject a5 = a.getAsJsonObject();
        List a6 = a4.parseVariantsList(a3, a5);
        return new ModelBlockDefinition((Collection)a6);
    }

    public ModelBlockDefinition$Deserializer() {
        ModelBlockDefinition$Deserializer a;
    }

    /*
     * WARNING - void declaration
     */
    public List parseVariantsList(JsonDeserializationContext a, JsonObject a2) {
        Iterator iterator;
        JsonObject a3 = JsonUtils.getJsonObject(a2, "variants");
        ArrayList a4 = Lists.newArrayList();
        Iterator iterator2 = iterator = a3.entrySet().iterator();
        while (iterator2.hasNext()) {
            void a5;
            ModelBlockDefinition$Deserializer a6;
            Map.Entry entry = (Map.Entry)iterator.next();
            iterator2 = iterator;
            a4.add(a6.parseVariants(a, (Map.Entry)a5));
        }
        return a4;
    }
}

