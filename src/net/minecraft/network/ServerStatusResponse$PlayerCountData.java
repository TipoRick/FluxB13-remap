/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.network;

import com.mojang.authlib.GameProfile;

public class ServerStatusResponse$PlayerCountData {
    private final int maxPlayers;
    private final int onlinePlayerCount;
    private GameProfile[] players;

    public int getMaxPlayers() {
        ServerStatusResponse$PlayerCountData a;
        return a.maxPlayers;
    }

    public int getOnlinePlayerCount() {
        ServerStatusResponse$PlayerCountData a;
        return a.onlinePlayerCount;
    }

    public void setPlayers(GameProfile[] a) {
        a.players = a;
    }

    /*
     * WARNING - void declaration
     */
    public ServerStatusResponse$PlayerCountData(int n, int n2) {
        void a;
        ServerStatusResponse$PlayerCountData a2;
        ServerStatusResponse$PlayerCountData serverStatusResponse$PlayerCountData = a2;
        serverStatusResponse$PlayerCountData.onlinePlayerCount = a;
        serverStatusResponse$PlayerCountData.maxPlayers = n2;
    }

    public GameProfile[] getPlayers() {
        ServerStatusResponse$PlayerCountData a;
        return a.players;
    }
}

