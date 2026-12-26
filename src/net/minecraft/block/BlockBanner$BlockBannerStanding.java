/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBanner;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockBanner$BlockBannerStanding
extends BlockBanner {
    @Override
    public int getMetaFromState(IBlockState a) {
        return (Integer)a.getValue(ROTATION);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockBanner$BlockBannerStanding a2;
        return a2.getDefaultState().withProperty(ROTATION, Integer.valueOf(a));
    }

    public BlockBanner$BlockBannerStanding() {
        BlockBanner$BlockBannerStanding a;
        BlockBanner$BlockBannerStanding blockBanner$BlockBannerStanding = a;
        blockBanner$BlockBannerStanding.setDefaultState(blockBanner$BlockBannerStanding.blockState.getBaseState().withProperty(ROTATION, Integer.valueOf(0)));
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockBanner$BlockBannerStanding a5;
        if (!a.getBlockState(a2.up()).getBlock().getMaterial().getCanBurn()) {
            World world = a;
            a5.dropBlockAsItem(world, a2, a3, 0);
            world.canLightningStrike(a2);
        }
        super.onNeighborBlockChange(a, a2, a3, a4);
    }

    @Override
    public BlockState createBlockState() {
        BlockBanner$BlockBannerStanding a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = ROTATION;
        return new BlockState(a, iPropertyArray);
    }
}

