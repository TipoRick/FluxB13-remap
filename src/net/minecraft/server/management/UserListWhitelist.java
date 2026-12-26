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
import java.io.File;
import java.util.Iterator;
import net.minecraft.server.management.UserList;
import net.minecraft.server.management.UserListEntry;
import net.minecraft.server.management.UserListWhitelistEntry;

public class UserListWhitelist
extends UserList {
    public GameProfile getBannedProfile(String a) {
        UserListWhitelist a2;
        for (UserListWhitelistEntry a3 : a2.getValues().values()) {
            if (!a.equalsIgnoreCase(((GameProfile)a3.getValue()).getName())) continue;
            return (GameProfile)a3.getValue();
        }
        return null;
    }

    @Override
    public UserListEntry createEntry(JsonObject a) {
        UserListWhitelistEntry userListWhitelistEntry;
        userListWhitelistEntry.onSerialization(a);
        return userListWhitelistEntry;
    }

    public String getObjectKey(GameProfile a) {
        return a.getId().toString();
    }

    @Override
    public String[] getKeys() {
        Iterator iterator;
        UserListWhitelist a;
        String[] a2 = new String[a.getValues().size()];
        int a3 = 0;
        Iterator iterator2 = iterator = a.getValues().values().iterator();
        while (iterator2.hasNext()) {
            UserListWhitelistEntry a4 = (UserListWhitelistEntry)iterator.next();
            a2[a3++] = ((GameProfile)a4.getValue()).getName();
            iterator2 = iterator;
        }
        return a2;
    }

    public UserListWhitelist(File a) {
        super(a);
        UserListWhitelist a2;
    }
}

