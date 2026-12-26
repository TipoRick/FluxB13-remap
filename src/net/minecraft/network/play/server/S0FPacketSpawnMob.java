/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.List;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S0FPacketSpawnMob
implements Packet {
    private byte yaw;
    private int entityId;
    private int type;
    private byte pitch;
    private int x;
    private int y;
    private DataWatcher field_149043_l;
    private int z;
    private byte headPitch;
    private int velocityX;
    private int velocityY;
    private int velocityZ;
    private List watcher;

    public int getEntityID() {
        S0FPacketSpawnMob a;
        return a.type;
    }

    public byte getYaw() {
        S0FPacketSpawnMob a;
        return a.yaw;
    }

    public byte getPitch() {
        S0FPacketSpawnMob a;
        return a.headPitch;
    }

    public S0FPacketSpawnMob() {
        S0FPacketSpawnMob a;
    }

    public int getEntityType() {
        S0FPacketSpawnMob a;
        return a.velocityX;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S0FPacketSpawnMob a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.velocityZ);
        v0.writeByte(this.velocityX & 0xFF);
        a2.writeInt(a.y);
        a2.writeInt(a.z);
        a2.writeInt(a.velocityY);
        a2.writeByte(a.headPitch);
        a2.writeByte(a.pitch);
        a2.writeByte(a.yaw);
        a2.writeShort(a.x);
        a2.writeShort(a.type);
        a2.writeShort(a.entityId);
        a.field_149043_l.writeTo((PacketBuffer)a2);
    }

    public int getX() {
        S0FPacketSpawnMob a;
        return a.z;
    }

    public int getY() {
        S0FPacketSpawnMob a;
        return a.velocityZ;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S0FPacketSpawnMob a2;
        S0FPacketSpawnMob s0FPacketSpawnMob = a2;
        void v1 = a;
        S0FPacketSpawnMob s0FPacketSpawnMob2 = a2;
        void v3 = a;
        S0FPacketSpawnMob s0FPacketSpawnMob3 = a2;
        void v5 = a;
        S0FPacketSpawnMob s0FPacketSpawnMob4 = a2;
        void v7 = a;
        a2.velocityZ = v7.readVarIntFromBuffer();
        s0FPacketSpawnMob4.velocityX = v7.readByte() & 0xFF;
        s0FPacketSpawnMob4.y = a.readInt();
        a2.z = v5.readInt();
        s0FPacketSpawnMob3.velocityY = v5.readInt();
        s0FPacketSpawnMob3.headPitch = a.readByte();
        a2.pitch = v3.readByte();
        s0FPacketSpawnMob2.yaw = v3.readByte();
        s0FPacketSpawnMob2.x = a.readShort();
        a2.type = v1.readShort();
        s0FPacketSpawnMob.entityId = v1.readShort();
        s0FPacketSpawnMob.watcher = DataWatcher.readWatchedListFromPacketBuffer(packetBuffer);
    }

    public int getZ() {
        S0FPacketSpawnMob a;
        return a.velocityY;
    }

    /*
     * WARNING - void declaration
     */
    public S0FPacketSpawnMob(EntityLivingBase entityLivingBase) {
        void a;
        S0FPacketSpawnMob a2;
        S0FPacketSpawnMob s0FPacketSpawnMob = a2;
        void v1 = a;
        S0FPacketSpawnMob s0FPacketSpawnMob2 = a2;
        void v3 = a;
        S0FPacketSpawnMob s0FPacketSpawnMob3 = a2;
        s0FPacketSpawnMob3.velocityZ = a.getPortalCooldown();
        s0FPacketSpawnMob3.velocityX = (byte)EntityList.getEntityID((Entity)a);
        a2.y = MathHelper.floor_double(v3.movedDistance * 32.0);
        s0FPacketSpawnMob2.z = MathHelper.floor_double((double)(v3.entityLivingToAttack * 32.0));
        s0FPacketSpawnMob2.velocityY = MathHelper.floor_double(a.limbSwingAmount * 32.0);
        a2.headPitch = (byte)(v1.prevDistanceWalkedModified * 256.0f / 360.0f);
        s0FPacketSpawnMob.pitch = (byte)(v1.isJumping * 256.0f / 360.0f);
        s0FPacketSpawnMob.yaw = (byte)(a.lastDamage * 256.0f / 360.0f);
        double a3 = 3.9;
        void v5 = a;
        int n = v5.dead;
        float a5 = v5.jumpMovementFactor;
        double a6 = v5.prevPosX;
        if (n < -a3) {
            n = -a3;
        }
        if (a5 < -a3) {
            a5 = (float)(-a3);
        }
        if (a6 < -a3) {
            a6 = -a3;
        }
        if (n > a3) {
            n = a3;
        }
        if (a5 > a3) {
            a5 = (float)a3;
        }
        if (a6 > a3) {
            a6 = a3;
        }
        S0FPacketSpawnMob s0FPacketSpawnMob4 = a2;
        a2.x = n * 8000.0;
        s0FPacketSpawnMob4.type = (int)(a5 * 8000.0);
        s0FPacketSpawnMob4.entityId = (int)(a6 * 8000.0);
        a2.field_149043_l = a.getDataWatcher();
    }

    public int getVelocityX() {
        S0FPacketSpawnMob a;
        return a.x;
    }

    public byte getHeadPitch() {
        S0FPacketSpawnMob a;
        return a.pitch;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S0FPacketSpawnMob a2;
        a.handleSpawnMob(a2);
    }

    public List func_149027_c() {
        S0FPacketSpawnMob a;
        if (a.watcher == null) {
            a.watcher = a.field_149043_l.getChanged();
        }
        return a.watcher;
    }

    public int getVelocityY() {
        S0FPacketSpawnMob a;
        return a.y;
    }

    public int getVelocityZ() {
        S0FPacketSpawnMob a;
        return a.entityId;
    }
}

