/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class S0APacketUseBed
implements Packet {
    private BlockPos bedPos;
    private int playerID;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S0APacketUseBed a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.playerID);
        v0.writeBlockPos(this.bedPos);
    }

    public EntityPlayer getPlayer(World a) {
        S0APacketUseBed a2;
        return (EntityPlayer)a.getEntityByID(a2.playerID);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S0APacketUseBed a2;
        S0APacketUseBed s0APacketUseBed = a2;
        s0APacketUseBed.playerID = a.readVarIntFromBuffer();
        s0APacketUseBed.bedPos = packetBuffer.readBlockPos();
    }

    public void processPacket(INetHandlerPlayClient a) {
        S0APacketUseBed a2;
        a.handleUseBed(a2);
    }

    /*
     * WARNING - void declaration
     */
    public S0APacketUseBed(EntityPlayer entityPlayer, BlockPos blockPos) {
        void a;
        S0APacketUseBed a2;
        S0APacketUseBed s0APacketUseBed = a2;
        s0APacketUseBed.playerID = a.getPortalCooldown();
        s0APacketUseBed.bedPos = blockPos;
    }

    public BlockPos getBedPosition() {
        S0APacketUseBed a;
        return a.bedPos;
    }

    public S0APacketUseBed() {
        S0APacketUseBed a;
    }
}

