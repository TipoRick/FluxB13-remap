/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S1BPacketEntityAttach
implements Packet {
    private int leash;
    private int entityId;
    private int vehicleEntityId;

    public int getLeash() {
        S1BPacketEntityAttach a;
        return a.entityId;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S1BPacketEntityAttach a2;
        a.handleEntityAttach(a2);
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S1BPacketEntityAttach a2;
        a.writeInt(a2.leash);
        a.writeInt(a2.entityId);
        a.writeByte(a2.vehicleEntityId);
    }

    public int getEntityId() {
        S1BPacketEntityAttach a;
        return a.leash;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S1BPacketEntityAttach a2;
        S1BPacketEntityAttach s1BPacketEntityAttach = a2;
        void v1 = a;
        a2.leash = v1.readInt();
        s1BPacketEntityAttach.entityId = v1.readInt();
        s1BPacketEntityAttach.vehicleEntityId = packetBuffer.readUnsignedByte();
    }

    public S1BPacketEntityAttach() {
        S1BPacketEntityAttach a;
    }

    /*
     * WARNING - void declaration
     */
    public S1BPacketEntityAttach(int n, Entity entity, Entity entity2) {
        void a;
        void a2;
        void a3;
        S1BPacketEntityAttach a4;
        S1BPacketEntityAttach s1BPacketEntityAttach = a4;
        a4.vehicleEntityId = a3;
        s1BPacketEntityAttach.leash = a2.getPortalCooldown();
        s1BPacketEntityAttach.entityId = entity2 != null ? a.getPortalCooldown() : -1;
    }

    public int getVehicleEntityId() {
        S1BPacketEntityAttach a;
        return a.vehicleEntityId;
    }
}

