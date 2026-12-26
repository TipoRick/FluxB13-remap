/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0DPacketCloseWindow
implements Packet {
    private int windowId;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C0DPacketCloseWindow a2;
        a.writeByte(a2.windowId);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        a.windowId = a.readByte();
    }

    public C0DPacketCloseWindow() {
        C0DPacketCloseWindow a;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C0DPacketCloseWindow a2;
        a.processCloseWindow(a2);
    }

    public C0DPacketCloseWindow(int n) {
        C0DPacketCloseWindow a;
        a.windowId = n;
    }
}

