/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 */
package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.io.IOException;
import java.util.List;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class MessageDeserializer
extends ByteToMessageDecoder {
    private static final Logger logger = LogManager.getLogger();
    private static final Marker RECEIVED_PACKET_MARKER = MarkerManager.getMarker((String)"PACKET_RECEIVED", (Marker)NetworkManager.logMarkerPackets);
    private final EnumPacketDirection direction;

    public MessageDeserializer(EnumPacketDirection enumPacketDirection) {
        MessageDeserializer a;
        a.direction = enumPacketDirection;
    }

    /*
     * WARNING - void declaration
     */
    public void decode(ChannelHandlerContext a, ByteBuf a2, List a3) throws IOException, InstantiationException, IllegalAccessException, Exception {
        if (a2.readableBytes() != 0) {
            MessageDeserializer a4;
            void a5;
            PacketBuffer packetBuffer = new PacketBuffer(a2);
            int a6 = a5.readVarIntFromBuffer();
            Packet a7 = ((EnumConnectionState)((Object)a.channel().attr(NetworkManager.attrKeyConnectionState).get())).getPacket(a4.direction, a6);
            if (a7 == null) {
                throw new IOException(new StringBuilder().insert(0, "Bad packet id ").append(a6).toString());
            }
            a7.writePacketData((PacketBuffer)a5);
            if (a5.readableBytes() > 0) {
                throw new IOException(new StringBuilder().insert(0, "Packet ").append(((EnumConnectionState)((Object)a.channel().attr(NetworkManager.attrKeyConnectionState).get())).getId()).append("/").append(a6).append(" (").append(a7.getClass().getSimpleName()).append(") was larger than I expected, found ").append(a5.readableBytes()).append(" bytes extra whilst reading packet ").append(a6).toString());
            }
            a3.add(a7);
            if (logger.isDebugEnabled()) {
                Object[] objectArray = new Object[3];
                objectArray[0] = a.channel().attr(NetworkManager.attrKeyConnectionState).get();
                objectArray[1] = a6;
                objectArray[2] = a7.getClass().getName();
                logger.debug(RECEIVED_PACKET_MARKER, " IN: [{}:{}] {}", objectArray);
            }
        }
    }
}

