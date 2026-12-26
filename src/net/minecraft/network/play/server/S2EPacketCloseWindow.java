/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S2EPacketCloseWindow
implements Packet {
    private int windowId;

    public S2EPacketCloseWindow() {
        S2EPacketCloseWindow a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S2EPacketCloseWindow a2;
        a.writeByte(a2.windowId);
    }

    public S2EPacketCloseWindow(int n) {
        S2EPacketCloseWindow a;
        a.windowId = n;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S2EPacketCloseWindow a2;
        a.handleCloseWindow(a2);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        a.windowId = a.readUnsignedByte();
    }
}

