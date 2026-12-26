/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelException
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelInitializer
 *  io.netty.channel.ChannelOption
 */
package net.minecraft.client.network;

import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import net.minecraft.client.multiplayer.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.OldServerPinger;
import net.minecraft.client.network.OldServerPinger$2$1;

public class OldServerPinger$2
extends ChannelInitializer {
    public final ServerData field_147216_b;
    public final OldServerPinger field_147217_c;
    public final ServerAddress field_147218_a;

    public void initChannel(Channel a) throws Exception {
        OldServerPinger$2 a2;
        Channel channel;
        try {
            a.config().setOption(ChannelOption.TCP_NODELAY, (Object)true);
            channel = a;
        }
        catch (ChannelException channelException) {
            channel = a;
        }
        ChannelHandler[] channelHandlerArray = new ChannelHandler[1];
        channelHandlerArray[0] = new OldServerPinger$2$1(a2);
        channel.pipeline().addLast(channelHandlerArray);
    }

    /*
     * WARNING - void declaration
     */
    public OldServerPinger$2(OldServerPinger oldServerPinger, ServerAddress serverAddress, ServerData serverData) {
        OldServerPinger$2 a;
        void a2;
        a.field_147217_c = a2;
        a.field_147218_a = serverAddress;
        a.field_147216_b = serverData;
    }
}

