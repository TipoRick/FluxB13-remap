/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.network;

import net.minecraft.network.NetworkManager;
import net.minecraft.network.status.INetHandlerStatusServer;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.network.status.server.S00PacketServerInfo;
import net.minecraft.network.status.server.S01PacketPong;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class NetHandlerStatusServer
implements INetHandlerStatusServer {
    private final MinecraftServer server;
    private final NetworkManager networkManager;
    private static final IChatComponent field_183007_a = new ChatComponentText("Status request has been handled.");
    private boolean field_183008_d;

    @Override
    public void onDisconnect(IChatComponent a) {
    }

    @Override
    public void processPing(C01PacketPing a) {
        NetHandlerStatusServer a2;
        NetHandlerStatusServer netHandlerStatusServer = a2;
        netHandlerStatusServer.networkManager.sendPacket(new S01PacketPong(a.getClientTime()));
        netHandlerStatusServer.networkManager.closeChannel(field_183007_a);
    }

    /*
     * WARNING - void declaration
     */
    public NetHandlerStatusServer(MinecraftServer minecraftServer, NetworkManager networkManager) {
        void a;
        NetHandlerStatusServer a2;
        NetHandlerStatusServer netHandlerStatusServer = a2;
        netHandlerStatusServer.server = a;
        netHandlerStatusServer.networkManager = networkManager;
    }

    @Override
    public void processServerQuery(C00PacketServerQuery a) {
        NetHandlerStatusServer a2;
        if (a2.field_183008_d) {
            a2.networkManager.closeChannel(field_183007_a);
            return;
        }
        a2.field_183008_d = true;
        a2.networkManager.sendPacket(new S00PacketServerInfo(a2.server.aG()));
    }
}

