/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockBarrier
extends Block {
    @Override
    public void dropBlockAsItemWithChance(World a, BlockPos a2, IBlockState a3, float a4, int a5) {
    }

    @Override
    public int getRenderType() {
        return -1;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public float getAmbientOcclusionLightValue() {
        return 1.0f;
    }

    public BlockBarrier() {
        BlockBarrier a;
        BlockBarrier blockBarrier = a;
        super(Material.wood);
        blockBarrier.setBlockUnbreakable();
        a.setResistance(6000001.0f);
        a.disableStats();
        a.translucent = true;
    }
}

