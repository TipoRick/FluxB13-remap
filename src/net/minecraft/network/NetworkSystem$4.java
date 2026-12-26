/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelException
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelInitializer
 *  io.netty.channel.ChannelOption
 *  io.netty.handler.timeout.ReadTimeoutHandler
 */
package net.minecraft.network;

import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.NetworkSystem;
import net.minecraft.network.PingResponseHandler;
import net.minecraft.server.network.NetHandlerHandshakeTCP;
import net.minecraft.util.MessageDeserializer;
import net.minecraft.util.MessageDeserializer2;
import net.minecraft.util.MessageSerializer;
import net.minecraft.util.MessageSerializer2;

public class NetworkSystem$4
extends ChannelInitializer {
    public final NetworkSystem field_151283_c;

    public NetworkSystem$4(NetworkSystem a) {
        NetworkSystem$4 a2;
        a2.field_151283_c = a;
    }

    public void initChannel(Channel a) throws Exception {
        NetworkSystem$4 a2;
        Channel channel;
        try {
            a.config().setOption(ChannelOption.TCP_NODELAY, (Object)true);
            channel = a;
        }
        catch (ChannelException channelException) {
            channel = a;
        }
        channel.pipeline().addLast("timeout", (ChannelHandler)new ReadTimeoutHandler(30)).addLast("legacy_query", (ChannelHandler)new PingResponseHandler(a2.field_151283_c)).addLast("splitter", (ChannelHandler)new MessageDeserializer2()).addLast("decoder", (ChannelHandler)new MessageDeserializer(EnumPacketDirection.SERVERBOUND)).addLast("prepender", (ChannelHandler)new MessageSerializer2()).addLast("encoder", (ChannelHandler)new MessageSerializer(EnumPacketDirection.CLIENTBOUND));
        NetworkManager a3 = new NetworkManager(EnumPacketDirection.SERVERBOUND);
        NetworkSystem.access$000(a2.field_151283_c).add(a3);
        a.pipeline().addLast("packet_handler", (ChannelHandler)a3);
        a3.setNetHandler(new NetHandlerHandshakeTCP(NetworkSystem.access$100(a2.field_151283_c), a3));
    }
}

