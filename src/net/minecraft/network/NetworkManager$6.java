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
import net.minecraft.network.NetworkManager;

public final class NetworkManager$6
extends ChannelInitializer {
    public final NetworkManager field_181135_a;

    public void initChannel(Channel a) throws Exception {
        NetworkManager$6 a2;
        a.pipeline().addLast("packet_handler", (ChannelHandler)a2.field_181135_a);
    }

    public NetworkManager$6(NetworkManager networkManager) {
        NetworkManager$6 a;
        a.field_181135_a = networkManager;
    }
}

