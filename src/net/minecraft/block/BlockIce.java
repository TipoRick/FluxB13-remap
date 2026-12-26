/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBreakable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;

public class BlockIce
extends BlockBreakable {
    @Override
    public int getMobilityFlag() {
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void harvestBlock(World world, EntityPlayer entityPlayer, BlockPos blockPos, IBlockState iBlockState, TileEntity tileEntity) {
        void a;
        void a2;
        void a3;
        BlockIce a4;
        void a5;
        void v0 = a5;
        v0.triggerAchievement(StatList.objectCraftStats[Block.getIdFromBlock(a4)]);
        v0.setAbsorptionAmount(0.025f);
        if (this.isFlowerPot() && EnchantmentHelper.getSilkTouchModifier((EntityLivingBase)a5)) {
            ItemStack a6 = a4.createStackedBlock((IBlockState)a3);
            if (a6 != null) {
                BlockIce.spawnAsEntity((World)a2, (BlockPos)a, a6);
                return;
            }
        } else {
            if (a2.provider.isSurfaceWorld()) {
                a2.canLightningStrike((BlockPos)a);
                return;
            }
            int a6 = EnchantmentHelper.getFortuneModifier((EntityLivingBase)a5);
            void v1 = a2;
            a4.dropBlockAsItem((World)v1, (BlockPos)a, (IBlockState)a3, a6);
            Material a7 = v1.getBlockState(a.up()).getBlock().getMaterial();
            if (a7.isLiquid() || a7.blocksLight()) {
                a2.setBlockState((BlockPos)a, Blocks.flowing_lava.getDefaultState());
            }
        }
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        BlockIce a5;
        if (a.getLightFor(EnumSkyBlock.BLOCK, a2) > 11 - a5.getLightOpacity()) {
            if (a.provider.isSurfaceWorld()) {
                a.canLightningStrike(a2);
                return;
            }
            World world = a;
            a5.dropBlockAsItem(world, a2, world.getBlockState(a2), 0);
            a.setBlockState(a2, Blocks.lava.getDefaultState());
        }
    }

    public BlockIce() {
        super(Material.circuits, false);
        BlockIce a;
        a.blockParticleGravity = 0.98f;
        a.setTickRandomly(true);
        a.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public int quantityDropped(Random a) {
        return 0;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.TRANSLUCENT;
    }
}

