/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C17PacketCustomPayload
implements Packet {
    private String channel;
    private PacketBuffer data;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        PacketBuffer packetBuffer = a;
        a3.channel = packetBuffer.readStringFromBuffer(20);
        int a2 = packetBuffer.readableBytes();
        if (a2 >= 0) {
            if (a2 <= Short.MAX_VALUE) {
                C17PacketCustomPayload a3;
                C17PacketCustomPayload c17PacketCustomPayload = a3;
                c17PacketCustomPayload.data = new PacketBuffer(a.readBytes(a2));
                return;
            }
        }
        throw new IOException("Payload may not be larger than 32767 bytes");
    }

    public String getChannelName() {
        C17PacketCustomPayload a;
        return a.channel;
    }

    public C17PacketCustomPayload() {
        C17PacketCustomPayload a;
    }

    public C17PacketCustomPayload(String a, PacketBuffer a2) {
        C17PacketCustomPayload a3;
        a3.channel = a;
        a3.data = a2;
        if (a3.data.writerIndex() > Short.MAX_VALUE) {
            throw new IllegalArgumentException("Payload may not be larger than 32767 bytes");
        }
    }

    public PacketBuffer getBufferData() {
        C17PacketCustomPayload a;
        return a.data;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C17PacketCustomPayload a2;
        a.processVanilla250Packet(a2);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        C17PacketCustomPayload a2;
        a.writeString(a2.channel);
        a.writeBytes(a2.data);
    }
}

