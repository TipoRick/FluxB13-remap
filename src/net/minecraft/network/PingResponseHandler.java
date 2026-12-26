/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelInboundHandlerAdapter
 *  io.netty.util.concurrent.GenericFutureListener
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.network;

import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetSocketAddress;
import net.minecraft.network.NetworkSystem;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PingResponseHandler
extends ChannelInboundHandlerAdapter {
    private static final Logger logger = LogManager.getLogger();
    private NetworkSystem networkSystem;

    public PingResponseHandler(NetworkSystem networkSystem) {
        PingResponseHandler a;
        a.networkSystem = networkSystem;
    }

    private void writeAndFlush(ChannelHandlerContext a, ByteBuf a2) {
        a.pipeline().firstContext().writeAndFlush((Object)a2).addListener((GenericFutureListener)ChannelFutureListener.CLOSE);
    }

    private ByteBuf getStringBuffer(String a) {
        int n;
        ByteBuf a2 = Unpooled.buffer();
        a2.writeByte(255);
        char[] a3 = a.toCharArray();
        a2.writeShort(a3.length);
        char[] cArray = a3;
        int n2 = cArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            a2.writeChar((int)cArray[n++]);
            n3 = n;
        }
        return a2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void channelRead(ChannelHandlerContext a, Object a2) throws Exception {
        ByteBuf a3 = (ByteBuf)a2;
        a3.markReaderIndex();
        boolean bl = true;
        try {
            boolean a4;
            block18: {
                ByteBuf byteBuf;
                block17: {
                    PingResponseHandler a5;
                    if (a3.readUnsignedByte() != 254) break block18;
                    InetSocketAddress a6 = (InetSocketAddress)a.channel().remoteAddress();
                    MinecraftServer a7 = a5.networkSystem.getServer();
                    switch (a3.readableBytes()) {
                        void a8;
                        case 0: {
                            void a9;
                            Object[] objectArray = new Object[2];
                            objectArray[0] = a6.getAddress();
                            objectArray[1] = a6.getPort();
                            logger.debug("Ping: (<1.3.x) from {}:{}", objectArray);
                            Object[] objectArray2 = new Object[3];
                            objectArray2[0] = a7.U();
                            objectArray2[1] = a7.aK();
                            objectArray2[2] = a7.J();
                            String string = String.format("%s\u00a7%d\u00a7%d", objectArray2);
                            byteBuf = a3;
                            PingResponseHandler pingResponseHandler = a5;
                            pingResponseHandler.writeAndFlush(a, pingResponseHandler.getStringBuffer((String)a9));
                            break block17;
                        }
                        case 1: {
                            if (a3.readUnsignedByte() != 1) {
                                return;
                            }
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[0] = a6.getAddress();
                        objectArray[1] = a6.getPort();
                        logger.debug("Ping: (1.4-1.5.x) from {}:{}", objectArray);
                        Object[] objectArray3 = new Object[5];
                        objectArray3[0] = 127;
                        objectArray3[1] = a7.getServerModName();
                        objectArray3[2] = a7.U();
                        objectArray3[3] = a7.aK();
                        objectArray3[4] = a7.J();
                        String string = String.format("\u00a71\u0000%d\u0000%s\u0000%s\u0000%d\u0000%d", objectArray3);
                        byteBuf = a3;
                        PingResponseHandler pingResponseHandler = a5;
                        pingResponseHandler.writeAndFlush(a, pingResponseHandler.getStringBuffer((String)a8));
                        break block17;
                        default: {
                            boolean a10 = a3.readUnsignedByte() == 1;
                            a10 &= a3.readUnsignedByte() == 250;
                            ByteBuf byteBuf2 = a3;
                            a10 &= "MC|PingHost".equals(new String(byteBuf2.readBytes(byteBuf2.readShort() * 2).array(), Charsets.UTF_16BE));
                            int a11 = a3.readUnsignedShort();
                            a10 &= a3.readUnsignedByte() >= 73;
                            ByteBuf byteBuf3 = a3;
                            a10 &= 3 + byteBuf3.readBytes(byteBuf3.readShort() * 2).array().length + 4 == a11;
                            a10 &= a3.readInt() <= 65535;
                            if (a10 &= a3.readableBytes() == 0) break;
                            return;
                        }
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a6.getAddress();
                    objectArray[1] = a6.getPort();
                    logger.debug("Ping: (1.6) from {}:{}", objectArray);
                    Object[] objectArray4 = new Object[5];
                    objectArray4[0] = 127;
                    objectArray4[1] = a7.getServerModName();
                    objectArray4[2] = a7.U();
                    objectArray4[3] = a7.aK();
                    objectArray4[4] = a7.J();
                    String a12 = String.format("\u00a71\u0000%d\u0000%s\u0000%s\u0000%d\u0000%d", objectArray4);
                    ByteBuf a13 = a5.getStringBuffer(a12);
                    try {
                        a5.writeAndFlush(a, a13);
                        byteBuf = a3;
                    }
                    finally {
                        a13.release();
                    }
                }
                byteBuf.release();
                return;
            }
            if (!a4) return;
        }
        catch (RuntimeException a14) {
            return;
        }
        catch (Throwable throwable) {
            throw throwable;
        }
        a3.resetReaderIndex();
        a.channel().pipeline().remove("legacy_query");
        a.fireChannelRead(a2);
        return;
    }
}

