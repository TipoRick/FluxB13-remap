/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.dispenser;

import net.minecraft.dispenser.ILocatableSource;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;

public interface IBlockSource
extends ILocatableSource {
    public TileEntity getBlockTileEntity();

    public int getBlockMetadata();

    @Override
    public double getX();

    @Override
    public double getY();

    public BlockPos getBlockPos();

    @Override
    public double getZ();
}

