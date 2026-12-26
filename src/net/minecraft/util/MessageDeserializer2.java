/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  io.netty.handler.codec.CorruptedFrameException
 */
package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import java.util.List;
import net.minecraft.network.PacketBuffer;

public class MessageDeserializer2
extends ByteToMessageDecoder {
    public MessageDeserializer2() {
        MessageDeserializer2 a;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public void decode(ChannelHandlerContext a, ByteBuf a2, List a3) throws Exception {
        void a4;
        a2.markReaderIndex();
        byte[] a5 = new byte[3];
        boolean bl = false;
        void v0 = a4;
        while (v0 < a5.length) {
            if (!a2.isReadable()) {
                a2.resetReaderIndex();
                return;
            }
            void v1 = a4++;
            a5[v1] = a2.readByte();
            if (a5[v1] >= 0) {
                PacketBuffer a6 = new PacketBuffer(Unpooled.wrappedBuffer((byte[])a5));
                try {
                    int a7 = a6.readVarIntFromBuffer();
                    if (a2.readableBytes() >= a7) {
                        a3.add(a2.readBytes(a7));
                        return;
                    }
                    a2.resetReaderIndex();
                    return;
                }
                finally {
                    a6.release();
                }
            }
            v0 = a4;
        }
        throw new CorruptedFrameException("length wider than 21-bit");
    }
}

