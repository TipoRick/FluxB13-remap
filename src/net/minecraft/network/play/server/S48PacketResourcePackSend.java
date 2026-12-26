/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S48PacketResourcePackSend
implements Packet {
    private String url;
    private String hash;

    public String getURL() {
        S48PacketResourcePackSend a;
        return a.url;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S48PacketResourcePackSend a2;
        S48PacketResourcePackSend s48PacketResourcePackSend = a2;
        s48PacketResourcePackSend.hash = a.readStringFromBuffer(Short.MAX_VALUE);
        s48PacketResourcePackSend.url = packetBuffer.readStringFromBuffer(40);
    }

    public S48PacketResourcePackSend(String a, String a2) {
        S48PacketResourcePackSend a3;
        a3.hash = a;
        a3.url = a2;
        if (a3.url.length() > 40) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Hash is too long (max 40, was ").append(a2.length()).append(")").toString());
        }
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S48PacketResourcePackSend a2;
        a.writeString(a2.hash);
        a.writeString(a2.url);
    }

    public void processPacket(INetHandlerPlayClient a) {
        S48PacketResourcePackSend a2;
        a.handleResourcePack(a2);
    }

    public String getHash() {
        S48PacketResourcePackSend a;
        return a.hash;
    }

    public S48PacketResourcePackSend() {
        S48PacketResourcePackSend a;
    }
}

