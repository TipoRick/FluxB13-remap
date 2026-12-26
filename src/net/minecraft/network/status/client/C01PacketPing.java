/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.status.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.status.INetHandlerStatusServer;

public class C01PacketPing
implements Packet {
    private long clientTime;

    public long getClientTime() {
        C01PacketPing a;
        return a.clientTime;
    }

    public void processPacket(INetHandlerStatusServer a) {
        C01PacketPing a2;
        a.processPing(a2);
    }

    public C01PacketPing() {
        C01PacketPing a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.clientTime = a.readLong();
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        C01PacketPing a2;
        a.writeLong(a2.clientTime);
    }

    public C01PacketPing(long l) {
        C01PacketPing a;
        a.clientTime = l;
    }
}

