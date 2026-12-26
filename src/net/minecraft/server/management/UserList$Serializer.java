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
package net.minecraft.server.management;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.client.audio.SoundHandler$1;
import net.minecraft.server.management.UserList;
import net.minecraft.server.management.UserListEntry;

public class UserList$Serializer
implements JsonDeserializer,
JsonSerializer {
    public final UserList field_152752_a;

    private UserList$Serializer(UserList a) {
        UserList$Serializer a2;
        a2.field_152752_a = a;
    }

    public JsonElement serialize(UserListEntry a, Type a2, JsonSerializationContext a3) {
        JsonObject a4;
        JsonObject jsonObject = a4 = new JsonObject();
        a.onSerialization(jsonObject);
        return jsonObject;
    }

    public UserListEntry deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        if (a.isJsonObject()) {
            UserList$Serializer a4;
            JsonObject a5 = a.getAsJsonObject();
            return a4.field_152752_a.createEntry(a5);
        }
        return null;
    }

    public UserList$Serializer(UserList a, SoundHandler$1 a2) {
        a3(a);
        UserList$Serializer a3;
    }
}

