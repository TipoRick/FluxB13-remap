/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.C02PacketUseEntity$Action;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class C02PacketUseEntity
implements Packet {
    private C02PacketUseEntity$Action action;
    private int entityId;
    private Vec3 hitVec;

    public C02PacketUseEntity() {
        C02PacketUseEntity a;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C02PacketUseEntity a2;
        a.processUseEntity(a2);
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C02PacketUseEntity a2;
        C02PacketUseEntity c02PacketUseEntity = a2;
        a.writeVarIntToBuffer(a2.entityId);
        a.writeEnumValue(c02PacketUseEntity.action);
        if (c02PacketUseEntity.action == C02PacketUseEntity$Action.INTERACT_AT) {
            a.writeFloat((float)a2.hitVec.zCoord);
            a.writeFloat((float)a2.hitVec.yCoord);
            a.writeFloat((float)a2.hitVec.xCoord);
        }
    }

    public Vec3 getHitVec() {
        C02PacketUseEntity a;
        return a.hitVec;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C02PacketUseEntity a2;
        C02PacketUseEntity c02PacketUseEntity = a2;
        c02PacketUseEntity.entityId = a.readVarIntFromBuffer();
        c02PacketUseEntity.action = (C02PacketUseEntity$Action)packetBuffer.readEnumValue(C02PacketUseEntity$Action.class);
        if (a2.action == C02PacketUseEntity$Action.INTERACT_AT) {
            C02PacketUseEntity c02PacketUseEntity2 = a2;
            c02PacketUseEntity2.hitVec = new Vec3(a.readFloat(), a.readFloat(), a.readFloat());
        }
    }

    /*
     * WARNING - void declaration
     */
    public C02PacketUseEntity(Entity entity, C02PacketUseEntity$Action c02PacketUseEntity$Action) {
        void a;
        C02PacketUseEntity a2;
        C02PacketUseEntity c02PacketUseEntity = a2;
        c02PacketUseEntity.entityId = a.getPortalCooldown();
        c02PacketUseEntity.action = c02PacketUseEntity$Action;
    }

    public Entity getEntityFromWorld(World a) {
        C02PacketUseEntity a2;
        return a.getEntityByID(a2.entityId);
    }

    /*
     * WARNING - void declaration
     */
    public C02PacketUseEntity(Entity entity, Vec3 vec3) {
        a2((Entity)a, C02PacketUseEntity$Action.INTERACT_AT);
        void a;
        C02PacketUseEntity a2;
        a2.hitVec = vec3;
    }

    public C02PacketUseEntity$Action getAction() {
        C02PacketUseEntity a;
        return a.action;
    }
}

