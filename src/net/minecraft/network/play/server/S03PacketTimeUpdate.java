/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S03PacketTimeUpdate
implements Packet {
    private long totalWorldTime;
    private long worldTime;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S03PacketTimeUpdate a2;
        S03PacketTimeUpdate s03PacketTimeUpdate = a2;
        s03PacketTimeUpdate.totalWorldTime = a.readLong();
        s03PacketTimeUpdate.worldTime = packetBuffer.readLong();
    }

    public S03PacketTimeUpdate() {
        S03PacketTimeUpdate a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S03PacketTimeUpdate a2;
        a.writeLong(a2.totalWorldTime);
        a.writeLong(a2.worldTime);
    }

    /*
     * WARNING - void declaration
     */
    public S03PacketTimeUpdate(long l, long l2, boolean bl) {
        void a;
        void a2;
        S03PacketTimeUpdate a3;
        S03PacketTimeUpdate s03PacketTimeUpdate = a3;
        s03PacketTimeUpdate.totalWorldTime = a2;
        s03PacketTimeUpdate.worldTime = a;
        if (!bl) {
            S03PacketTimeUpdate s03PacketTimeUpdate2 = a3;
            s03PacketTimeUpdate2.worldTime = -s03PacketTimeUpdate2.worldTime;
            if (s03PacketTimeUpdate2.worldTime == 0L) {
                a3.worldTime = -1L;
            }
        }
    }

    public long getTotalWorldTime() {
        S03PacketTimeUpdate a;
        return a.worldTime;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S03PacketTimeUpdate a2;
        a.handleTimeUpdate(a2);
    }

    public long getWorldTime() {
        S03PacketTimeUpdate a;
        return a.totalWorldTime;
    }
}

