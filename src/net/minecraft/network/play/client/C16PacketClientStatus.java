/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.C16PacketClientStatus$EnumState;

public class C16PacketClientStatus
implements Packet {
    private C16PacketClientStatus$EnumState status;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.status = (C16PacketClientStatus$EnumState)a.readEnumValue(C16PacketClientStatus$EnumState.class);
    }

    public C16PacketClientStatus() {
        C16PacketClientStatus a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        C16PacketClientStatus a2;
        a.writeEnumValue(a2.status);
    }

    public void processPacket(INetHandlerPlayServer a) {
        C16PacketClientStatus a2;
        a.processClientStatus(a2);
    }

    public C16PacketClientStatus$EnumState getStatus() {
        C16PacketClientStatus a;
        return a.status;
    }

    public C16PacketClientStatus(C16PacketClientStatus$EnumState c16PacketClientStatus$EnumState) {
        C16PacketClientStatus a;
        a.status = c16PacketClientStatus$EnumState;
    }
}

