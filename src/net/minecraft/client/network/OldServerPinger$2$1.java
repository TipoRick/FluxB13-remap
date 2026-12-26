/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Iterables
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.SimpleChannelInboundHandler
 *  io.netty.util.concurrent.GenericFutureListener
 */
package net.minecraft.client.network;

import com.google.common.base.Charsets;
import com.google.common.collect.Iterables;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.util.concurrent.GenericFutureListener;
import net.minecraft.client.network.OldServerPinger;
import net.minecraft.client.network.OldServerPinger$2;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;

public class OldServerPinger$2$1
extends SimpleChannelInboundHandler {
    public final OldServerPinger$2 field_147220_a;

    public void channelRead0(ChannelHandlerContext a, ByteBuf a2) throws Exception {
        if (a2.readUnsignedByte() == 255) {
            ByteBuf byteBuf = a2;
            String a3 = new String(byteBuf.readBytes(byteBuf.readShort() * 2).array(), Charsets.UTF_16BE);
            String[] a4 = (String[])Iterables.toArray((Iterable)OldServerPinger.access$200().split((CharSequence)a3), String.class);
            if ("\u00a71".equals(a4[0])) {
                OldServerPinger$2$1 a5;
                int a6 = MathHelper.parseIntWithDefault(a4[1], 0);
                String a7 = a4[2];
                String a8 = a4[3];
                int a9 = MathHelper.parseIntWithDefault(a4[4], -1);
                int a10 = MathHelper.parseIntWithDefault(a4[5], -1);
                OldServerPinger$2$1 oldServerPinger$2$1 = a5;
                oldServerPinger$2$1.field_147220_a.field_147216_b.version = -1;
                oldServerPinger$2$1.field_147220_a.field_147216_b.serverName = a7;
                oldServerPinger$2$1.field_147220_a.field_147216_b.populationInfo = a8;
                oldServerPinger$2$1.field_147220_a.field_147216_b.serverMOTD = (Object)((Object)EnumChatFormatting.GOLD) + "" + a9 + "" + (Object)((Object)EnumChatFormatting.RESET) + "/" + (Object)((Object)EnumChatFormatting.GOLD) + a10;
            }
        }
        a.close();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void channelActive(ChannelHandlerContext a) throws Exception {
        OldServerPinger$2$1 a2;
        super.channelActive(a);
        ByteBuf a3 = Unpooled.buffer();
        try {
            char a4;
            int n;
            ByteBuf byteBuf = a3;
            byteBuf.writeByte(254);
            a3.writeByte(1);
            a3.writeByte(250);
            char[] a5 = "MC|PingHost".toCharArray();
            byteBuf.writeShort(a5.length);
            char[] cArray = a5;
            int n2 = cArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                char c = cArray[n];
                a4 = c;
                a3.writeChar((int)c);
                n3 = ++n;
            }
            ByteBuf byteBuf2 = a3;
            byteBuf2.writeShort(7 + 2 * a2.field_147220_a.field_147218_a.getIP().length());
            a3.writeByte(127);
            a5 = a2.field_147220_a.field_147218_a.getIP().toCharArray();
            byteBuf2.writeShort(a5.length);
            cArray = a5;
            n2 = cArray.length;
            int n4 = n = 0;
            while (n4 < n2) {
                char c = cArray[n];
                a4 = c;
                a3.writeChar((int)c);
                n4 = ++n;
            }
            a3.writeInt(a2.field_147220_a.field_147218_a.getPort());
            a.channel().writeAndFlush((Object)a3).addListener((GenericFutureListener)ChannelFutureListener.CLOSE_ON_FAILURE);
            return;
        }
        finally {
            a3.release();
        }
    }

    public void exceptionCaught(ChannelHandlerContext a, Throwable a2) throws Exception {
        a.close();
    }

    public OldServerPinger$2$1(OldServerPinger$2 a) {
        OldServerPinger$2$1 a2;
        a2.field_147220_a = a;
    }
}

