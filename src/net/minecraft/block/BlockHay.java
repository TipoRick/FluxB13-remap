/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.world.World;

public class BlockHay
extends BlockRotatedPillar {
    @Override
    public ItemStack createStackedBlock(IBlockState a) {
        BlockHay a2;
        return new ItemStack(Item.getItemFromBlock(a2), 1, 0);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockHay blockHay;
        BlockHay a2;
        EnumFacing$Axis a3 = EnumFacing$Axis.Z;
        int a4 = a & 0xC;
        if (a4 == 4) {
            a3 = EnumFacing$Axis.Y;
            blockHay = a2;
        } else {
            if (a4 == 8) {
                a3 = EnumFacing$Axis.X;
            }
            blockHay = a2;
        }
        return blockHay.getDefaultState().withProperty(AXIS, (Comparable)((Object)a3));
    }

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockHay a9;
        return super.onBlockPlaced(a, a2, a3, a4, a5, a6, a7, a8).withProperty(AXIS, (Comparable)((Object)a3.getAxis()));
    }

    @Override
    public BlockState createBlockState() {
        BlockHay a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = AXIS;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        EnumFacing$Axis a3 = (EnumFacing$Axis)((Object)a.getValue(AXIS));
        if (a3 == EnumFacing$Axis.Y) {
            return a2 |= 4;
        }
        if (a3 == EnumFacing$Axis.X) {
            a2 |= 8;
        }
        return a2;
    }

    public BlockHay() {
        BlockHay a;
        BlockHay blockHay = a;
        super(Material.ground, MapColor.woodColor);
        blockHay.setDefaultState(blockHay.blockState.getBaseState().withProperty(AXIS, (Comparable)((Object)EnumFacing$Axis.Z)));
        blockHay.setCreativeTab(CreativeTabs.tabDecorations);
    }
}

