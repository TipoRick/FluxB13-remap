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

public class S0EPacketSpawnObject
implements Packet {
    private int entityId;
    private int x;
    private int y;
    private int z;
    private int speedX;
    private int speedY;
    private int speedZ;
    private int pitch;
    private int yaw;
    private int type;
    private int field_149020_k;

    public int getEntityID() {
        S0EPacketSpawnObject a;
        return a.speedZ;
    }

    public int getX() {
        S0EPacketSpawnObject a;
        return a.type;
    }

    public int getY() {
        S0EPacketSpawnObject a;
        return a.entityId;
    }

    public void setX(int a) {
        a.entityId = a;
    }

    public int getZ() {
        S0EPacketSpawnObject a;
        return a.x;
    }

    public int getSpeedX() {
        S0EPacketSpawnObject a;
        return a.yaw;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S0EPacketSpawnObject a;
        void a2;
        void v0 = a2;
        S0EPacketSpawnObject s0EPacketSpawnObject = a;
        void v2 = a2;
        S0EPacketSpawnObject s0EPacketSpawnObject2 = a;
        s0EPacketSpawnObject2.speedX = a2.readVarIntFromBuffer();
        s0EPacketSpawnObject2.speedY = a2.readByte();
        a.field_149020_k = v2.readInt();
        s0EPacketSpawnObject.pitch = v2.readInt();
        s0EPacketSpawnObject.entityId = a2.readInt();
        a.type = v0.readByte();
        a.yaw = v0.readByte();
        a.z = packetBuffer.readInt();
        if (a.z > 0) {
            S0EPacketSpawnObject s0EPacketSpawnObject3 = a;
            void v5 = a2;
            a.x = v5.readShort();
            s0EPacketSpawnObject3.speedZ = v5.readShort();
            s0EPacketSpawnObject3.y = a2.readShort();
        }
    }

    public void setY(int a) {
        a.y = a;
    }

    public void setZ(int a) {
        a.speedZ = a;
    }

    public S0EPacketSpawnObject(Entity a, int a2) {
        a3(a, a2, 0);
        S0EPacketSpawnObject a3;
    }

    public int getSpeedY() {
        S0EPacketSpawnObject a;
        return a.field_149020_k;
    }

    public int getSpeedZ() {
        S0EPacketSpawnObject a;
        return a.y;
    }

    public int getPitch() {
        S0EPacketSpawnObject a;
        return a.speedY;
    }

    public void setSpeedX(int a) {
        a.pitch = a;
    }

    public int getYaw() {
        S0EPacketSpawnObject a;
        return a.pitch;
    }

    public int getType() {
        S0EPacketSpawnObject a;
        return a.z;
    }

    public S0EPacketSpawnObject() {
        S0EPacketSpawnObject a;
    }

    public void setSpeedY(int a) {
        a.field_149020_k = a;
    }

    public int func_149009_m() {
        S0EPacketSpawnObject a;
        return a.speedX;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S0EPacketSpawnObject a2;
        a.handleSpawnObject(a2);
    }

    public void setSpeedZ(int a) {
        a.x = a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S0EPacketSpawnObject a2;
        PacketBuffer packetBuffer = a;
        S0EPacketSpawnObject s0EPacketSpawnObject = a2;
        packetBuffer.writeVarIntToBuffer(s0EPacketSpawnObject.speedX);
        S0EPacketSpawnObject s0EPacketSpawnObject2 = a2;
        packetBuffer.writeByte(s0EPacketSpawnObject.speedY);
        a.writeInt(s0EPacketSpawnObject2.field_149020_k);
        a.writeInt(a2.pitch);
        a.writeInt(a2.entityId);
        a.writeByte(a2.type);
        a.writeByte(a2.yaw);
        a.writeInt(a2.z);
        if (s0EPacketSpawnObject2.z > 0) {
            a.writeShort(a2.x);
            a.writeShort(a2.speedZ);
            a.writeShort(a2.y);
        }
    }

    public void func_149002_g(int a) {
        a.z = a;
    }

    public S0EPacketSpawnObject(Entity a, int a2, int a3) {
        S0EPacketSpawnObject a4;
        S0EPacketSpawnObject s0EPacketSpawnObject = a4;
        Entity entity = a;
        S0EPacketSpawnObject s0EPacketSpawnObject2 = a4;
        Entity entity2 = a;
        a4.speedX = a.getPortalCooldown();
        a4.field_149020_k = MathHelper.floor_double(entity2.lastTickPosX * 32.0);
        s0EPacketSpawnObject2.pitch = MathHelper.floor_double(entity2.motionY * 32.0);
        s0EPacketSpawnObject2.entityId = MathHelper.floor_double(a.posZ * 32.0);
        a4.type = MathHelper.floor_float(entity.stepHeight * 256.0f / 360.0f);
        s0EPacketSpawnObject.yaw = MathHelper.floor_float(entity.prevDistanceWalkedModified * 256.0f / 360.0f);
        s0EPacketSpawnObject.speedY = a2;
        a4.z = a3;
        if (a4.z > 0) {
            Entity entity3 = a;
            double a5 = entity3.posY;
            double a6 = entity3.motionZ;
            double a7 = entity3.prevPosX;
            double a8 = 3.9;
            if (a5 < -a8) {
                a5 = -a8;
            }
            if (a6 < -a8) {
                a6 = -a8;
            }
            if (a7 < -a8) {
                a7 = -a8;
            }
            if (a5 > a8) {
                a5 = a8;
            }
            if (a6 > a8) {
                a6 = a8;
            }
            if (a7 > a8) {
                a7 = a8;
            }
            S0EPacketSpawnObject s0EPacketSpawnObject3 = a4;
            s0EPacketSpawnObject3.x = (int)(a5 * 8000.0);
            s0EPacketSpawnObject3.speedZ = (int)(a6 * 8000.0);
            a4.y = (int)(a7 * 8000.0);
        }
    }
}

