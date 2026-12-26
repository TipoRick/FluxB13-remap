/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBanner;
import net.minecraft.block.BlockCocoa$1;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockBanner$BlockBannerHanging
extends BlockBanner {
    @Override
    public BlockState createBlockState() {
        BlockBanner$BlockBannerHanging a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = FACING;
        return new BlockState(a, iPropertyArray);
    }

    public BlockBanner$BlockBannerHanging() {
        BlockBanner$BlockBannerHanging a;
        BlockBanner$BlockBannerHanging blockBanner$BlockBannerHanging = a;
        blockBanner$BlockBannerHanging.setDefaultState(blockBanner$BlockBannerHanging.blockState.getBaseState().withProperty(FACING, (Comparable)((Object)EnumFacing.WEST)));
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockBanner$BlockBannerHanging a3;
        EnumFacing a4 = (EnumFacing)((Object)a.getBlockState(a2).getValue(FACING));
        float a5 = 0.0f;
        float a6 = 0.78125f;
        float a7 = 0.0f;
        float a8 = 1.0f;
        float a9 = 0.125f;
        a3.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        switch (BlockCocoa$1.field_180415_a[a4.ordinal()]) {
            default: {
                a3.setBlockBounds(a7, a5, 1.0f - a9, a8, a6, 1.0f);
                return;
            }
            case 2: {
                a3.setBlockBounds(a7, a5, 0.0f, a8, a6, a9);
                return;
            }
            case 3: {
                a3.setBlockBounds(1.0f - a9, a5, a7, 1.0f, a6, a8);
                return;
            }
            case 4: 
        }
        a3.setBlockBounds(0.0f, a5, a7, a9, a6, a8);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockBanner$BlockBannerHanging a2;
        EnumFacing a3 = EnumFacing.getHorizontal(a);
        if (a3.getAxis() == EnumFacing$Axis.Z) {
            a3 = EnumFacing.WEST;
        }
        return a2.getDefaultState().withProperty(FACING, (Comparable)((Object)a3));
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockBanner$BlockBannerHanging a5;
        EnumFacing a6 = (EnumFacing)((Object)a3.getValue(FACING));
        if (!a.getBlockState(a2.offset(a6.rotateX())).getBlock().getMaterial().getCanBurn()) {
            World world = a;
            a5.dropBlockAsItem(world, a2, a3, 0);
            world.canLightningStrike(a2);
        }
        super.onNeighborBlockChange(a, a2, a3, a4);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((EnumFacing)((Object)a.getValue(FACING))).getFrontOffsetY();
    }
}

