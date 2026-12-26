/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.network;

import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.INetHandlerHandshakeServer;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.NetHandlerLoginServer;
import net.minecraft.server.network.NetHandlerStatusServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.gen.structure.StructureComponent$1;

public class NetHandlerHandshakeTCP
implements INetHandlerHandshakeServer {
    private final NetworkManager networkManager;
    private final MinecraftServer server;

    @Override
    public void processHandshake(C00Handshake a) {
        switch (StructureComponent$1.field_176100_a[a.getRequestedState().ordinal()]) {
            case 1: {
                NetHandlerHandshakeTCP a2;
                while (false) {
                }
                a2.networkManager.setConnectionState(EnumConnectionState.LOGIN);
                if (a.getProtocolVersion() > 47) {
                    ChatComponentText a3 = new ChatComponentText("Outdated server! I'm still on 1.8.8");
                    NetHandlerHandshakeTCP netHandlerHandshakeTCP = a2;
                    netHandlerHandshakeTCP.networkManager.sendPacket(new S00PacketDisconnect(a3));
                    netHandlerHandshakeTCP.networkManager.closeChannel(a3);
                    return;
                }
                if (a.getProtocolVersion() < 47) {
                    ChatComponentText a4 = new ChatComponentText("Outdated client! Please use 1.8.8");
                    NetHandlerHandshakeTCP netHandlerHandshakeTCP = a2;
                    netHandlerHandshakeTCP.networkManager.sendPacket(new S00PacketDisconnect(a4));
                    netHandlerHandshakeTCP.networkManager.closeChannel(a4);
                    return;
                }
                NetHandlerHandshakeTCP netHandlerHandshakeTCP = a2;
                a2.networkManager.setNetHandler(new NetHandlerLoginServer(netHandlerHandshakeTCP.server, netHandlerHandshakeTCP.networkManager));
                return;
            }
            case 2: {
                NetHandlerHandshakeTCP a2;
                NetHandlerHandshakeTCP netHandlerHandshakeTCP = a2;
                netHandlerHandshakeTCP.networkManager.setConnectionState(EnumConnectionState.PLAY);
                NetHandlerHandshakeTCP netHandlerHandshakeTCP2 = a2;
                netHandlerHandshakeTCP.networkManager.setNetHandler(new NetHandlerStatusServer(netHandlerHandshakeTCP2.server, netHandlerHandshakeTCP2.networkManager));
                return;
            }
        }
        throw new UnsupportedOperationException(new StringBuilder().insert(0, "Invalid intention ").append((Object)a.getRequestedState()).toString());
    }

    @Override
    public void onDisconnect(IChatComponent a) {
    }

    /*
     * WARNING - void declaration
     */
    public NetHandlerHandshakeTCP(MinecraftServer minecraftServer, NetworkManager networkManager) {
        void a;
        NetHandlerHandshakeTCP a2;
        NetHandlerHandshakeTCP netHandlerHandshakeTCP = a2;
        netHandlerHandshakeTCP.server = a;
        netHandlerHandshakeTCP.networkManager = networkManager;
    }
}

