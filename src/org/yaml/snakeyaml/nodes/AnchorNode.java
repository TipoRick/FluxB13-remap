/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.nodes;

import com.darkmagician6.eventapi.events.callables.EventCancellable;
import net.minecraft.block.Block;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class AnchorNode
extends EventCancellable {
    public BlockPos blockPos;
    public AxisAlignedBB axisAlignedBB;
    public Block block;

    public void setBlockPos(BlockPos a) {
        a.blockPos = a;
    }

    public void setAxisAlignedBB(AxisAlignedBB a) {
        a.axisAlignedBB = a;
    }

    /*
     * WARNING - void declaration
     */
    public AnchorNode(Block block, BlockPos blockPos, AxisAlignedBB axisAlignedBB) {
        void a;
        void a2;
        AnchorNode a3;
        AnchorNode anchorNode = a3;
        a3.block = a2;
        anchorNode.blockPos = a;
        anchorNode.axisAlignedBB = axisAlignedBB;
    }

    public AxisAlignedBB getAxisAlignedBB() {
        AnchorNode a;
        return a.axisAlignedBB;
    }

    public Block getBlock() {
        AnchorNode a;
        return a.block;
    }

    public BlockPos getBlockPos() {
        AnchorNode a;
        return a.blockPos;
    }

    public void setBlock(Block a) {
        a.block = a;
    }
}

