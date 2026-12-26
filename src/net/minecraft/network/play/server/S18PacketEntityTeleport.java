/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S18PacketEntityTeleport
implements Packet {
    private boolean onGround;
    private int entityId;
    private int posX;
    private byte yaw;
    private int posY;
    private byte pitch;
    private int posZ;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S18PacketEntityTeleport a2;
        S18PacketEntityTeleport s18PacketEntityTeleport = a2;
        void v1 = a;
        S18PacketEntityTeleport s18PacketEntityTeleport2 = a2;
        void v3 = a;
        a2.entityId = a.readVarIntFromBuffer();
        a2.posZ = v3.readInt();
        s18PacketEntityTeleport2.posY = v3.readInt();
        s18PacketEntityTeleport2.posX = a.readInt();
        a2.yaw = v1.readByte();
        s18PacketEntityTeleport.pitch = v1.readByte();
        s18PacketEntityTeleport.onGround = packetBuffer.readBoolean();
    }

    public int getEntityId() {
        S18PacketEntityTeleport a;
        return a.posX;
    }

    /*
     * WARNING - void declaration
     */
    public S18PacketEntityTeleport(Entity entity) {
        void a;
        S18PacketEntityTeleport a2;
        S18PacketEntityTeleport s18PacketEntityTeleport = a2;
        void v1 = a;
        S18PacketEntityTeleport s18PacketEntityTeleport2 = a2;
        void v3 = a;
        a2.entityId = a.getPortalCooldown();
        a2.posZ = MathHelper.floor_double(v3.lastTickPosX * 32.0);
        s18PacketEntityTeleport2.posY = MathHelper.floor_double(v3.motionY * 32.0);
        s18PacketEntityTeleport2.posX = MathHelper.floor_double(a.posZ * 32.0);
        a2.yaw = (byte)(v1.prevDistanceWalkedModified * 256.0f / 360.0f);
        s18PacketEntityTeleport.pitch = (byte)(v1.stepHeight * 256.0f / 360.0f);
        s18PacketEntityTeleport.onGround = entity.isCollidedHorizontally;
    }

    public int getX() {
        S18PacketEntityTeleport a;
        return a.posY;
    }

    public int getY() {
        S18PacketEntityTeleport a;
        return a.entityId;
    }

    public byte getYaw() {
        S18PacketEntityTeleport a;
        return a.pitch;
    }

    public byte getPitch() {
        S18PacketEntityTeleport a;
        return a.yaw;
    }

    public int getZ() {
        S18PacketEntityTeleport a;
        return a.posZ;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S18PacketEntityTeleport a2;
        a.handleEntityTeleport(a2);
    }

    /*
     * WARNING - void declaration
     */
    public S18PacketEntityTeleport(int n, int n2, int n3, int n4, byte by, byte by2, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        S18PacketEntityTeleport a7;
        S18PacketEntityTeleport s18PacketEntityTeleport = a7;
        S18PacketEntityTeleport s18PacketEntityTeleport2 = a7;
        S18PacketEntityTeleport s18PacketEntityTeleport3 = a7;
        a7.entityId = a6;
        s18PacketEntityTeleport3.posZ = a5;
        s18PacketEntityTeleport3.posY = a4;
        s18PacketEntityTeleport2.posX = a3;
        s18PacketEntityTeleport2.yaw = a2;
        s18PacketEntityTeleport.pitch = a;
        s18PacketEntityTeleport.onGround = bl;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S18PacketEntityTeleport a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.entityId);
        v0.writeInt(this.posZ);
        a2.writeInt(a.posY);
        a2.writeInt(a.posX);
        a2.writeByte(a.yaw);
        a2.writeByte(a.pitch);
        a2.writeBoolean(a.onGround);
    }

    public S18PacketEntityTeleport() {
        S18PacketEntityTeleport a;
    }

    public boolean getOnGround() {
        S18PacketEntityTeleport a;
        return a.onGround;
    }
}

