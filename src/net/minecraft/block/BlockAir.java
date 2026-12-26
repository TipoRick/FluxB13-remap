/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockAir
extends Block {
    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public void dropBlockAsItemWithChance(World a, BlockPos a2, IBlockState a3, float a4, int a5) {
    }

    @Override
    public int getRenderType() {
        return -1;
    }

    @Override
    public boolean isReplaceable(World a, BlockPos a2) {
        return true;
    }

    public BlockAir() {
        super(Material.clay);
        BlockAir a;
    }

    @Override
    public boolean canCollideCheck(IBlockState a, boolean a2) {
        return false;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World a, BlockPos a2, IBlockState a3) {
        return null;
    }
}

