/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.List;
import net.minecraft.entity.DataWatcher;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S1CPacketEntityMetadata
implements Packet {
    private List field_149378_b;
    private int entityId;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S1CPacketEntityMetadata a2;
        S1CPacketEntityMetadata s1CPacketEntityMetadata = a2;
        s1CPacketEntityMetadata.entityId = a.readVarIntFromBuffer();
        s1CPacketEntityMetadata.field_149378_b = DataWatcher.readWatchedListFromPacketBuffer(packetBuffer);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S1CPacketEntityMetadata a2;
        S1CPacketEntityMetadata s1CPacketEntityMetadata = a2;
        a.writeVarIntToBuffer(s1CPacketEntityMetadata.entityId);
        DataWatcher.writeWatchedListToPacketBuffer(s1CPacketEntityMetadata.field_149378_b, a);
    }

    public int getEntityId() {
        S1CPacketEntityMetadata a;
        return a.entityId;
    }

    public List func_149376_c() {
        S1CPacketEntityMetadata a;
        return a.field_149378_b;
    }

    /*
     * WARNING - void declaration
     */
    public S1CPacketEntityMetadata(int n, DataWatcher dataWatcher, boolean bl) {
        void a;
        void a2;
        S1CPacketEntityMetadata a3;
        a3.entityId = a2;
        if (bl) {
            a3.field_149378_b = a.getChanged();
            return;
        }
        a3.field_149378_b = a.getAllWatched();
    }

    public void processPacket(INetHandlerPlayClient a) {
        S1CPacketEntityMetadata a2;
        a.handleEntityMetadata(a2);
    }

    public S1CPacketEntityMetadata() {
        S1CPacketEntityMetadata a;
    }
}

