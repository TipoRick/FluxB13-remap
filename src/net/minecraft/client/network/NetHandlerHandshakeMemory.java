/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.network;

import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.INetHandlerHandshakeServer;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.NetHandlerLoginServer;
import net.minecraft.util.IChatComponent;

public class NetHandlerHandshakeMemory
implements INetHandlerHandshakeServer {
    private final MinecraftServer mcServer;
    private final NetworkManager networkManager;

    /*
     * WARNING - void declaration
     */
    public NetHandlerHandshakeMemory(MinecraftServer minecraftServer, NetworkManager networkManager) {
        void a;
        NetHandlerHandshakeMemory a2;
        NetHandlerHandshakeMemory netHandlerHandshakeMemory = a2;
        netHandlerHandshakeMemory.mcServer = a;
        netHandlerHandshakeMemory.networkManager = networkManager;
    }

    @Override
    public void processHandshake(C00Handshake a) {
        NetHandlerHandshakeMemory a2;
        NetHandlerHandshakeMemory netHandlerHandshakeMemory = a2;
        netHandlerHandshakeMemory.networkManager.setConnectionState(a.getRequestedState());
        NetHandlerHandshakeMemory netHandlerHandshakeMemory2 = a2;
        netHandlerHandshakeMemory.networkManager.setNetHandler(new NetHandlerLoginServer(netHandlerHandshakeMemory2.mcServer, netHandlerHandshakeMemory2.networkManager));
    }

    @Override
    public void onDisconnect(IChatComponent a) {
    }
}

