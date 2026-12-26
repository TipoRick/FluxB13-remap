/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockCommandBlock
extends BlockContainer {
    public static final PropertyBool TRIGGERED = PropertyBool.create("triggered");

    @Override
    public void onBlockPlacedBy(World a, BlockPos a2, IBlockState a3, EntityLivingBase a4, ItemStack a5) {
        TileEntity a6 = a.getTileEntity(a2);
        if (a6 instanceof TileEntityCommandBlock) {
            CommandBlockLogic a7 = ((TileEntityCommandBlock)a6).getCommandBlockLogic();
            if (a5.hasEffect()) {
                a7.setCommand(a5.getDisplayName());
            }
            if (!a.scheduledUpdatesAreImmediate) {
                a7.setTrackOutput(a.getGameRules().getBoolean("sendCommandFeedback"));
            }
        }
    }

    @Override
    public int quantityDropped(Random a) {
        return 0;
    }

    @Override
    public int tickRate(World a) {
        return 1;
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockCommandBlock a2;
        return a2.getDefaultState().withProperty(TRIGGERED, Boolean.valueOf((a & 1) > 0));
    }

    public BlockCommandBlock() {
        BlockCommandBlock a;
        BlockCommandBlock blockCommandBlock = a;
        super(Material.web, MapColor.greenColor);
        blockCommandBlock.setDefaultState(blockCommandBlock.blockState.getBaseState().withProperty(TRIGGERED, Boolean.valueOf(false)));
    }

    @Override
    public int getComparatorInputOverride(World a, BlockPos a2) {
        TileEntity a3 = a.getTileEntity(a2);
        if (a3 instanceof TileEntityCommandBlock) {
            return ((TileEntityCommandBlock)a3).getCommandBlockLogic().func_145751_f();
        }
        return 0;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockCommandBlock a9;
        return a9.getDefaultState().withProperty(TRIGGERED, Boolean.valueOf(false));
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        if (!a.scheduledUpdatesAreImmediate) {
            boolean a5 = a.checkLight(a2);
            boolean a6 = (Boolean)a3.getValue(TRIGGERED);
            if (a5 && !a6) {
                BlockCommandBlock a7;
                a.setBlockState(a2, a3.withProperty(TRIGGERED, Boolean.valueOf(true)), 4);
                BlockCommandBlock blockCommandBlock = a7;
                a.scheduleUpdate(a2, blockCommandBlock, blockCommandBlock.tickRate(a));
                return;
            }
            if (!a5 && a6) {
                a.setBlockState(a2, a3.withProperty(TRIGGERED, Boolean.valueOf(false)), 4);
            }
        }
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        TileEntity a5 = a.getTileEntity(a2);
        if (a5 instanceof TileEntityCommandBlock) {
            BlockCommandBlock a6;
            ((TileEntityCommandBlock)a5).getCommandBlockLogic().trigger(a);
            a.notifyNeighborsOfStateChange(a2, a6);
        }
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        TileEntity a9 = a.getTileEntity(a2);
        if (a9 instanceof TileEntityCommandBlock) {
            return ((TileEntityCommandBlock)a9).getCommandBlockLogic().tryOpenEditCommandBlock(a4);
        }
        return false;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        if (((Boolean)a.getValue(TRIGGERED)).booleanValue()) {
            a2 |= 1;
        }
        return a2;
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public BlockState createBlockState() {
        BlockCommandBlock a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = TRIGGERED;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public TileEntity createNewTileEntity(World a, int a2) {
        return new TileEntityCommandBlock();
    }
}

