/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.login.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginClient;

public class S03PacketEnableCompression
implements Packet {
    private int compressionTreshold;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S03PacketEnableCompression a2;
        a.writeVarIntToBuffer(a2.compressionTreshold);
    }

    public void processPacket(INetHandlerLoginClient a) {
        S03PacketEnableCompression a2;
        a.handleEnableCompression(a2);
    }

    public int getCompressionTreshold() {
        S03PacketEnableCompression a;
        return a.compressionTreshold;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        a.compressionTreshold = a.readVarIntFromBuffer();
    }

    public S03PacketEnableCompression() {
        S03PacketEnableCompression a;
    }

    public S03PacketEnableCompression(int n) {
        S03PacketEnableCompression a;
        a.compressionTreshold = n;
    }
}

