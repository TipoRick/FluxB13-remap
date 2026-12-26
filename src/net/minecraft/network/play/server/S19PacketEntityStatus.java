/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.World;

public class S19PacketEntityStatus
implements Packet {
    private byte logicOpcode;
    private int entityId;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S19PacketEntityStatus a2;
        S19PacketEntityStatus s19PacketEntityStatus = a2;
        s19PacketEntityStatus.entityId = a.readInt();
        s19PacketEntityStatus.logicOpcode = packetBuffer.readByte();
    }

    /*
     * WARNING - void declaration
     */
    public S19PacketEntityStatus(Entity entity, byte by) {
        void a;
        S19PacketEntityStatus a2;
        S19PacketEntityStatus s19PacketEntityStatus = a2;
        s19PacketEntityStatus.entityId = a.getPortalCooldown();
        s19PacketEntityStatus.logicOpcode = by;
    }

    public byte getOpCode() {
        S19PacketEntityStatus a;
        return a.logicOpcode;
    }

    public S19PacketEntityStatus() {
        S19PacketEntityStatus a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S19PacketEntityStatus a2;
        a.handleEntityStatus(a2);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S19PacketEntityStatus a2;
        a.writeInt(a2.entityId);
        a.writeByte(a2.logicOpcode);
    }

    public Entity getEntity(World a) {
        S19PacketEntityStatus a2;
        return a.getEntityByID(a2.entityId);
    }
}

