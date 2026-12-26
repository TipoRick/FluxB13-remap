/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;

public class BlockCompressedPowered
extends Block {
    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public int getWeakPower(IBlockAccess a, BlockPos a2, IBlockState a3, EnumFacing a4) {
        return 15;
    }

    public BlockCompressedPowered(Material a, MapColor a2) {
        super(a, a2);
        BlockCompressedPowered a3;
    }
}

