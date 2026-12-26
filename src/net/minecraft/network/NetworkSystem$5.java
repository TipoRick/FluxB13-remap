/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelInitializer
 */
package net.minecraft.network;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import net.minecraft.client.network.NetHandlerHandshakeMemory;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.NetworkSystem;

public class NetworkSystem$5
extends ChannelInitializer {
    public final NetworkSystem field_180230_b;

    /*
     * WARNING - void declaration
     */
    public void initChannel(Channel a) throws Exception {
        NetworkSystem$5 a2;
        void a3;
        NetworkManager networkManager = new NetworkManager(EnumPacketDirection.SERVERBOUND);
        a3.setNetHandler(new NetHandlerHandshakeMemory(NetworkSystem.access$100(a2.field_180230_b), (NetworkManager)a3));
        NetworkSystem.access$000(a2.field_180230_b).add(a3);
        a.pipeline().addLast("packet_handler", (ChannelHandler)a3);
    }

    public NetworkSystem$5(NetworkSystem a) {
        NetworkSystem$5 a2;
        a2.field_180230_b = a;
    }
}

