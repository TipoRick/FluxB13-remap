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

public class UserListOpsEntry
extends UserListEntry {
    private final int field_152645_a;
    private final boolean field_183025_b;

    /*
     * WARNING - void declaration
     */
    public UserListOpsEntry(GameProfile gameProfile, int n, boolean bl) {
        void a;
        void a2;
        UserListOpsEntry a3;
        UserListOpsEntry userListOpsEntry = a3;
        super(a2);
        userListOpsEntry.field_152645_a = a;
        userListOpsEntry.field_183025_b = bl;
    }

    /*
     * WARNING - void declaration
     */
    public UserListOpsEntry(JsonObject jsonObject) {
        super(UserListOpsEntry.func_152643_b((JsonObject)a), (JsonObject)a);
        void a;
        UserListOpsEntry a2;
        a2.field_152645_a = jsonObject.has("level") ? a.get("level").getAsInt() : 0;
        a2.field_183025_b = a.has("bypassesPlayerLimit") && a.get("bypassesPlayerLimit").getAsBoolean();
    }

    public int getPermissionLevel() {
        UserListOpsEntry a;
        return a.field_152645_a;
    }

    @Override
    public void onSerialization(JsonObject a) {
        UserListOpsEntry a2;
        if (a2.getValue() != null) {
            a.addProperty("uuid", ((GameProfile)a2.getValue()).getId() == null ? "" : ((GameProfile)a2.getValue()).getId().toString());
            a.addProperty("name", ((GameProfile)a2.getValue()).getName());
            JsonObject jsonObject = a;
            super.onSerialization(jsonObject);
            jsonObject.addProperty("level", (Number)a2.field_152645_a);
            jsonObject.addProperty("bypassesPlayerLimit", Boolean.valueOf(a2.field_183025_b));
        }
    }

    private static GameProfile func_152643_b(JsonObject a) {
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

    public boolean func_183024_b() {
        UserListOpsEntry a;
        return a.field_183025_b;
    }
}

