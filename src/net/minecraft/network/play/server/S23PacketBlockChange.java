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
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class S23PacketBlockChange
implements Packet {
    private IBlockState blockState;
    private BlockPos blockPosition;

    /*
     * WARNING - void declaration
     */
    public S23PacketBlockChange(World world, BlockPos blockPos) {
        void a;
        S23PacketBlockChange a2;
        S23PacketBlockChange s23PacketBlockChange = a2;
        s23PacketBlockChange.blockPosition = a;
        s23PacketBlockChange.blockState = world.getBlockState((BlockPos)a);
    }

    public BlockPos getBlockPosition() {
        S23PacketBlockChange a;
        return a.blockPosition;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S23PacketBlockChange a2;
        PacketBuffer packetBuffer = a;
        packetBuffer.writeBlockPos(a2.blockPosition);
        packetBuffer.writeVarIntToBuffer(Block.BLOCK_STATE_IDS.get(a2.blockState));
    }

    public IBlockState getBlockState() {
        S23PacketBlockChange a;
        return a.blockState;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S23PacketBlockChange a2;
        S23PacketBlockChange s23PacketBlockChange = a2;
        s23PacketBlockChange.blockPosition = a.readBlockPos();
        s23PacketBlockChange.blockState = (IBlockState)Block.BLOCK_STATE_IDS.getByValue(a.readVarIntFromBuffer());
    }

    public S23PacketBlockChange() {
        S23PacketBlockChange a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S23PacketBlockChange a2;
        a.handleBlockChange(a2);
    }
}

