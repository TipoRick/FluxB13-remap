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
import java.util.Date;
import java.util.UUID;
import net.minecraft.server.management.BanEntry;

public class UserListBansEntry
extends BanEntry {
    public UserListBansEntry(GameProfile a, Date a2, String a3, Date a4, String a5) {
        UserListBansEntry a6;
        Date date = a4;
        super(a, date, a3, date, a5);
    }

    public UserListBansEntry(JsonObject a) {
        UserListBansEntry a2;
        if (a2.getValue() != null) {
            a.addProperty("uuid", ((GameProfile)a2.getValue()).getId() == null ? "" : ((GameProfile)a2.getValue()).getId().toString());
            a.addProperty("name", ((GameProfile)a2.getValue()).getName());
            super.onSerialization(a);
        }
    }

    private static GameProfile toGameProfile(JsonObject a) {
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

    public UserListBansEntry(GameProfile a) {
        a2(a, (Date)null, (String)null, (Date)null, (String)null);
        UserListBansEntry a2;
    }

    @Override
    public void onSerialization(JsonObject a) {
        UserListBansEntry a2;
        a2(UserListBansEntry.toGameProfile(a), a);
    }
}

