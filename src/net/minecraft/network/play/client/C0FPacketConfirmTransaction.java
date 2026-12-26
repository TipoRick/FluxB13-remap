/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0FPacketConfirmTransaction
implements Packet {
    private boolean accepted;
    private int windowId;
    private short uid;

    public int getWindowId() {
        C0FPacketConfirmTransaction a;
        return a.windowId;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C0FPacketConfirmTransaction a2;
        C0FPacketConfirmTransaction c0FPacketConfirmTransaction = a2;
        void v1 = a;
        a2.windowId = v1.readByte();
        c0FPacketConfirmTransaction.uid = v1.readShort();
        c0FPacketConfirmTransaction.accepted = packetBuffer.readByte() != 0;
    }

    public short getUid() {
        C0FPacketConfirmTransaction a;
        return a.uid;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        C0FPacketConfirmTransaction a;
        void a2;
        C0FPacketConfirmTransaction c0FPacketConfirmTransaction = this;
        void v1 = a2;
        packetBuffer.writeByte(c0FPacketConfirmTransaction.windowId);
        v1.writeShort(a.uid);
        v1.writeByte(c0FPacketConfirmTransaction.accepted ? 1 : 0);
    }

    /*
     * WARNING - void declaration
     */
    public C0FPacketConfirmTransaction(int n, short s, boolean bl) {
        void a;
        void a2;
        C0FPacketConfirmTransaction a3;
        C0FPacketConfirmTransaction c0FPacketConfirmTransaction = a3;
        a3.windowId = a2;
        c0FPacketConfirmTransaction.uid = a;
        c0FPacketConfirmTransaction.accepted = bl;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C0FPacketConfirmTransaction a2;
        a.processConfirmTransaction(a2);
    }

    public C0FPacketConfirmTransaction() {
        C0FPacketConfirmTransaction a;
    }
}

