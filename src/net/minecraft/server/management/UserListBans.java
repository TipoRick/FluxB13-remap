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
import net.minecraft.server.management.UserListBansEntry;
import net.minecraft.server.management.UserListEntry;

public class UserListBans
extends UserList {
    public String getObjectKey(GameProfile a) {
        return a.getId().toString();
    }

    public UserListBans(File a) {
        super(a);
        UserListBans a2;
    }

    public boolean isBanned(GameProfile a) {
        UserListBans a2;
        return a2.hasEntry(a);
    }

    @Override
    public String[] getKeys() {
        Iterator iterator;
        UserListBans a;
        String[] a2 = new String[a.getValues().size()];
        int a3 = 0;
        Iterator iterator2 = iterator = a.getValues().values().iterator();
        while (iterator2.hasNext()) {
            UserListBansEntry a4 = (UserListBansEntry)iterator.next();
            a2[a3++] = ((GameProfile)a4.getValue()).getName();
            iterator2 = iterator;
        }
        return a2;
    }

    public GameProfile isUsernameBanned(String a) {
        UserListBans a2;
        for (UserListBansEntry a3 : a2.getValues().values()) {
            if (!a.equalsIgnoreCase(((GameProfile)a3.getValue()).getName())) continue;
            return (GameProfile)a3.getValue();
        }
        return null;
    }

    @Override
    public UserListEntry createEntry(JsonObject a) {
        UserListBansEntry userListBansEntry;
        userListBansEntry.onSerialization(a);
        return userListBansEntry;
    }
}

