/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.C19PacketResourcePackStatus$Action;

public class C19PacketResourcePackStatus
implements Packet {
    private String hash;
    private C19PacketResourcePackStatus$Action status;

    public C19PacketResourcePackStatus() {
        C19PacketResourcePackStatus a;
    }

    /*
     * WARNING - void declaration
     */
    public C19PacketResourcePackStatus(String string, C19PacketResourcePackStatus$Action c19PacketResourcePackStatus$Action) {
        void a;
        String a2;
        C19PacketResourcePackStatus a3;
        if (string.length() > 40) {
            a2 = a2.substring(0, 40);
        }
        a3.hash = a2;
        a3.status = a;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C19PacketResourcePackStatus a2;
        a.handleResourcePackStatus(a2);
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C19PacketResourcePackStatus a2;
        a.writeString(a2.hash);
        a.writeEnumValue(a2.status);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C19PacketResourcePackStatus a2;
        C19PacketResourcePackStatus c19PacketResourcePackStatus = a2;
        c19PacketResourcePackStatus.hash = a.readStringFromBuffer(40);
        c19PacketResourcePackStatus.status = (C19PacketResourcePackStatus$Action)packetBuffer.readEnumValue(C19PacketResourcePackStatus$Action.class);
    }
}

