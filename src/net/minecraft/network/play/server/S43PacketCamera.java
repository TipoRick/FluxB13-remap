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

public class S43PacketCamera
implements Packet {
    public int entityId;

    public Entity getEntity(World a) {
        S43PacketCamera a2;
        return a.getEntityByID(a2.entityId);
    }

    public S43PacketCamera() {
        S43PacketCamera a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S43PacketCamera a2;
        a.writeVarIntToBuffer(a2.entityId);
    }

    public S43PacketCamera(Entity entity) {
        S43PacketCamera a;
        a.entityId = entity.getPortalCooldown();
    }

    public void processPacket(INetHandlerPlayClient a) {
        S43PacketCamera a2;
        a.handleCamera(a2);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        a.entityId = a.readVarIntFromBuffer();
    }
}

