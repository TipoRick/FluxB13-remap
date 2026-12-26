/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.server.S22PacketMultiBlockChange$BlockUpdateData;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.chunk.Chunk;

public class S22PacketMultiBlockChange
implements Packet {
    private ChunkCoordIntPair chunkPosCoord;
    private S22PacketMultiBlockChange$BlockUpdateData[] changedBlocks;

    public static ChunkCoordIntPair access$000(S22PacketMultiBlockChange a) {
        return a.chunkPosCoord;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        int a;
        void a2;
        S22PacketMultiBlockChange a3;
        S22PacketMultiBlockChange s22PacketMultiBlockChange = a3;
        S22PacketMultiBlockChange s22PacketMultiBlockChange2 = a3;
        s22PacketMultiBlockChange.chunkPosCoord = new ChunkCoordIntPair(a2.readInt(), a2.readInt());
        s22PacketMultiBlockChange.changedBlocks = new S22PacketMultiBlockChange$BlockUpdateData[packetBuffer.readVarIntFromBuffer()];
        int n = a = 0;
        while (n < a3.changedBlocks.length) {
            a3.changedBlocks[a++] = new S22PacketMultiBlockChange$BlockUpdateData(a3, a2.readShort(), (IBlockState)Block.BLOCK_STATE_IDS.getByValue(a2.readVarIntFromBuffer()));
            n = a;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        int n;
        S22PacketMultiBlockChange a;
        void a2;
        S22PacketMultiBlockChange s22PacketMultiBlockChange = this;
        void v1 = a2;
        packetBuffer.writeInt(s22PacketMultiBlockChange.chunkPosCoord.chunkXPos);
        v1.writeInt(a.chunkPosCoord.chunkZPos);
        v1.writeVarIntToBuffer(s22PacketMultiBlockChange.changedBlocks.length);
        S22PacketMultiBlockChange$BlockUpdateData[] s22PacketMultiBlockChange$BlockUpdateDataArray = a.changedBlocks;
        int n2 = a.changedBlocks.length;
        int n3 = n = 0;
        while (n3 < n2) {
            S22PacketMultiBlockChange$BlockUpdateData a3 = s22PacketMultiBlockChange$BlockUpdateDataArray[n];
            a2.writeShort(a3.func_180089_b());
            a2.writeVarIntToBuffer(Block.BLOCK_STATE_IDS.get(a3.getBlockState()));
            n3 = ++n;
        }
    }

    /*
     * WARNING - void declaration
     */
    public S22PacketMultiBlockChange(int n, short[] sArray, Chunk chunk) {
        int a;
        void a2;
        S22PacketMultiBlockChange a3;
        S22PacketMultiBlockChange s22PacketMultiBlockChange = a3;
        void v1 = a2;
        a3.chunkPosCoord = new ChunkCoordIntPair(v1.zPosition, v1.queuedLightChecks);
        a3.changedBlocks = new S22PacketMultiBlockChange$BlockUpdateData[n];
        int n2 = a = 0;
        while (n2 < a3.changedBlocks.length) {
            void a4;
            int n3 = a;
            S22PacketMultiBlockChange$BlockUpdateData s22PacketMultiBlockChange$BlockUpdateData = new S22PacketMultiBlockChange$BlockUpdateData(a3, (short)a4[a], (Chunk)a2);
            a3.changedBlocks[n3] = s22PacketMultiBlockChange$BlockUpdateData;
            n2 = ++a;
        }
    }

    public void processPacket(INetHandlerPlayClient a) {
        S22PacketMultiBlockChange a2;
        a.handleMultiBlockChange(a2);
    }

    public S22PacketMultiBlockChange$BlockUpdateData[] getChangedBlocks() {
        S22PacketMultiBlockChange a;
        return a.changedBlocks;
    }

    public S22PacketMultiBlockChange() {
        S22PacketMultiBlockChange a;
    }
}

