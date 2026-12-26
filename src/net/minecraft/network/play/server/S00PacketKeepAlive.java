/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S00PacketKeepAlive
implements Packet {
    private int id;

    public S00PacketKeepAlive() {
        S00PacketKeepAlive a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S00PacketKeepAlive a2;
        a.handleKeepAlive(a2);
    }

    public int func_149134_c() {
        S00PacketKeepAlive a;
        return a.id;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S00PacketKeepAlive a2;
        a.writeVarIntToBuffer(a2.id);
    }

    public S00PacketKeepAlive(int n) {
        S00PacketKeepAlive a;
        a.id = n;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        a.id = a.readVarIntFromBuffer();
    }
}

