/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.server.management.UserListEntry;

public class UserListWhitelistEntry
extends UserListEntry {
    public UserListWhitelistEntry(GameProfile a) {
        super(a);
        UserListWhitelistEntry a2;
    }

    private static GameProfile gameProfileFromJsonObject(JsonObject a) {
        if (a.has("uuid") && a.has("name")) {
            UUID a2;
            String a3 = a.get("uuid").getAsString();
            try {
                a2 = UUID.fromString(a3);
            }
            catch (Throwable a4) {
                return null;
            }
            return new GameProfile(a2, a.get("name").getAsString());
        }
        return null;
    }

    public UserListWhitelistEntry(JsonObject a) {
        UserListWhitelistEntry a2;
        if (a2.getValue() != null) {
            a.addProperty("uuid", ((GameProfile)a2.getValue()).getId() == null ? "" : ((GameProfile)a2.getValue()).getId().toString());
            a.addProperty("name", ((GameProfile)a2.getValue()).getName());
            super.onSerialization(a);
        }
    }

    @Override
    public void onSerialization(JsonObject a) {
        UserListWhitelistEntry a2;
        a2(UserListWhitelistEntry.gameProfileFromJsonObject(a), a);
    }
}

