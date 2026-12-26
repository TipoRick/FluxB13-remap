/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.MessageToMessageDecoder
 */
package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import net.minecraft.network.NettyEncryptionTranslator;

public class NettyEncryptingDecoder
extends MessageToMessageDecoder {
    private final NettyEncryptionTranslator decryptionCodec;

    public void decode(ChannelHandlerContext a, ByteBuf a2, List a3) throws ShortBufferException, Exception {
        NettyEncryptingDecoder a4;
        a3.add(a4.decryptionCodec.decipher(a, a2));
    }

    /*
     * WARNING - void declaration
     */
    public NettyEncryptingDecoder(Cipher cipher) {
        void a;
        NettyEncryptingDecoder a2;
        NettyEncryptingDecoder nettyEncryptingDecoder = a2;
        nettyEncryptingDecoder.decryptionCodec = new NettyEncryptionTranslator((Cipher)a);
    }
}

