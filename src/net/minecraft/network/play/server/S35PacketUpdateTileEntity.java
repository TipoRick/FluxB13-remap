/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S35PacketUpdateTileEntity
implements Packet {
    private BlockPos blockPos;
    private int metadata;
    private NBTTagCompound nbt;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S35PacketUpdateTileEntity a2;
        S35PacketUpdateTileEntity s35PacketUpdateTileEntity = a2;
        void v1 = a;
        a2.blockPos = v1.readBlockPos();
        s35PacketUpdateTileEntity.metadata = v1.readUnsignedByte();
        s35PacketUpdateTileEntity.nbt = packetBuffer.readNBTTagCompoundFromBuffer();
    }

    public NBTTagCompound getNbtCompound() {
        S35PacketUpdateTileEntity a;
        return a.nbt;
    }

    /*
     * WARNING - void declaration
     */
    public S35PacketUpdateTileEntity(BlockPos blockPos, int n, NBTTagCompound nBTTagCompound) {
        void a;
        void a2;
        S35PacketUpdateTileEntity a3;
        S35PacketUpdateTileEntity s35PacketUpdateTileEntity = a3;
        a3.blockPos = a2;
        s35PacketUpdateTileEntity.metadata = a;
        s35PacketUpdateTileEntity.nbt = nBTTagCompound;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S35PacketUpdateTileEntity a;
        void a2;
        void v0 = a2;
        v0.writeBlockPos(a.blockPos);
        v0.writeByte((byte)this.metadata);
        a2.writeNBTTagCompoundToBuffer(a.nbt);
    }

    public BlockPos getPos() {
        S35PacketUpdateTileEntity a;
        return a.blockPos;
    }

    public S35PacketUpdateTileEntity() {
        S35PacketUpdateTileEntity a;
    }

    public int getTileEntityType() {
        S35PacketUpdateTileEntity a;
        return a.metadata;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S35PacketUpdateTileEntity a2;
        a.handleUpdateTileEntity(a2);
    }
}

