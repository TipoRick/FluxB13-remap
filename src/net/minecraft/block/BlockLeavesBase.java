/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;

public class BlockLeavesBase
extends Block {
    public boolean fancyGraphics;

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public BlockLeavesBase(Material material, boolean bl) {
        super((Material)a);
        void a;
        BlockLeavesBase a2;
        a2.fancyGraphics = bl;
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess a, BlockPos a2, EnumFacing a3) {
        BlockLeavesBase a4;
        if (!a4.fancyGraphics && a.getBlockState(a2).getBlock() == a4) {
            return false;
        }
        return super.shouldSideBeRendered(a, a2, a3);
    }
}

