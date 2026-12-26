/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.status.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.status.INetHandlerStatusClient;

public class S01PacketPong
implements Packet {
    private long clientTime;

    public S01PacketPong(long l) {
        S01PacketPong a;
        a.clientTime = l;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.clientTime = a.readLong();
    }

    public void processPacket(INetHandlerStatusClient a) {
        S01PacketPong a2;
        a.handlePong(a2);
    }

    public S01PacketPong() {
        S01PacketPong a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S01PacketPong a2;
        a.writeLong(a2.clientTime);
    }
}

