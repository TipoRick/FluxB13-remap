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
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.server.management;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mojang.authlib.GameProfile;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.util.Date;
import java.util.UUID;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.server.management.PlayerProfileCache$2;
import net.minecraft.server.management.PlayerProfileCache$ProfileEntry;

public class PlayerProfileCache$Serializer
implements JsonDeserializer,
JsonSerializer {
    public final PlayerProfileCache field_152677_a;

    private PlayerProfileCache$Serializer(PlayerProfileCache a) {
        PlayerProfileCache$Serializer a2;
        a2.field_152677_a = a;
    }

    /*
     * WARNING - void declaration
     */
    public JsonElement serialize(PlayerProfileCache$ProfileEntry a, Type a2, JsonSerializationContext a3) {
        void a4;
        JsonObject jsonObject = new JsonObject();
        void v0 = a4;
        v0.addProperty("name", a.getGameProfile().getName());
        UUID a5 = a.getGameProfile().getId();
        v0.addProperty("uuid", a5 == null ? "" : a5.toString());
        void v1 = a4;
        v1.addProperty("expiresOn", PlayerProfileCache.dateFormat.format(a.getExpirationDate()));
        return v1;
    }

    public PlayerProfileCache$ProfileEntry deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        if (a.isJsonObject()) {
            JsonObject jsonObject = a.getAsJsonObject();
            JsonElement a4 = jsonObject.get("name");
            JsonElement a5 = jsonObject.get("uuid");
            JsonElement a6 = jsonObject.get("expiresOn");
            if (a4 != null && a5 != null) {
                String string;
                Date a7;
                String a8;
                String a9;
                block8: {
                    a9 = a5.getAsString();
                    a8 = a4.getAsString();
                    a7 = null;
                    if (a6 != null) {
                        try {
                            a7 = PlayerProfileCache.dateFormat.parse(a6.getAsString());
                            string = a8;
                            break block8;
                        }
                        catch (ParseException a10) {
                            a7 = null;
                        }
                    }
                    string = a8;
                }
                if (string != null && a9 != null) {
                    PlayerProfileCache$Serializer a11;
                    UUID a12;
                    try {
                        a12 = UUID.fromString(a9);
                    }
                    catch (Throwable a13) {
                        return null;
                    }
                    PlayerProfileCache playerProfileCache = a11.field_152677_a;
                    playerProfileCache.getClass();
                    PlayerProfileCache$ProfileEntry a14 = new PlayerProfileCache$ProfileEntry(playerProfileCache, new GameProfile(a12, a8), a7, null);
                    return a14;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public PlayerProfileCache$Serializer(PlayerProfileCache a, PlayerProfileCache$2 a2) {
        a3(a);
        PlayerProfileCache$Serializer a3;
    }
}

