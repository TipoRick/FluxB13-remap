/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.StringUtils;

public class ModelBlock$Deserializer
implements JsonDeserializer {
    public ModelBlock$Deserializer() {
        ModelBlock$Deserializer a;
    }

    public List getModelElements(JsonDeserializationContext a, JsonObject a2) {
        ArrayList a3 = Lists.newArrayList();
        if (a2.has("elements")) {
            Iterator iterator;
            Iterator iterator2 = iterator = JsonUtils.getJsonArray(a2, "elements").iterator();
            while (iterator2.hasNext()) {
                JsonElement a4 = (JsonElement)iterator.next();
                a3.add((BlockPart)a.deserialize(a4, BlockPart.class));
                iterator2 = iterator;
            }
        }
        return a3;
    }

    private Map getTextures(JsonObject a) {
        HashMap a2 = Maps.newHashMap();
        if (a.has("textures")) {
            Iterator iterator;
            Iterator iterator2 = iterator = a.getAsJsonObject("textures").entrySet().iterator();
            while (iterator2.hasNext()) {
                Map.Entry a3 = (Map.Entry)iterator.next();
                a2.put(a3.getKey(), ((JsonElement)a3.getValue()).getAsString());
                iterator2 = iterator;
            }
        }
        return a2;
    }

    public boolean getAmbientOcclusionEnabled(JsonObject a) {
        return JsonUtils.getBoolean(a, "ambientocclusion", true);
    }

    private String getParent(JsonObject a) {
        return JsonUtils.getString(a, "parent", "");
    }

    /*
     * WARNING - void declaration
     */
    public ModelBlock deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        void a4;
        ModelBlock$Deserializer a5;
        JsonObject a6 = a.getAsJsonObject();
        ModelBlock$Deserializer modelBlock$Deserializer = a5;
        List a7 = modelBlock$Deserializer.getModelElements(a3, a6);
        String string = modelBlock$Deserializer.getParent(a6);
        boolean a8 = StringUtils.isEmpty((CharSequence)a4);
        boolean a9 = a7.isEmpty();
        if (a9 && a8) {
            throw new JsonParseException("BlockModel requires either elements or parent, found neither");
        }
        if (!a8 && !a9) {
            throw new JsonParseException("BlockModel requires either elements or parent, found both");
        }
        ModelBlock$Deserializer modelBlock$Deserializer2 = a5;
        Map a10 = modelBlock$Deserializer2.getTextures(a6);
        boolean a11 = modelBlock$Deserializer2.getAmbientOcclusionEnabled(a6);
        ItemCameraTransforms a12 = ItemCameraTransforms.DEFAULT;
        if (a6.has("display")) {
            JsonObject a13 = JsonUtils.getJsonObject(a6, "display");
            a12 = (ItemCameraTransforms)a3.deserialize((JsonElement)a13, ItemCameraTransforms.class);
        }
        if (a9) {
            return new ModelBlock(new ResourceLocation((String)a4), a10, a11, true, a12);
        }
        return new ModelBlock(a7, a10, a11, true, a12);
    }
}

