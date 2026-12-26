/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 */
package net.minecraft.network;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.network.ServerStatusResponse$MinecraftProtocolVersionIdentifier;
import net.minecraft.util.JsonUtils;

public class ServerStatusResponse$MinecraftProtocolVersionIdentifier$Serializer
implements JsonDeserializer,
JsonSerializer {
    /*
     * WARNING - void declaration
     */
    public JsonElement serialize(ServerStatusResponse$MinecraftProtocolVersionIdentifier a, Type a2, JsonSerializationContext a3) {
        void a4;
        JsonObject jsonObject = new JsonObject();
        void v0 = a4;
        v0.addProperty("name", a.getName());
        v0.addProperty("protocol", (Number)a.getProtocol());
        return v0;
    }

    public ServerStatusResponse$MinecraftProtocolVersionIdentifier$Serializer() {
        ServerStatusResponse$MinecraftProtocolVersionIdentifier$Serializer a;
    }

    public ServerStatusResponse$MinecraftProtocolVersionIdentifier deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        JsonObject a4 = JsonUtils.getJsonObject(a, "version");
        return new ServerStatusResponse$MinecraftProtocolVersionIdentifier(JsonUtils.getString(a4, "name"), JsonUtils.getInt(a4, "protocol"));
    }
}

