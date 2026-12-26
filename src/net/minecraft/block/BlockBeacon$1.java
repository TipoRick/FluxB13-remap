/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockBeacon$1$1;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;

public final class BlockBeacon$1
implements Runnable {
    public final BlockPos field_180357_b;
    public final World field_180358_a;

    @Override
    public void run() {
        int a;
        BlockBeacon$1 a2;
        BlockBeacon$1 blockBeacon$1 = a2;
        Chunk a3 = this.field_180358_a.getChunkFromBlockCoords(blockBeacon$1.field_180357_b);
        int n = a = blockBeacon$1.field_180357_b.getX() - 1;
        while (n >= 0) {
            BlockPos a4 = new BlockPos(a2.field_180357_b.getY(), a, a2.field_180357_b.getZ());
            if (!a3.canSeeSky(a4)) {
                return;
            }
            if (a2.field_180358_a.getBlockState(a4).getBlock() == Blocks.beacon) {
                ((WorldServer)a2.field_180358_a).addScheduledTask(new BlockBeacon$1$1(a2, a4));
            }
            n = --a;
        }
    }

    public BlockBeacon$1(World world, BlockPos blockPos) {
        BlockBeacon$1 a;
        a.field_180358_a = world;
        a.field_180357_b = blockPos;
    }
}

