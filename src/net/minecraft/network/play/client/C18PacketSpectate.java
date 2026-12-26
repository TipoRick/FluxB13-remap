/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.world.WorldServer;

public class C18PacketSpectate
implements Packet {
    private UUID id;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.id = a.readUuid();
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        C18PacketSpectate a2;
        a.writeUuid(a2.id);
    }

    public Entity getEntity(WorldServer a) {
        C18PacketSpectate a2;
        return a.getEntityFromUuid(a2.id);
    }

    public C18PacketSpectate() {
        C18PacketSpectate a;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C18PacketSpectate a2;
        a.handleSpectate(a2);
    }

    public C18PacketSpectate(UUID uUID) {
        C18PacketSpectate a;
        a.id = uUID;
    }
}

