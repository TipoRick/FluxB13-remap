/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import net.minecraft.block.state.IBlockState;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;

public class S22PacketMultiBlockChange$BlockUpdateData {
    private final short chunkPosCrammed;
    public final S22PacketMultiBlockChange field_180093_a;
    private final IBlockState blockState;

    public IBlockState getBlockState() {
        S22PacketMultiBlockChange$BlockUpdateData a;
        return a.blockState;
    }

    /*
     * WARNING - void declaration
     */
    public S22PacketMultiBlockChange$BlockUpdateData(S22PacketMultiBlockChange s22PacketMultiBlockChange, short s, Chunk chunk) {
        void a;
        S22PacketMultiBlockChange$BlockUpdateData a2;
        void a3;
        a2.field_180093_a = a3;
        a2.chunkPosCrammed = a;
        a2.blockState = chunk.getBlockState(a2.getPos());
    }

    public BlockPos getPos() {
        S22PacketMultiBlockChange$BlockUpdateData a;
        return new BlockPos(S22PacketMultiBlockChange.access$000(a.field_180093_a).getBlock(a.chunkPosCrammed >> 12 & 0xF, a.chunkPosCrammed & 0xFF, a.chunkPosCrammed >> 8 & 0xF));
    }

    public short func_180089_b() {
        S22PacketMultiBlockChange$BlockUpdateData a;
        return a.chunkPosCrammed;
    }

    /*
     * WARNING - void declaration
     */
    public S22PacketMultiBlockChange$BlockUpdateData(S22PacketMultiBlockChange s22PacketMultiBlockChange, short s, IBlockState iBlockState) {
        void a;
        void a2;
        S22PacketMultiBlockChange$BlockUpdateData a3;
        S22PacketMultiBlockChange$BlockUpdateData s22PacketMultiBlockChange$BlockUpdateData = a3;
        a3.field_180093_a = a2;
        s22PacketMultiBlockChange$BlockUpdateData.chunkPosCrammed = a;
        s22PacketMultiBlockChange$BlockUpdateData.blockState = iBlockState;
    }
}

