/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockSourceImpl
implements IBlockSource {
    private final BlockPos pos;
    private final World worldObj;

    @Override
    public World getWorld() {
        BlockSourceImpl a;
        return a.worldObj;
    }

    @Override
    public BlockPos getBlockPos() {
        BlockSourceImpl a;
        return a.pos;
    }

    @Override
    public double getX() {
        BlockSourceImpl a;
        return (double)a.pos.getZ() + 0.5;
    }

    @Override
    public int getBlockMetadata() {
        BlockSourceImpl a;
        BlockSourceImpl blockSourceImpl = a;
        IBlockState a2 = blockSourceImpl.worldObj.getBlockState(blockSourceImpl.pos);
        return a2.getBlock().getStateId(a2);
    }

    @Override
    public double getY() {
        BlockSourceImpl a;
        return (double)a.pos.getX() + 0.5;
    }

    @Override
    public TileEntity getBlockTileEntity() {
        BlockSourceImpl a;
        BlockSourceImpl blockSourceImpl = a;
        return blockSourceImpl.worldObj.getTileEntity(blockSourceImpl.pos);
    }

    /*
     * WARNING - void declaration
     */
    public BlockSourceImpl(World world, BlockPos blockPos) {
        void a;
        BlockSourceImpl a2;
        BlockSourceImpl blockSourceImpl = a2;
        blockSourceImpl.worldObj = a;
        blockSourceImpl.pos = blockPos;
    }

    @Override
    public double getZ() {
        BlockSourceImpl a;
        return (double)a.pos.getY() + 0.5;
    }
}

