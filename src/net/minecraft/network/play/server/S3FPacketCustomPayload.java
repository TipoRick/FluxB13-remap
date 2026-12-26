/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S3FPacketCustomPayload
implements Packet {
    private PacketBuffer data;
    private String channel;

    public PacketBuffer getBufferData() {
        S3FPacketCustomPayload a;
        return a.data;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S3FPacketCustomPayload a2;
        a.writeString(a2.channel);
        a.writeBytes(a2.data);
    }

    public String getChannelName() {
        S3FPacketCustomPayload a;
        return a.channel;
    }

    public S3FPacketCustomPayload() {
        S3FPacketCustomPayload a;
    }

    public S3FPacketCustomPayload(String a, PacketBuffer a2) {
        S3FPacketCustomPayload a3;
        a3.channel = a;
        a3.data = a2;
        if (a3.data.writerIndex() > 0x100000) {
            throw new IllegalArgumentException("Payload may not be larger than 1048576 bytes");
        }
    }

    public void processPacket(INetHandlerPlayClient a) {
        S3FPacketCustomPayload a2;
        a.handleCustomPayload(a2);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        PacketBuffer packetBuffer = a;
        a3.channel = packetBuffer.readStringFromBuffer(20);
        int a2 = packetBuffer.readableBytes();
        if (a2 >= 0 && a2 <= 0x100000) {
            S3FPacketCustomPayload a3;
            S3FPacketCustomPayload s3FPacketCustomPayload = a3;
            s3FPacketCustomPayload.data = new PacketBuffer(a.readBytes(a2));
            return;
        }
        throw new IOException("Payload may not be larger than 1048576 bytes");
    }
}

