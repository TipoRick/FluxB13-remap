/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C00PacketKeepAlive
implements Packet {
    private int key;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.key = a.readVarIntFromBuffer();
    }

    public C00PacketKeepAlive(int n) {
        C00PacketKeepAlive a;
        a.key = n;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C00PacketKeepAlive a2;
        a.processKeepAlive(a2);
    }

    public int getKey() {
        C00PacketKeepAlive a;
        return a.key;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        C00PacketKeepAlive a2;
        a.writeVarIntToBuffer(a2.key);
    }

    public C00PacketKeepAlive() {
        C00PacketKeepAlive a;
    }
}

