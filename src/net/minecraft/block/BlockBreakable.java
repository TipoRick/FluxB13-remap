/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;

public class BlockBreakable
extends Block {
    private boolean ignoreSimilarity;

    public BlockBreakable(Material a, boolean a2) {
        BlockBreakable a3;
        Material material = a;
        a3(material, a2, material.getMaterialMapColor());
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess a, BlockPos a2, EnumFacing a3) {
        BlockBreakable a4;
        IBlockState a5 = a.getBlockState(a2);
        Block a6 = a5.getBlock();
        if (a4 == Blocks.rail || a4 == Blocks.stained_glass) {
            if (a.getBlockState(a2.offset(a3.rotateX())) != a5) {
                return true;
            }
            if (a6 == a4) {
                return false;
            }
        }
        if (!a4.ignoreSimilarity && a6 == a4) {
            return false;
        }
        return super.shouldSideBeRendered(a, a2, a3);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public BlockBreakable(Material material, boolean bl, MapColor mapColor) {
        super((Material)a2, (MapColor)a);
        void a;
        void a2;
        BlockBreakable a3;
        a3.ignoreSimilarity = bl;
    }
}

