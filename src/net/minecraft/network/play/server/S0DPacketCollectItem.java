/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S0DPacketCollectItem
implements Packet {
    private int collectedItemEntityId;
    private int entityId;

    public int getCollectedItemEntityID() {
        S0DPacketCollectItem a;
        return a.collectedItemEntityId;
    }

    /*
     * WARNING - void declaration
     */
    public S0DPacketCollectItem(int n, int n2) {
        void a;
        S0DPacketCollectItem a2;
        S0DPacketCollectItem s0DPacketCollectItem = a2;
        s0DPacketCollectItem.entityId = a;
        s0DPacketCollectItem.collectedItemEntityId = n2;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S0DPacketCollectItem a2;
        a.handleCollectItem(a2);
    }

    public S0DPacketCollectItem() {
        S0DPacketCollectItem a;
    }

    public int getEntityID() {
        S0DPacketCollectItem a;
        return a.entityId;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S0DPacketCollectItem a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.entityId);
        v0.writeVarIntToBuffer(this.collectedItemEntityId);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S0DPacketCollectItem a2;
        S0DPacketCollectItem s0DPacketCollectItem = a2;
        s0DPacketCollectItem.entityId = a.readVarIntFromBuffer();
        s0DPacketCollectItem.collectedItemEntityId = packetBuffer.readVarIntFromBuffer();
    }
}

