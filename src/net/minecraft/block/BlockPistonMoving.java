/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.BlockPistonExtension;
import net.minecraft.block.BlockPistonExtension$EnumPistonType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityPiston;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPistonMoving
extends BlockContainer {
    public static final PropertyEnum TYPE;
    public static final PropertyDirection FACING;

    @Override
    public BlockState createBlockState() {
        BlockPistonMoving a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = FACING;
        iPropertyArray[1] = TYPE;
        return new BlockState(a, iPropertyArray);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockPistonMoving a3;
        TileEntityPiston a4 = a3.getTileEntity(a, a2);
        if (a4 != null) {
            void a5;
            Block a6 = a4.getPistonState().getBlock();
            if (a6 == a3 || a6.getMaterial() == Material.clay) {
                return;
            }
            TileEntityPiston tileEntityPiston = a4;
            float a7 = tileEntityPiston.getOffsetY(0.0f);
            if (tileEntityPiston.shouldPistonHeadBeRendered()) {
                a7 = 1.0f - a7;
            }
            Block block = a6;
            block.setBlockBoundsBasedOnState(a, a2);
            if (block == Blocks.sticky_piston || a6 == Blocks.piston) {
                a7 = 0.0f;
            }
            EnumFacing enumFacing = a4.getFacing();
            BlockPistonMoving blockPistonMoving = a3;
            Block block2 = a6;
            BlockPistonMoving blockPistonMoving2 = a3;
            Block block3 = a6;
            a3.maxY = block3.getBlockBoundsMaxZ() - (double)((float)a5.getHorizontalIndex() * a7);
            blockPistonMoving2.minY = block3.getBlockBoundsMinZ() - (double)((float)a5.getFrontOffsetX() * a7);
            blockPistonMoving2.minX = a6.getBlockBoundsMinX() - (double)((float)a5.getFrontOffsetZ() * a7);
            a3.minZ = block2.getBlockBoundsMaxY() - (double)((float)a5.getHorizontalIndex() * a7);
            blockPistonMoving.maxZ = block2.getBlockBoundsMinY() - (double)((float)a5.getFrontOffsetX() * a7);
            blockPistonMoving.maxX = a6.getBlockBoundsMaxX() - (double)((float)a5.getFrontOffsetZ() * a7);
        }
    }

    private TileEntityPiston getTileEntity(IBlockAccess a, BlockPos a2) {
        TileEntity a3 = a.getTileEntity(a2);
        if (a3 instanceof TileEntityPiston) {
            return (TileEntityPiston)a3;
        }
        return null;
    }

    @Override
    public void breakBlock(World a, BlockPos a2, IBlockState a3) {
        BlockPistonMoving a4;
        TileEntity a5 = a.getTileEntity(a2);
        if (a5 instanceof TileEntityPiston) {
            ((TileEntityPiston)a5)();
            return;
        }
        super.breakBlock(a, a2, a3);
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        if (!a.scheduledUpdatesAreImmediate) {
            a.getTileEntity(a2);
        }
    }

    @Override
    public boolean canPlaceBlockOnSide(World a, BlockPos a2, EnumFacing a3) {
        return false;
    }

    public AxisAlignedBB getBoundingBox(World a, BlockPos a2, IBlockState a3, float a4, EnumFacing a5) {
        BlockPistonMoving a6;
        if (a3.getBlock() != a6 && a3.getBlock().getMaterial() != Material.clay) {
            EnumFacing enumFacing;
            EnumFacing enumFacing2;
            AxisAlignedBB a7 = a3.getBlock().getCollisionBoundingBox(a, a2, a3);
            if (a7 == null) {
                return null;
            }
            AxisAlignedBB axisAlignedBB = a7;
            double a8 = axisAlignedBB.maxZ;
            double a9 = axisAlignedBB.minZ;
            double a10 = axisAlignedBB.maxX;
            double a11 = axisAlignedBB.minX;
            double a12 = axisAlignedBB.minY;
            double a13 = axisAlignedBB.maxY;
            if (a5.getHorizontalIndex() < 0) {
                a8 -= (double)((float)a5.getHorizontalIndex() * a4);
                enumFacing2 = a5;
            } else {
                a11 -= (double)((float)a5.getHorizontalIndex() * a4);
                enumFacing2 = a5;
            }
            if (enumFacing2.getFrontOffsetX() < 0) {
                a9 -= (double)((float)a5.getFrontOffsetX() * a4);
                enumFacing = a5;
            } else {
                a12 -= (double)((float)a5.getFrontOffsetX() * a4);
                enumFacing = a5;
            }
            if (enumFacing.getFrontOffsetZ() < 0) {
                a10 -= (double)((float)a5.getFrontOffsetZ() * a4);
            } else {
                a13 -= (double)((float)a5.getFrontOffsetZ() * a4);
            }
            return new AxisAlignedBB(a8, a9, a10, a11, a12, a13);
        }
        return null;
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        return null;
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        if (!a.scheduledUpdatesAreImmediate && a.getTileEntity(a2) == null) {
            a.canLightningStrike(a2);
            return true;
        }
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public void onBlockDestroyedByPlayer(World a, BlockPos a2, IBlockState a3) {
        BlockPos a4 = a2.offset(((EnumFacing)((Object)a3.getValue(FACING))).rotateX());
        IBlockState a5 = a.getBlockState(a4);
        if (a5.getBlock() instanceof BlockPistonBase && ((Boolean)a5.getValue(BlockPistonBase.EXTENDED)).booleanValue()) {
            a.canLightningStrike(a4);
        }
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return null;
    }

    public BlockPistonMoving() {
        BlockPistonMoving a;
        BlockPistonMoving blockPistonMoving = a;
        super(Material.iron);
        blockPistonMoving.setDefaultState(blockPistonMoving.blockState.getBaseState().withProperty(FACING, (Comparable)((Object)EnumFacing.WEST)).withProperty(TYPE, (Comparable)((Object)BlockPistonExtension$EnumPistonType.DEFAULT)));
        blockPistonMoving.setHardness(-1.0f);
    }

    public static TileEntity newTileEntity(IBlockState a, EnumFacing a2, boolean a3, boolean a4) {
        return new TileEntityPiston(a, a2, a3, a4);
    }

    @Override
    public TileEntity createNewTileEntity(World a, int a2) {
        return null;
    }

    @Override
    public void dropBlockAsItemWithChance(World a, BlockPos a2, IBlockState a3, float a4, int a5) {
        BlockPistonMoving a6;
        TileEntityPiston a7;
        if (!a.scheduledUpdatesAreImmediate && (a7 = a6.getTileEntity(a, a2)) != null) {
            IBlockState a8 = a7.getPistonState();
            a8.getBlock().dropBlockAsItem(a, a2, a8, 0);
        }
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((EnumFacing)((Object)a.getValue(FACING))).getFrontOffsetY();
        if (a.getValue(TYPE) == BlockPistonExtension$EnumPistonType.STICKY) {
            a2 |= 8;
        }
        return a2;
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockPistonMoving a2;
        return a2.getDefaultState().withProperty(FACING, (Comparable)((Object)BlockPistonExtension.getFacing(a))).withProperty(TYPE, (Comparable)((Object)((a & 8) > 0 ? BlockPistonExtension$EnumPistonType.STICKY : BlockPistonExtension$EnumPistonType.DEFAULT)));
    }

    @Override
    public MovingObjectPosition collisionRayTrace(World a, BlockPos a2, Vec3 a3, Vec3 a4) {
        return null;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    static {
        FACING = BlockPistonExtension.FACING;
        TYPE = BlockPistonExtension.TYPE;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World a, BlockPos a2, IBlockState a3) {
        BlockPistonMoving a4;
        TileEntityPiston a5 = a4.getTileEntity(a, a2);
        if (a5 == null) {
            return null;
        }
        TileEntityPiston tileEntityPiston = a5;
        float a6 = tileEntityPiston.getOffsetY(0.0f);
        if (tileEntityPiston.shouldPistonHeadBeRendered()) {
            a6 = 1.0f - a6;
        }
        return a4.getBoundingBox(a, a2, a5.getPistonState(), a6, a5.getFacing());
    }

    @Override
    public boolean canPlaceBlockAt(World a, BlockPos a2) {
        return false;
    }
}

