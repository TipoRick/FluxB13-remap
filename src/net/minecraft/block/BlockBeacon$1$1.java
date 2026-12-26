/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockBeacon$1;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.util.BlockPos;

public class BlockBeacon$1$1
implements Runnable {
    public final BlockPos field_180369_a;
    public final BlockBeacon$1 field_180368_b;

    /*
     * WARNING - void declaration
     */
    public BlockBeacon$1$1(BlockBeacon$1 var1_1, BlockPos blockPos) {
        BlockBeacon$1$1 a;
        void a2;
        a.field_180368_b = a2;
        a.field_180369_a = blockPos;
    }

    @Override
    public void run() {
        BlockBeacon$1$1 a;
        TileEntity a2 = a.field_180368_b.field_180358_a.getTileEntity(a.field_180369_a);
        if (a2 instanceof TileEntityBeacon) {
            ((TileEntityBeacon)a2)();
            a.field_180368_b.field_180358_a.addBlockEvent(a.field_180369_a, Blocks.beacon, 1, 0);
        }
    }
}

