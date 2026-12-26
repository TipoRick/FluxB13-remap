/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.MessageToByteEncoder
 */
package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.util.zip.Deflater;
import net.minecraft.network.PacketBuffer;

public class NettyCompressionEncoder
extends MessageToByteEncoder {
    private int treshold;
    private final Deflater deflater;
    private final byte[] buffer;

    public NettyCompressionEncoder(int n) {
        NettyCompressionEncoder a;
        NettyCompressionEncoder nettyCompressionEncoder = a;
        nettyCompressionEncoder.buffer = new byte[8192];
        nettyCompressionEncoder.treshold = n;
        NettyCompressionEncoder nettyCompressionEncoder2 = a;
        nettyCompressionEncoder.deflater = new Deflater();
    }

    /*
     * WARNING - void declaration
     */
    public void encode(ChannelHandlerContext a, ByteBuf a2, ByteBuf a3) throws Exception {
        void a4;
        NettyCompressionEncoder a5;
        int a6 = a2.readableBytes();
        PacketBuffer a7 = new PacketBuffer(a3);
        if (a6 < a5.treshold) {
            PacketBuffer packetBuffer = a7;
            packetBuffer.writeVarIntToBuffer(0);
            packetBuffer.writeBytes(a2);
            return;
        }
        byte[] byArray = new byte[a6];
        void v1 = a4;
        a2.readBytes((byte[])v1);
        a7.writeVarIntToBuffer(((void)v1).length);
        NettyCompressionEncoder nettyCompressionEncoder = a5;
        NettyCompressionEncoder nettyCompressionEncoder2 = nettyCompressionEncoder;
        nettyCompressionEncoder.deflater.setInput((byte[])a4, 0, a6);
        nettyCompressionEncoder.deflater.finish();
        while (!nettyCompressionEncoder2.deflater.finished()) {
            NettyCompressionEncoder nettyCompressionEncoder3 = a5;
            int a8 = nettyCompressionEncoder3.deflater.deflate(nettyCompressionEncoder3.buffer);
            a7.writeBytes(a5.buffer, 0, a8);
            nettyCompressionEncoder2 = a5;
        }
        a5.deflater.reset();
    }

    public void setCompressionTreshold(int a) {
        a.treshold = a;
    }
}

