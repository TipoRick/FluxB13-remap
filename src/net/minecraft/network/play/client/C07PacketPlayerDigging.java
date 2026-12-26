/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class C07PacketPlayerDigging
implements Packet {
    private EnumFacing facing;
    private BlockPos position;
    private C07PacketPlayerDigging$Action status;

    public BlockPos getPosition() {
        C07PacketPlayerDigging a;
        return a.position;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C07PacketPlayerDigging a2;
        a.processPlayerDigging(a2);
    }

    public C07PacketPlayerDigging$Action getStatus() {
        C07PacketPlayerDigging a;
        return a.status;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C07PacketPlayerDigging a2;
        a2.status = (C07PacketPlayerDigging$Action)a.readEnumValue(C07PacketPlayerDigging$Action.class);
        C07PacketPlayerDigging c07PacketPlayerDigging = a2;
        c07PacketPlayerDigging.position = a.readBlockPos();
        c07PacketPlayerDigging.facing = EnumFacing.getHorizontal(a.readUnsignedByte());
    }

    /*
     * WARNING - void declaration
     */
    public C07PacketPlayerDigging(C07PacketPlayerDigging$Action c07PacketPlayerDigging$Action, BlockPos blockPos, EnumFacing enumFacing) {
        void a;
        void a2;
        C07PacketPlayerDigging a3;
        C07PacketPlayerDigging c07PacketPlayerDigging = a3;
        a3.status = a2;
        c07PacketPlayerDigging.position = a;
        c07PacketPlayerDigging.facing = enumFacing;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        C07PacketPlayerDigging a;
        void a2;
        void v0 = a2;
        C07PacketPlayerDigging c07PacketPlayerDigging = a;
        a2.writeEnumValue(c07PacketPlayerDigging.status);
        v0.writeBlockPos(c07PacketPlayerDigging.position);
        v0.writeByte(this.facing.getFrontOffsetY());
    }

    public EnumFacing getFacing() {
        C07PacketPlayerDigging a;
        return a.facing;
    }

    public C07PacketPlayerDigging() {
        C07PacketPlayerDigging a;
    }
}

