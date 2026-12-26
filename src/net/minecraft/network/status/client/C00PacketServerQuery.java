/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.status.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.status.INetHandlerStatusServer;

public class C00PacketServerQuery
implements Packet {
    public C00PacketServerQuery() {
        C00PacketServerQuery a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
    }

    public void processPacket(INetHandlerStatusServer a) {
        C00PacketServerQuery a2;
        a.processServerQuery(a2);
    }
}

