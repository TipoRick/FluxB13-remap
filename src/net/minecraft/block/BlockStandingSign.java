/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSign;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockStandingSign
extends BlockSign {
    public static final PropertyInteger ROTATION = PropertyInteger.create("rotation", 0, 15);

    @Override
    public BlockState createBlockState() {
        BlockStandingSign a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = ROTATION;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockStandingSign a5;
        if (!a.getBlockState(a2.up()).getBlock().getMaterial().getCanBurn()) {
            World world = a;
            a5.dropBlockAsItem(world, a2, a3, 0);
            world.canLightningStrike(a2);
        }
        super.onNeighborBlockChange(a, a2, a3, a4);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockStandingSign a2;
        return a2.getDefaultState().withProperty(ROTATION, Integer.valueOf(a));
    }

    public BlockStandingSign() {
        BlockStandingSign a;
        BlockStandingSign blockStandingSign = a;
        blockStandingSign.setDefaultState(blockStandingSign.blockState.getBaseState().withProperty(ROTATION, Integer.valueOf(0)));
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return (Integer)a.getValue(ROTATION);
    }
}

