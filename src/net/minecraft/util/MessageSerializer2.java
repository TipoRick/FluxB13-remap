/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.MessageToByteEncoder
 */
package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import net.minecraft.network.PacketBuffer;

public class MessageSerializer2
extends MessageToByteEncoder {
    public void encode(ChannelHandlerContext a, ByteBuf a2, ByteBuf a3) throws Exception {
        int a4 = a2.readableBytes();
        int a5 = PacketBuffer.getInt(a4);
        if (a5 > 3) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "unable to fit ").append(a4).append(" into ").append(3).toString());
        }
        PacketBuffer a6 = new PacketBuffer(a3);
        a6.ensureWritable(a5 + a4);
        ByteBuf byteBuf = a2;
        PacketBuffer packetBuffer = a6;
        packetBuffer.writeVarIntToBuffer(a4);
        packetBuffer.writeBytes(byteBuf, byteBuf.readerIndex(), a4);
    }

    public MessageSerializer2() {
        MessageSerializer2 a;
    }
}

