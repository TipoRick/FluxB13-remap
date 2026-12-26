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
import net.minecraft.server.management.UserListOpsEntry;

public class UserListOps
extends UserList {
    public GameProfile getGameProfileFromName(String a) {
        UserListOps a2;
        for (UserListOpsEntry a3 : a2.getValues().values()) {
            if (!a.equalsIgnoreCase(((GameProfile)a3.getValue()).getName())) continue;
            return (GameProfile)a3.getValue();
        }
        return null;
    }

    @Override
    public UserListEntry createEntry(JsonObject a) {
        return new UserListOpsEntry(a);
    }

    public UserListOps(File a) {
        super(a);
        UserListOps a2;
    }

    public String getObjectKey(GameProfile a) {
        return a.getId().toString();
    }

    @Override
    public String[] getKeys() {
        Iterator iterator;
        UserListOps a;
        String[] a2 = new String[a.getValues().size()];
        int a3 = 0;
        Iterator iterator2 = iterator = a.getValues().values().iterator();
        while (iterator2.hasNext()) {
            UserListOpsEntry a4 = (UserListOpsEntry)iterator.next();
            a2[a3++] = ((GameProfile)a4.getValue()).getName();
            iterator2 = iterator;
        }
        return a2;
    }

    public boolean func_183026_b(GameProfile a) {
        UserListOps a2;
        UserListOpsEntry a3 = (UserListOpsEntry)a2.getEntry(a);
        if (a3 != null) {
            return a3.func_183024_b();
        }
        return false;
    }
}

