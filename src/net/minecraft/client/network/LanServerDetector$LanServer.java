/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.network;

import net.minecraft.client.Minecraft;

public class LanServerDetector$LanServer {
    private String lanServerMotd;
    private String lanServerIpPort;
    private long timeLastSeen;

    public String getServerMotd() {
        LanServerDetector$LanServer a;
        return a.lanServerMotd;
    }

    public String getServerIpPort() {
        LanServerDetector$LanServer a;
        return a.lanServerIpPort;
    }

    public void updateLastSeen() {
        a.timeLastSeen = Minecraft.getSystemTime();
    }

    /*
     * WARNING - void declaration
     */
    public LanServerDetector$LanServer(String string, String string2) {
        void a;
        LanServerDetector$LanServer a2;
        LanServerDetector$LanServer lanServerDetector$LanServer = a2;
        lanServerDetector$LanServer.lanServerIpPort = a;
        lanServerDetector$LanServer.lanServerMotd = string2;
        lanServerDetector$LanServer.timeLastSeen = Minecraft.getSystemTime();
    }
}

