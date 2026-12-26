/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.World;

public class S49PacketUpdateEntityNBT
implements Packet {
    private int entityId;
    private NBTTagCompound tagCompound;

    public void processPacket(INetHandlerPlayClient a) {
        S49PacketUpdateEntityNBT a2;
        a.handleEntityNBT(a2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S49PacketUpdateEntityNBT a2;
        S49PacketUpdateEntityNBT s49PacketUpdateEntityNBT = a2;
        s49PacketUpdateEntityNBT.entityId = a.readVarIntFromBuffer();
        s49PacketUpdateEntityNBT.tagCompound = packetBuffer.readNBTTagCompoundFromBuffer();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S49PacketUpdateEntityNBT a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.entityId);
        v0.writeNBTTagCompoundToBuffer(this.tagCompound);
    }

    public S49PacketUpdateEntityNBT() {
        S49PacketUpdateEntityNBT a;
    }

    public NBTTagCompound getTagCompound() {
        S49PacketUpdateEntityNBT a;
        return a.tagCompound;
    }

    /*
     * WARNING - void declaration
     */
    public S49PacketUpdateEntityNBT(int n, NBTTagCompound nBTTagCompound) {
        void a;
        S49PacketUpdateEntityNBT a2;
        S49PacketUpdateEntityNBT s49PacketUpdateEntityNBT = a2;
        s49PacketUpdateEntityNBT.entityId = a;
        s49PacketUpdateEntityNBT.tagCompound = nBTTagCompound;
    }

    public Entity getEntity(World a) {
        S49PacketUpdateEntityNBT a2;
        return a.getEntityByID(a2.entityId);
    }
}

