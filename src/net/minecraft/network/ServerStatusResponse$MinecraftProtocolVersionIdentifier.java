/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

public class ServerStatusResponse$MinecraftProtocolVersionIdentifier {
    private final int protocol;
    private final String name;

    public int getProtocol() {
        ServerStatusResponse$MinecraftProtocolVersionIdentifier a;
        return a.protocol;
    }

    /*
     * WARNING - void declaration
     */
    public ServerStatusResponse$MinecraftProtocolVersionIdentifier(String string, int n) {
        void a;
        ServerStatusResponse$MinecraftProtocolVersionIdentifier a2;
        ServerStatusResponse$MinecraftProtocolVersionIdentifier serverStatusResponse$MinecraftProtocolVersionIdentifier = a2;
        serverStatusResponse$MinecraftProtocolVersionIdentifier.name = a;
        serverStatusResponse$MinecraftProtocolVersionIdentifier.protocol = n;
    }

    public String getName() {
        ServerStatusResponse$MinecraftProtocolVersionIdentifier a;
        return a.name;
    }
}

