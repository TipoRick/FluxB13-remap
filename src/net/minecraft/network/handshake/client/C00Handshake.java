/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.handshake.client;

import java.io.IOException;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.handshake.INetHandlerHandshakeServer;

public class C00Handshake
implements Packet {
    private String ip;
    private int protocolVersion;
    private int port;
    private EnumConnectionState requestedState;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        C00Handshake a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.protocolVersion);
        v0.writeString(this.ip);
        a2.writeShort(a.port);
        a2.writeVarIntToBuffer(a.requestedState.getId());
    }

    public C00Handshake() {
        C00Handshake a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C00Handshake a2;
        C00Handshake c00Handshake = a2;
        void v1 = a;
        a2.protocolVersion = a.readVarIntFromBuffer();
        a2.ip = v1.readStringFromBuffer(255);
        c00Handshake.port = v1.readUnsignedShort();
        c00Handshake.requestedState = EnumConnectionState.getById(packetBuffer.readVarIntFromBuffer());
    }

    public void processPacket(INetHandlerHandshakeServer a) {
        C00Handshake a2;
        a.processHandshake(a2);
    }

    public int getProtocolVersion() {
        C00Handshake a;
        return a.protocolVersion;
    }

    /*
     * WARNING - void declaration
     */
    public C00Handshake(int n, String string, int n2, EnumConnectionState enumConnectionState) {
        void a;
        void a2;
        void a3;
        C00Handshake a4;
        C00Handshake c00Handshake = a4;
        C00Handshake c00Handshake2 = a4;
        c00Handshake2.protocolVersion = a3;
        c00Handshake2.ip = a2;
        c00Handshake.port = a;
        c00Handshake.requestedState = enumConnectionState;
    }

    public EnumConnectionState getRequestedState() {
        C00Handshake a;
        return a.requestedState;
    }
}

