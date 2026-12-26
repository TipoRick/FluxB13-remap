/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S36PacketSignEditorOpen
implements Packet {
    private BlockPos signPosition;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.signPosition = a.readBlockPos();
    }

    public BlockPos getSignPosition() {
        S36PacketSignEditorOpen a;
        return a.signPosition;
    }

    public S36PacketSignEditorOpen(BlockPos blockPos) {
        S36PacketSignEditorOpen a;
        a.signPosition = blockPos;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S36PacketSignEditorOpen a2;
        a.handleSignEditorOpen(a2);
    }

    public S36PacketSignEditorOpen() {
        S36PacketSignEditorOpen a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S36PacketSignEditorOpen a2;
        a.writeBlockPos(a2.signPosition);
    }
}

