/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFenceGate
extends BlockDirectional {
    public static final PropertyBool OPEN;
    public static final PropertyBool POWERED;
    public static final PropertyBool IN_WALL;

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockFenceGate a9;
        return a9.getDefaultState().withProperty(IN_WALL, (Comparable)((Object)a8.getHorizontalFacing())).withProperty(POWERED, Boolean.valueOf(false)).withProperty(IN_WALL, Boolean.valueOf(false)).withProperty(OPEN, Boolean.valueOf(false));
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World a, BlockPos a2, IBlockState a3) {
        if (((Boolean)a3.getValue(POWERED)).booleanValue()) {
            return null;
        }
        if (((EnumFacing)((Object)a3.getValue(IN_WALL))).getAxis() == EnumFacing$Axis.X) {
            return new AxisAlignedBB(a2.getY(), a2.getX(), (float)a2.getZ() + 0.375f, a2.getY() + 1, (float)a2.getX() + 1.5f, (float)a2.getZ() + 0.625f);
        }
        return new AxisAlignedBB((float)a2.getY() + 0.375f, a2.getX(), a2.getZ(), (float)a2.getY() + 0.625f, (float)a2.getX() + 1.5f, a2.getZ() + 1);
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        boolean a5;
        if (!a.scheduledUpdatesAreImmediate && ((a5 = a.checkLight(a2)) || a4.isTranslucent())) {
            if (a5 && !((Boolean)a3.getValue(POWERED)).booleanValue() && !((Boolean)a3.getValue(IN_WALL)).booleanValue()) {
                World world = a;
                world.setBlockState(a2, a3.withProperty(POWERED, Boolean.valueOf(true)).withProperty(IN_WALL, Boolean.valueOf(true)), 2);
                world.playAuxSFXAtEntity(null, 1003, a2, 0);
                return;
            }
            if (!a5 && ((Boolean)a3.getValue(POWERED)).booleanValue() && ((Boolean)a3.getValue(IN_WALL)).booleanValue()) {
                World world = a;
                world.setBlockState(a2, a3.withProperty(POWERED, Boolean.valueOf(false)).withProperty(IN_WALL, Boolean.valueOf(false)), 2);
                world.playAuxSFXAtEntity(null, 1006, a2, 0);
                return;
            }
            if (a5 != (Boolean)a3.getValue(IN_WALL)) {
                a.setBlockState(a2, a3.withProperty(IN_WALL, Boolean.valueOf(a5)), 2);
            }
        }
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((EnumFacing)((Object)a.getValue(IN_WALL))).getIndex();
        if (((Boolean)a.getValue(IN_WALL)).booleanValue()) {
            a2 |= 8;
        }
        if (((Boolean)a.getValue(POWERED)).booleanValue()) {
            a2 |= 4;
        }
        return a2;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockFenceGate a2;
        return a2.getDefaultState().withProperty(IN_WALL, (Comparable)((Object)EnumFacing.getFront(a))).withProperty(POWERED, Boolean.valueOf((a & 4) != 0)).withProperty(IN_WALL, Boolean.valueOf((a & 8) != 0));
    }

    @Override
    public IBlockState getActualState(IBlockState a, IBlockAccess a2, BlockPos a3) {
        EnumFacing$Axis a4 = ((EnumFacing)((Object)a.getValue(IN_WALL))).getAxis();
        if (a4 == EnumFacing$Axis.X && (a2.getBlockState(a3.down()).getBlock() == Blocks.stone || a2.getBlockState(a3.west()).getBlock() == Blocks.stone) || a4 == EnumFacing$Axis.Y && (a2.getBlockState(a3.north()).getBlock() == Blocks.stone || a2.getBlockState(a3.south()).getBlock() == Blocks.stone)) {
            a = a.withProperty(OPEN, Boolean.valueOf(true));
        }
        return a;
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess a, BlockPos a2, EnumFacing a3) {
        return true;
    }

    @Override
    public boolean canPlaceBlockAt(World a, BlockPos a2) {
        if (a.getBlockState(a2.up()).getBlock().getMaterial().getCanBurn()) {
            BlockFenceGate a3;
            return super.canPlaceBlockAt(a, a2);
        }
        return false;
    }

    public BlockFenceGate(BlockPlanks$EnumType a) {
        BlockFenceGate a2;
        BlockFenceGate blockFenceGate = a2;
        super(Material.water, a.func_181070_c());
        blockFenceGate.setDefaultState(blockFenceGate.blockState.getBaseState().withProperty(POWERED, Boolean.valueOf(false)).withProperty(IN_WALL, Boolean.valueOf(false)).withProperty(OPEN, Boolean.valueOf(false)));
        blockFenceGate.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        BlockPos blockPos;
        int n;
        World world;
        if (((Boolean)a3.getValue(POWERED)).booleanValue()) {
            a3 = a3.withProperty(POWERED, Boolean.valueOf(false));
            World world2 = a;
            world = world2;
            world2.setBlockState(a2, a3, 2);
        } else {
            EnumFacing a9 = EnumFacing.fromAngle(a4.experienceTotal);
            if (a3.getValue(IN_WALL) == a9.rotateX()) {
                a3 = a3.withProperty(IN_WALL, (Comparable)((Object)a9));
            }
            a3 = a3.withProperty(POWERED, Boolean.valueOf(true));
            World world3 = a;
            world = world3;
            world3.setBlockState(a2, a3, 2);
        }
        if (((Boolean)a3.getValue(POWERED)).booleanValue()) {
            n = 1003;
            blockPos = a2;
        } else {
            n = 1006;
            blockPos = a2;
        }
        world.playAuxSFXAtEntity(a4, n, blockPos, 0);
        return true;
    }

    @Override
    public boolean isPassable(IBlockAccess a, BlockPos a2) {
        return (Boolean)a.getBlockState(a2).getValue(POWERED);
    }

    static {
        POWERED = PropertyBool.create("open");
        IN_WALL = PropertyBool.create("powered");
        OPEN = PropertyBool.create("in_wall");
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockFenceGate a3;
        if (((EnumFacing)((Object)a.getBlockState(a2).getValue(IN_WALL))).getAxis() == EnumFacing$Axis.X) {
            a3.setBlockBounds(0.0f, 0.0f, 0.375f, 1.0f, 1.0f, 0.625f);
            return;
        }
        a3.setBlockBounds(0.375f, 0.0f, 0.0f, 0.625f, 1.0f, 1.0f);
    }

    @Override
    public BlockState createBlockState() {
        BlockFenceGate a;
        IProperty[] iPropertyArray = new IProperty[4];
        iPropertyArray[0] = IN_WALL;
        iPropertyArray[1] = POWERED;
        iPropertyArray[2] = IN_WALL;
        iPropertyArray[3] = OPEN;
        return new BlockState(a, iPropertyArray);
    }
}

