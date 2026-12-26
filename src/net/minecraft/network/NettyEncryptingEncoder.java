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
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import net.minecraft.network.NettyEncryptionTranslator;

public class NettyEncryptingEncoder
extends MessageToByteEncoder {
    private final NettyEncryptionTranslator encryptionCodec;

    /*
     * WARNING - void declaration
     */
    public NettyEncryptingEncoder(Cipher cipher) {
        void a;
        NettyEncryptingEncoder a2;
        NettyEncryptingEncoder nettyEncryptingEncoder = a2;
        nettyEncryptingEncoder.encryptionCodec = new NettyEncryptionTranslator((Cipher)a);
    }

    public void encode(ChannelHandlerContext a, ByteBuf a2, ByteBuf a3) throws ShortBufferException, Exception {
        NettyEncryptingEncoder a4;
        a4.encryptionCodec.cipher(a2, a3);
    }
}

