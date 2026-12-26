/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 */
package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

public class NettyEncryptionTranslator {
    private byte[] field_150505_b;
    private final Cipher cipher;
    private byte[] field_150506_c;

    /*
     * WARNING - void declaration
     */
    private byte[] func_150502_a(ByteBuf byteBuf) {
        NettyEncryptionTranslator a;
        void a2;
        int a3 = a2.readableBytes();
        if (this.field_150505_b.length < a3) {
            a.field_150505_b = new byte[a3];
        }
        a2.readBytes(a.field_150505_b, 0, a3);
        return a.field_150505_b;
    }

    public static String method3226(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 3 << 1;
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void cipher(ByteBuf a, ByteBuf a2) throws ShortBufferException {
        NettyEncryptionTranslator a3;
        int a4 = a.readableBytes();
        NettyEncryptionTranslator nettyEncryptionTranslator = a3;
        byte[] a5 = nettyEncryptionTranslator.func_150502_a(a);
        int a6 = nettyEncryptionTranslator.cipher.getOutputSize(a4);
        if (nettyEncryptionTranslator.field_150506_c.length < a6) {
            a3.field_150506_c = new byte[a6];
        }
        a2.writeBytes(a3.field_150506_c, 0, a3.cipher.update(a5, 0, a4, a3.field_150506_c));
    }

    public NettyEncryptionTranslator(Cipher cipher) {
        NettyEncryptionTranslator a;
        NettyEncryptionTranslator nettyEncryptionTranslator = a;
        a.field_150505_b = new byte[0];
        nettyEncryptionTranslator.field_150506_c = new byte[0];
        nettyEncryptionTranslator.cipher = cipher;
    }

    /*
     * WARNING - void declaration
     */
    public ByteBuf decipher(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws ShortBufferException {
        NettyEncryptionTranslator a;
        void a2;
        void a3;
        int a4 = a3.readableBytes();
        byte[] a5 = this.func_150502_a((ByteBuf)a3);
        ByteBuf a6 = a2.alloc().heapBuffer(a.cipher.getOutputSize(a4));
        a6.writerIndex(a.cipher.update(a5, 0, a4, a6.array(), a6.arrayOffset()));
        return a6;
    }
}

