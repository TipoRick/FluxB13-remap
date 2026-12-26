/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S32PacketConfirmTransaction
implements Packet {
    private short actionNumber;
    private int windowId;
    private boolean field_148893_c;

    public boolean func_148888_e() {
        S32PacketConfirmTransaction a;
        return a.field_148893_c;
    }

    public int getWindowId() {
        S32PacketConfirmTransaction a;
        return a.windowId;
    }

    /*
     * WARNING - void declaration
     */
    public S32PacketConfirmTransaction(int n, short s, boolean bl) {
        void a;
        void a2;
        S32PacketConfirmTransaction a3;
        S32PacketConfirmTransaction s32PacketConfirmTransaction = a3;
        a3.windowId = a2;
        s32PacketConfirmTransaction.actionNumber = a;
        s32PacketConfirmTransaction.field_148893_c = bl;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S32PacketConfirmTransaction a2;
        a.handleConfirmTransaction(a2);
    }

    public short getActionNumber() {
        S32PacketConfirmTransaction a;
        return a.actionNumber;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S32PacketConfirmTransaction a2;
        S32PacketConfirmTransaction s32PacketConfirmTransaction = a2;
        void v1 = a;
        a2.windowId = v1.readUnsignedByte();
        s32PacketConfirmTransaction.actionNumber = v1.readShort();
        s32PacketConfirmTransaction.field_148893_c = packetBuffer.readBoolean();
    }

    public S32PacketConfirmTransaction() {
        S32PacketConfirmTransaction a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S32PacketConfirmTransaction a2;
        a.writeByte(a2.windowId);
        a.writeShort(a2.actionNumber);
        a.writeBoolean(a2.field_148893_c);
    }
}

