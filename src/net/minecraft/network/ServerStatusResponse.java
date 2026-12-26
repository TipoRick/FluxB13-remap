/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

import net.minecraft.network.ServerStatusResponse$MinecraftProtocolVersionIdentifier;
import net.minecraft.network.ServerStatusResponse$PlayerCountData;
import net.minecraft.util.IChatComponent;

public class ServerStatusResponse {
    private ServerStatusResponse$MinecraftProtocolVersionIdentifier protocolVersion;
    private ServerStatusResponse$PlayerCountData playerCount;
    private String favicon;
    private IChatComponent serverMotd;

    public void setServerDescription(IChatComponent a) {
        a.serverMotd = a;
    }

    public IChatComponent getServerDescription() {
        ServerStatusResponse a;
        return a.serverMotd;
    }

    public void setFavicon(String a) {
        a.favicon = a;
    }

    public String getFavicon() {
        ServerStatusResponse a;
        return a.favicon;
    }

    public ServerStatusResponse$PlayerCountData getPlayerCountData() {
        ServerStatusResponse a;
        return a.playerCount;
    }

    public void setProtocolVersionInfo(ServerStatusResponse$MinecraftProtocolVersionIdentifier a) {
        a.protocolVersion = a;
    }

    public static String method2853(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int cfr_ignored_0 = 4 << 4 ^ 3;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (3 << 2 ^ 3);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void setPlayerCountData(ServerStatusResponse$PlayerCountData a) {
        a.playerCount = a;
    }

    public ServerStatusResponse$MinecraftProtocolVersionIdentifier getProtocolVersionInfo() {
        ServerStatusResponse a;
        return a.protocolVersion;
    }

    public ServerStatusResponse() {
        ServerStatusResponse a;
    }
}

