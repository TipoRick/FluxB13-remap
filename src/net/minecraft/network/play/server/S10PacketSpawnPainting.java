/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityPainting$EnumArt;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class S10PacketSpawnPainting
implements Packet {
    private EnumFacing facing;
    private String title;
    private int entityID;
    private BlockPos position;

    /*
     * WARNING - void declaration
     */
    public S10PacketSpawnPainting(EntityPainting entityPainting) {
        void a;
        S10PacketSpawnPainting a2;
        S10PacketSpawnPainting s10PacketSpawnPainting = a2;
        void v1 = a;
        a2.entityID = a.getPortalCooldown();
        a2.position = v1.getHangingPosition();
        s10PacketSpawnPainting.facing = v1.facingDirection;
        s10PacketSpawnPainting.title = entityPainting.art.title;
    }

    public BlockPos getPosition() {
        S10PacketSpawnPainting a;
        return a.position;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S10PacketSpawnPainting a2;
        S10PacketSpawnPainting s10PacketSpawnPainting = a2;
        void v1 = a;
        a2.entityID = a.readVarIntFromBuffer();
        a2.title = v1.readStringFromBuffer(EntityPainting$EnumArt.field_180001_A);
        s10PacketSpawnPainting.position = v1.readBlockPos();
        s10PacketSpawnPainting.facing = EnumFacing.getFront(packetBuffer.readUnsignedByte());
    }

    public void processPacket(INetHandlerPlayClient a) {
        S10PacketSpawnPainting a2;
        a.handleSpawnPainting(a2);
    }

    public EnumFacing getFacing() {
        S10PacketSpawnPainting a;
        return a.facing;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S10PacketSpawnPainting a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.entityID);
        v0.writeString(this.title);
        void v1 = a2;
        v1.writeBlockPos(a.position);
        v1.writeByte(a.facing.getIndex());
    }

    public String getTitle() {
        S10PacketSpawnPainting a;
        return a.title;
    }

    public int getEntityID() {
        S10PacketSpawnPainting a;
        return a.entityID;
    }

    public S10PacketSpawnPainting() {
        S10PacketSpawnPainting a;
    }
}

