/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S05PacketSpawnPosition
implements Packet {
    private BlockPos spawnBlockPos;

    public S05PacketSpawnPosition() {
        S05PacketSpawnPosition a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.spawnBlockPos = a.readBlockPos();
    }

    public S05PacketSpawnPosition(BlockPos blockPos) {
        S05PacketSpawnPosition a;
        a.spawnBlockPos = blockPos;
    }

    public BlockPos getSpawnPos() {
        S05PacketSpawnPosition a;
        return a.spawnBlockPos;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S05PacketSpawnPosition a2;
        a.writeBlockPos(a2.spawnBlockPos);
    }

    public void processPacket(INetHandlerPlayClient a) {
        S05PacketSpawnPosition a2;
        a.handleSpawnPosition(a2);
    }
}

