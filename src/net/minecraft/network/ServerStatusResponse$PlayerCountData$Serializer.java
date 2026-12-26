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
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.network;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mojang.authlib.GameProfile;
import java.lang.reflect.Type;
import java.util.UUID;
import net.minecraft.network.ServerStatusResponse$PlayerCountData;
import net.minecraft.util.JsonUtils;

public class ServerStatusResponse$PlayerCountData$Serializer
implements JsonDeserializer,
JsonSerializer {
    public ServerStatusResponse$PlayerCountData$Serializer() {
        ServerStatusResponse$PlayerCountData$Serializer a;
    }

    /*
     * WARNING - void declaration
     */
    public JsonElement serialize(ServerStatusResponse$PlayerCountData a, Type a2, JsonSerializationContext a3) {
        void a4;
        JsonObject jsonObject = new JsonObject();
        void v0 = a4;
        v0.addProperty("max", (Number)a.getOnlinePlayerCount());
        ServerStatusResponse$PlayerCountData serverStatusResponse$PlayerCountData = a;
        v0.addProperty("online", (Number)serverStatusResponse$PlayerCountData.getMaxPlayers());
        if (serverStatusResponse$PlayerCountData.getPlayers() != null && a.getPlayers().length > 0) {
            int a5;
            JsonArray a6 = new JsonArray();
            int n = a5 = 0;
            while (n < a.getPlayers().length) {
                JsonObject a7 = new JsonObject();
                UUID a8 = a.getPlayers()[a5].getId();
                a7.addProperty("id", a8 == null ? "" : a8.toString());
                JsonObject jsonObject2 = a7;
                GameProfile gameProfile = a.getPlayers()[a5];
                jsonObject2.addProperty("name", gameProfile.getName());
                a6.add((JsonElement)jsonObject2);
                n = ++a5;
            }
            a4.add("sample", (JsonElement)a6);
        }
        return a4;
    }

    public ServerStatusResponse$PlayerCountData deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        JsonArray a4;
        JsonObject a5 = JsonUtils.getJsonObject(a, "players");
        ServerStatusResponse$PlayerCountData a6 = new ServerStatusResponse$PlayerCountData(JsonUtils.getInt(a5, "max"), JsonUtils.getInt(a5, "online"));
        if (JsonUtils.isString(a5, "sample") && (a4 = JsonUtils.getJsonArray(a5, "sample")).size() > 0) {
            int a7;
            GameProfile[] a8 = new GameProfile[a4.size()];
            int n = a7 = 0;
            while (n < a8.length) {
                JsonObject a9 = JsonUtils.getJsonObject(a4.get(a7), new StringBuilder().insert(0, "player[").append(a7).append("]").toString());
                String a10 = JsonUtils.getString(a9, "id");
                a8[a7++] = new GameProfile(UUID.fromString(a10), JsonUtils.getString(a9, "name"));
                n = a7;
            }
            a6.setPlayers(a8);
        }
        return a6;
    }
}

