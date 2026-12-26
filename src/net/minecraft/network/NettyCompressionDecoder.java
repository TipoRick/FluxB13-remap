/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  io.netty.handler.codec.DecoderException
 */
package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import net.minecraft.network.PacketBuffer;

public class NettyCompressionDecoder
extends ByteToMessageDecoder {
    private final Inflater inflater;
    private int treshold;

    public void decode(ChannelHandlerContext a, ByteBuf a2, List a3) throws DataFormatException, Exception {
        if (a2.readableBytes() != 0) {
            NettyCompressionDecoder a4;
            PacketBuffer a5 = new PacketBuffer(a2);
            int a6 = a5.readVarIntFromBuffer();
            if (a6 == 0) {
                PacketBuffer packetBuffer = a5;
                a3.add(packetBuffer.readBytes(packetBuffer.readableBytes()));
                return;
            }
            if (a6 < a4.treshold) {
                throw new DecoderException(new StringBuilder().insert(0, "Badly compressed packet - size of ").append(a6).append(" is below server threshold of ").append(a4.treshold).toString());
            }
            if (a6 > 0x200000) {
                throw new DecoderException(new StringBuilder().insert(0, "Badly compressed packet - size of ").append(a6).append(" is larger than protocol maximum of ").append(0x200000).toString());
            }
            PacketBuffer packetBuffer = a5;
            byte[] a7 = new byte[packetBuffer.readableBytes()];
            packetBuffer.readBytes(a7);
            NettyCompressionDecoder nettyCompressionDecoder = a4;
            nettyCompressionDecoder.inflater.setInput(a7);
            byte[] a8 = new byte[a6];
            nettyCompressionDecoder.inflater.inflate(a8);
            a3.add(Unpooled.wrappedBuffer((byte[])a8));
            a4.inflater.reset();
        }
    }

    public NettyCompressionDecoder(int a) {
        a.treshold = a;
    }

    public void setCompressionTreshold(int n) {
        NettyCompressionDecoder a;
        a();
        a.treshold = n;
        NettyCompressionDecoder nettyCompressionDecoder = a;
        a.inflater = new Inflater();
    }
}

