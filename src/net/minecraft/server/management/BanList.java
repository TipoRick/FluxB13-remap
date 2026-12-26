/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.minecraft.server.management;

import com.google.gson.JsonObject;
import java.io.File;
import java.net.SocketAddress;
import net.minecraft.server.management.IPBanEntry;
import net.minecraft.server.management.UserList;
import net.minecraft.server.management.UserListEntry;

public class BanList
extends UserList {
    public IPBanEntry getBanEntry(SocketAddress a) {
        BanList a2;
        BanList banList = a2;
        return (IPBanEntry)banList.getEntry(banList.addressToString(a));
    }

    public BanList(File a) {
        super(a);
        BanList a2;
    }

    private String addressToString(SocketAddress a) {
        String a2 = a.toString();
        if (a2.contains("/")) {
            String string = a2;
            a2 = string.substring(string.indexOf(47) + 1);
        }
        if (a2.contains(":")) {
            String string = a2;
            a2 = string.substring(0, string.indexOf(58));
        }
        return a2;
    }

    public boolean isBanned(SocketAddress a) {
        BanList a2;
        BanList banList = a2;
        return banList.hasEntry(banList.addressToString(a));
    }

    @Override
    public UserListEntry createEntry(JsonObject a) {
        IPBanEntry iPBanEntry;
        iPBanEntry.onSerialization(a);
        return iPBanEntry;
    }
}

