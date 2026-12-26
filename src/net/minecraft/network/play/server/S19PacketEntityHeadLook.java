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

public class S19PacketEntityHeadLook
implements Packet {
    private int entityId;
    private byte yaw;

    public void processPacket(INetHandlerPlayClient a) {
        S19PacketEntityHeadLook a2;
        a.handleEntityHeadLook(a2);
    }

    public S19PacketEntityHeadLook() {
        S19PacketEntityHeadLook a;
    }

    /*
     * WARNING - void declaration
     */
    public S19PacketEntityHeadLook(Entity entity, byte by) {
        void a;
        S19PacketEntityHeadLook a2;
        S19PacketEntityHeadLook s19PacketEntityHeadLook = a2;
        s19PacketEntityHeadLook.entityId = a.getPortalCooldown();
        s19PacketEntityHeadLook.yaw = by;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S19PacketEntityHeadLook a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.entityId);
        v0.writeByte(this.yaw);
    }

    public byte getYaw() {
        S19PacketEntityHeadLook a;
        return a.yaw;
    }

    public Entity getEntity(World a) {
        S19PacketEntityHeadLook a2;
        return a.getEntityByID(a2.entityId);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S19PacketEntityHeadLook a2;
        S19PacketEntityHeadLook s19PacketEntityHeadLook = a2;
        s19PacketEntityHeadLook.entityId = a.readVarIntFromBuffer();
        s19PacketEntityHeadLook.yaw = packetBuffer.readByte();
    }
}

