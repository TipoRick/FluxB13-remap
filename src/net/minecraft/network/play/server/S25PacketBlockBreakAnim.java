/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S25PacketBlockBreakAnim
implements Packet {
    private int breakerId;
    private int progress;
    private BlockPos position;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S25PacketBlockBreakAnim a;
        void a2;
        void v0 = a2;
        S25PacketBlockBreakAnim s25PacketBlockBreakAnim = a;
        a2.writeVarIntToBuffer(s25PacketBlockBreakAnim.progress);
        v0.writeBlockPos(s25PacketBlockBreakAnim.position);
        v0.writeByte(this.breakerId);
    }

    /*
     * WARNING - void declaration
     */
    public S25PacketBlockBreakAnim(int n, BlockPos blockPos, int n2) {
        void a;
        void a2;
        S25PacketBlockBreakAnim a3;
        S25PacketBlockBreakAnim s25PacketBlockBreakAnim = a3;
        a3.progress = a2;
        s25PacketBlockBreakAnim.position = a;
        s25PacketBlockBreakAnim.breakerId = n2;
    }

    public S25PacketBlockBreakAnim() {
        S25PacketBlockBreakAnim a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S25PacketBlockBreakAnim a2;
        a.handleBlockBreakAnim(a2);
    }

    public int getBreakerId() {
        S25PacketBlockBreakAnim a;
        return a.progress;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S25PacketBlockBreakAnim a2;
        S25PacketBlockBreakAnim s25PacketBlockBreakAnim = a2;
        void v1 = a;
        a2.progress = v1.readVarIntFromBuffer();
        s25PacketBlockBreakAnim.position = v1.readBlockPos();
        s25PacketBlockBreakAnim.breakerId = packetBuffer.readUnsignedByte();
    }

    public BlockPos getPosition() {
        S25PacketBlockBreakAnim a;
        return a.position;
    }

    public int getProgress() {
        S25PacketBlockBreakAnim a;
        return a.breakerId;
    }
}

