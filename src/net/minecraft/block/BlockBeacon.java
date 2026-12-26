/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBeacon$1;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.HttpUtil;
import net.minecraft.world.World;

public class BlockBeacon
extends BlockContainer {
    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        TileEntity a5 = a.getTileEntity(a2);
        if (a5 instanceof TileEntityBeacon) {
            BlockBeacon a6;
            ((TileEntityBeacon)a5)();
            a.addBlockEvent(a2, a6, 1, 0);
        }
    }

    public static void updateColorAsync(World a, BlockPos a2) {
        HttpUtil.field_180193_a.submit((Runnable)new BlockBeacon$1(a, a2));
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        if (a.scheduledUpdatesAreImmediate) {
            return true;
        }
        TileEntity a9 = a.getTileEntity(a2);
        if (a9 instanceof TileEntityBeacon) {
            a4.displayGUIChest((TileEntityBeacon)a9);
            a4.triggerAchievement(StatList.field_181736_T);
        }
        return true;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.SOLID;
    }

    @Override
    public TileEntity createNewTileEntity(World a, int a2) {
        TileEntityBeacon tileEntityBeacon;
        tileEntityBeacon.update();
        return tileEntityBeacon;
    }

    public BlockBeacon() {
        BlockBeacon a;
        BlockBeacon blockBeacon = a;
        super(Material.fire, MapColor.lapisColor);
        blockBeacon.setHardness(3.0f);
        a.setCreativeTab(CreativeTabs.tabMaterials);
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onBlockPlacedBy(World world, BlockPos blockPos, IBlockState iBlockState, EntityLivingBase entityLivingBase, ItemStack itemStack) {
        TileEntity a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        BlockBeacon a7;
        super.onBlockPlacedBy((World)a6, (BlockPos)a5, (IBlockState)a4, (EntityLivingBase)a3, (ItemStack)a2);
        if (itemStack.hasEffect() && (a = a6.getTileEntity((BlockPos)a5)) instanceof TileEntityBeacon) {
            ((TileEntityBeacon)a).setName(a2.getDisplayName());
        }
    }
}

