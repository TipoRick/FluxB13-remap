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

public class S14PacketEntity
implements Packet {
    public byte posX;
    public int entityId;
    public boolean onGround;
    public byte posY;
    public byte posZ;
    public byte yaw;
    public byte pitch;
    public boolean field_149069_g;

    public byte func_149062_c() {
        S14PacketEntity a;
        return a.pitch;
    }

    public byte func_149061_d() {
        S14PacketEntity a;
        return a.posZ;
    }

    public byte func_149064_e() {
        S14PacketEntity a;
        return a.yaw;
    }

    public boolean func_149060_h() {
        S14PacketEntity a;
        return a.onGround;
    }

    public boolean getOnGround() {
        S14PacketEntity a;
        return a.field_149069_g;
    }

    public byte func_149066_f() {
        S14PacketEntity a;
        return a.posY;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.entityId = a.readVarIntFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S14PacketEntity a2;
        a.writeVarIntToBuffer(a2.entityId);
    }

    public byte func_149063_g() {
        S14PacketEntity a;
        return a.posX;
    }

    public S14PacketEntity(int n) {
        S14PacketEntity a;
        a.entityId = n;
    }

    public String toString() {
        S14PacketEntity a;
        return new StringBuilder().insert(0, "Entity_").append(super.toString()).toString();
    }

    public S14PacketEntity() {
        S14PacketEntity a;
    }

    public Entity getEntity(World a) {
        S14PacketEntity a2;
        return a.getEntityByID(a2.entityId);
    }

    public void processPacket(INetHandlerPlayClient a) {
        S14PacketEntity a2;
        a.handleEntityMovement(a2);
    }
}

