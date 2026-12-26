/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.MessageToByteEncoder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 */
package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class MessageSerializer
extends MessageToByteEncoder {
    private static final Marker RECEIVED_PACKET_MARKER;
    private final EnumPacketDirection direction;
    private static final Logger logger;

    public void encode(ChannelHandlerContext a, Packet a2, ByteBuf a3) throws IOException, Exception {
        MessageSerializer a4;
        Integer a5 = ((EnumConnectionState)((Object)a.channel().attr(NetworkManager.attrKeyConnectionState).get())).getPacketId(a4.direction, a2);
        if (logger.isDebugEnabled()) {
            Object[] objectArray = new Object[3];
            objectArray[0] = a.channel().attr(NetworkManager.attrKeyConnectionState).get();
            objectArray[1] = a5;
            objectArray[2] = a2.getClass().getName();
            logger.debug(RECEIVED_PACKET_MARKER, "OUT: [{}:{}] {}", objectArray);
        }
        if (a5 == null) {
            throw new IOException("Can't serialize unregistered packet");
        }
        PacketBuffer a6 = new PacketBuffer(a3);
        a6.writeVarIntToBuffer(a5);
        try {
            a2.readPacketData(a6);
            return;
        }
        catch (Throwable a7) {
            logger.error((Object)a7);
            return;
        }
    }

    static {
        logger = LogManager.getLogger();
        RECEIVED_PACKET_MARKER = MarkerManager.getMarker((String)"PACKET_SENT", (Marker)NetworkManager.logMarkerPackets);
    }

    public MessageSerializer(EnumPacketDirection enumPacketDirection) {
        MessageSerializer a;
        a.direction = enumPacketDirection;
    }
}

