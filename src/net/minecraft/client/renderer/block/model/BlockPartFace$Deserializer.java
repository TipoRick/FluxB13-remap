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
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.JsonUtils;

public class BlockPartFace$Deserializer
implements JsonDeserializer {
    private EnumFacing parseCullFace(JsonObject a) {
        return EnumFacing.byName(JsonUtils.getString(a, "cullface", ""));
    }

    public BlockPartFace deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        BlockPartFace$Deserializer a4;
        JsonObject a5 = a.getAsJsonObject();
        BlockPartFace$Deserializer blockPartFace$Deserializer = a4;
        EnumFacing a6 = blockPartFace$Deserializer.parseCullFace(a5);
        int a7 = blockPartFace$Deserializer.parseTintIndex(a5);
        String a8 = blockPartFace$Deserializer.parseTexture(a5);
        BlockFaceUV a9 = (BlockFaceUV)a3.deserialize((JsonElement)a5, BlockFaceUV.class);
        return new BlockPartFace(a6, a7, a8, a9);
    }

    public int parseTintIndex(JsonObject a) {
        return JsonUtils.getInt(a, "tintindex", -1);
    }

    private String parseTexture(JsonObject a) {
        return JsonUtils.getString(a, "texture");
    }

    public BlockPartFace$Deserializer() {
        BlockPartFace$Deserializer a;
    }
}

