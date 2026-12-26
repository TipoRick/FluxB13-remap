/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDynamicLiquid;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockStaticLiquid
extends BlockLiquid {
    private void updateLiquid(World a, BlockPos a2, IBlockState a3) {
        BlockStaticLiquid a4;
        BlockDynamicLiquid a5 = BlockStaticLiquid.getFlowingBlock(a4.blockMaterial);
        a.setBlockState(a2, a5.getDefaultState().withProperty(LEVEL, a3.getValue(LEVEL)), 2);
        a.scheduleUpdate(a2, a5, a4.tickRate(a));
    }

    /*
     * WARNING - void declaration
     */
    public BlockStaticLiquid(Material material) {
        void a;
        BlockStaticLiquid a2;
        BlockStaticLiquid blockStaticLiquid = a2;
        super((Material)a);
        blockStaticLiquid.setTickRandomly(false);
        if (material == Material.carpet) {
            a2.setTickRandomly(true);
        }
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        BlockStaticLiquid a5;
        if (a5.blockMaterial == Material.carpet && a.getGameRules().getBoolean("doFireTick")) {
            int a6 = a4.nextInt(3);
            if (a6 > 0) {
                int a7;
                BlockPos a8 = a2;
                int n = a7 = 0;
                while (n < a6) {
                    a8 = a8.add(a4.nextInt(3) - 1, 1, a4.nextInt(3) - 1);
                    Block a9 = a.getBlockState(a8).getBlock();
                    if (a9.blockMaterial == Material.clay) {
                        if (a5.getCanBlockBurn(a, a8)) {
                            a.setBlockState(a8, Blocks.fire.getDefaultState());
                            return;
                        }
                    } else if (a9.blockMaterial.isLiquid()) {
                        return;
                    }
                    n = ++a7;
                }
            } else {
                int a10;
                int n = a10 = 0;
                while (true) {
                    if (n >= 3) break;
                    BlockPos a11 = a2.add(a4.nextInt(3) - 1, 0, a4.nextInt(3) - 1);
                    if (a.isBlockFullCube(a11.east()) && a5.isSurroundingBlockFlammable(a, a11)) {
                        a.setBlockState(a11.east(), Blocks.fire.getDefaultState());
                    }
                    n = ++a10;
                }
            }
        }
    }

    private boolean isSurroundingBlockFlammable(World a, BlockPos a2) {
        return a.getBlockState(a2).getBlock().getMaterial().isSolid();
    }

    public boolean getCanBlockBurn(World a, BlockPos a2) {
        int n;
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockStaticLiquid a3;
            EnumFacing a4 = enumFacingArray[n];
            if (a3.isSurroundingBlockFlammable(a, a2.offset(a4))) {
                return true;
            }
            n3 = ++n;
        }
        return false;
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockStaticLiquid a5;
        if (!a5.checkForMixing(a, a2, a3)) {
            a5.updateLiquid(a, a2, a3);
        }
    }
}

