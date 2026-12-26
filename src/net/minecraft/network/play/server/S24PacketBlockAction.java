/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S24PacketBlockAction
implements Packet {
    private Block block;
    private BlockPos blockPosition;
    private int instrument;
    private int pitch;

    /*
     * WARNING - void declaration
     */
    public S24PacketBlockAction(BlockPos blockPos, Block block, int n, int n2) {
        void a;
        void a2;
        void a3;
        S24PacketBlockAction a4;
        S24PacketBlockAction s24PacketBlockAction = a4;
        S24PacketBlockAction s24PacketBlockAction2 = a4;
        s24PacketBlockAction2.blockPosition = a3;
        s24PacketBlockAction2.instrument = a2;
        s24PacketBlockAction.pitch = a;
        s24PacketBlockAction.block = block;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S24PacketBlockAction a;
        void a2;
        void v0 = a2;
        v0.writeBlockPos(a.blockPosition);
        v0.writeByte(this.instrument);
        a2.writeByte(a.pitch);
        a2.writeVarIntToBuffer(Block.getIdFromBlock(a.block) & 0xFFF);
    }

    public S24PacketBlockAction() {
        S24PacketBlockAction a;
    }

    public BlockPos getBlockPosition() {
        S24PacketBlockAction a;
        return a.blockPosition;
    }

    public int getData1() {
        S24PacketBlockAction a;
        return a.instrument;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S24PacketBlockAction a2;
        a.handleBlockAction(a2);
    }

    public int getData2() {
        S24PacketBlockAction a;
        return a.pitch;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S24PacketBlockAction a2;
        S24PacketBlockAction s24PacketBlockAction = a2;
        void v1 = a;
        a2.blockPosition = a.readBlockPos();
        a2.instrument = v1.readUnsignedByte();
        s24PacketBlockAction.pitch = v1.readUnsignedByte();
        s24PacketBlockAction.block = Block.getBlockById(packetBuffer.readVarIntFromBuffer() & 0xFFF);
    }

    public Block getBlockType() {
        S24PacketBlockAction a;
        return a.block;
    }
}

