/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S31PacketWindowProperty
implements Packet {
    private int windowId;
    private int varIndex;
    private int varValue;

    public void processPacket(INetHandlerPlayClient a) {
        S31PacketWindowProperty a2;
        a.handleWindowProperty(a2);
    }

    public int getWindowId() {
        S31PacketWindowProperty a;
        return a.varIndex;
    }

    public int getVarIndex() {
        S31PacketWindowProperty a;
        return a.varValue;
    }

    /*
     * WARNING - void declaration
     */
    public S31PacketWindowProperty(int n, int n2, int n3) {
        void a;
        void a2;
        S31PacketWindowProperty a3;
        S31PacketWindowProperty s31PacketWindowProperty = a3;
        a3.windowId = a2;
        s31PacketWindowProperty.varValue = a;
        s31PacketWindowProperty.varIndex = n3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S31PacketWindowProperty a2;
        S31PacketWindowProperty s31PacketWindowProperty = a2;
        void v1 = a;
        a2.windowId = v1.readUnsignedByte();
        s31PacketWindowProperty.varValue = v1.readShort();
        s31PacketWindowProperty.varIndex = packetBuffer.readShort();
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S31PacketWindowProperty a2;
        a.writeByte(a2.windowId);
        a.writeShort(a2.varValue);
        a.writeShort(a2.varIndex);
    }

    public int getVarValue() {
        S31PacketWindowProperty a;
        return a.windowId;
    }

    public S31PacketWindowProperty() {
        S31PacketWindowProperty a;
    }
}

