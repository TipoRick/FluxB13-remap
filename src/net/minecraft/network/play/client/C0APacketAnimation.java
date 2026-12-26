/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0APacketAnimation
implements Packet {
    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
    }

    public C0APacketAnimation() {
        C0APacketAnimation a;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C0APacketAnimation a2;
        a.handleAnimation(a2);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
    }
}

