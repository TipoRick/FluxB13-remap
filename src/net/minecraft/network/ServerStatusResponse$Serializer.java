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
import net.minecraft.network.ServerStatusResponse;
import net.minecraft.network.ServerStatusResponse$MinecraftProtocolVersionIdentifier;
import net.minecraft.network.ServerStatusResponse$PlayerCountData;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.JsonUtils;

public class ServerStatusResponse$Serializer
implements JsonDeserializer,
JsonSerializer {
    public ServerStatusResponse$Serializer() {
        ServerStatusResponse$Serializer a;
    }

    public JsonElement serialize(ServerStatusResponse a, Type a2, JsonSerializationContext a3) {
        JsonObject a4 = new JsonObject();
        if (a.getServerDescription() != null) {
            a4.add("description", a3.serialize((Object)a.getServerDescription()));
        }
        if (a.getPlayerCountData() != null) {
            a4.add("players", a3.serialize((Object)a.getPlayerCountData()));
        }
        if (a.getProtocolVersionInfo() != null) {
            a4.add("version", a3.serialize((Object)a.getProtocolVersionInfo()));
        }
        if (a.getFavicon() != null) {
            a4.addProperty("favicon", a.getFavicon());
        }
        return a4;
    }

    public ServerStatusResponse deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        JsonObject a4 = JsonUtils.getJsonObject(a, "status");
        ServerStatusResponse a5 = new ServerStatusResponse();
        if (a4.has("description")) {
            a5.setServerDescription((IChatComponent)a3.deserialize(a4.get("description"), IChatComponent.class));
        }
        if (a4.has("players")) {
            a5.setPlayerCountData((ServerStatusResponse$PlayerCountData)a3.deserialize(a4.get("players"), ServerStatusResponse$PlayerCountData.class));
        }
        if (a4.has("version")) {
            a5.setProtocolVersionInfo((ServerStatusResponse$MinecraftProtocolVersionIdentifier)a3.deserialize(a4.get("version"), ServerStatusResponse$MinecraftProtocolVersionIdentifier.class));
        }
        if (a4.has("favicon")) {
            a5.setFavicon(JsonUtils.getString(a4, "favicon"));
        }
        return a5;
    }
}

