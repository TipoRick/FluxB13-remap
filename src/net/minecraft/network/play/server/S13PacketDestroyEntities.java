/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S13PacketDestroyEntities
implements Packet {
    private int[] entityIDs;

    public void processPacket(INetHandlerPlayClient a) {
        S13PacketDestroyEntities a2;
        a.handleDestroyEntities(a2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S13PacketDestroyEntities a;
        int a2;
        void a3;
        a.entityIDs = new int[a3.readVarIntFromBuffer()];
        int n = a2 = 0;
        while (n < a.entityIDs.length) {
            a.entityIDs[a2++] = a3.readVarIntFromBuffer();
            n = a2;
        }
    }

    public S13PacketDestroyEntities() {
        S13PacketDestroyEntities a;
    }

    public S13PacketDestroyEntities(int ... nArray) {
        S13PacketDestroyEntities a;
        a.entityIDs = nArray;
    }

    public int[] getEntityIDs() {
        S13PacketDestroyEntities a;
        return a.entityIDs;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        int a2;
        S13PacketDestroyEntities a3;
        a.writeVarIntToBuffer(a3.entityIDs.length);
        int n = a2 = 0;
        while (n < a3.entityIDs.length) {
            a.writeVarIntToBuffer(a3.entityIDs[a2++]);
            n = a2;
        }
    }
}

