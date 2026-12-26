/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelFuture
 *  io.netty.channel.ChannelFutureListener
 */
package net.minecraft.server.network;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.server.network.NetHandlerLoginServer;

public class NetHandlerLoginServer$1
implements ChannelFutureListener {
    public final NetHandlerLoginServer field_151292_a;

    public NetHandlerLoginServer$1(NetHandlerLoginServer a) {
        NetHandlerLoginServer$1 a2;
        a2.field_151292_a = a;
    }

    public void operationComplete(ChannelFuture a) throws Exception {
        NetHandlerLoginServer$1 a2;
        a2.field_151292_a.networkManager.setCompressionTreshold(NetHandlerLoginServer.access$000(a2.field_151292_a).p());
    }
}

