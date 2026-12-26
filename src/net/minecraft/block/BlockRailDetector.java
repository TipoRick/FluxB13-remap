/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRailBase$EnumRailDirection;
import net.minecraft.block.BlockRailPowered$1;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityMinecartCommandBlock;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import org.yaml.snakeyaml.events.ImplicitTuple;

public class BlockRailDetector
extends BlockRailBase {
    public static final PropertyBool POWERED;
    public static final PropertyEnum SHAPE;

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public void onEntityCollidedWithBlock(World a, BlockPos a2, IBlockState a3, Entity a4) {
        if (!a.scheduledUpdatesAreImmediate && !((Boolean)a3.getValue(POWERED)).booleanValue()) {
            BlockRailDetector a5;
            a5.onBlockAdded(a, a2, a3);
        }
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((BlockRailBase$EnumRailDirection)((Object)a.getValue(SHAPE))).getMetadata();
        if (((Boolean)a.getValue(POWERED)).booleanValue()) {
            a2 |= 8;
        }
        return a2;
    }

    @Override
    public BlockState createBlockState() {
        BlockRailDetector a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = SHAPE;
        iPropertyArray[1] = POWERED;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public int tickRate(World a) {
        return 20;
    }

    @Override
    public void randomTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        if (!a.scheduledUpdatesAreImmediate && ((Boolean)a3.getValue(POWERED)).booleanValue()) {
            BlockRailDetector a5;
            a5.onBlockAdded(a, a2, a3);
        }
    }

    @Override
    public int getWeakPower(IBlockAccess a, BlockPos a2, IBlockState a3, EnumFacing a4) {
        if (!((Boolean)a3.getValue(POWERED)).booleanValue()) {
            return 0;
        }
        if (a4 == EnumFacing.DOWN) {
            return 15;
        }
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    public void updatePoweredState(World world, BlockPos blockPos, IBlockState iBlockState) {
        void a;
        void a2;
        void a3;
        BlockRailDetector a4;
        BlockRailDetector blockRailDetector = a4;
        super.onBlockAdded((World)a3, (BlockPos)a2, (IBlockState)a);
        blockRailDetector.onBlockAdded(world, (BlockPos)a2, (IBlockState)a);
    }

    public List findMinecarts(World a, BlockPos a2, Class a3, Predicate ... a4) {
        BlockRailDetector a5;
        AxisAlignedBB a6 = a5.getDectectionBox(a2);
        if (a4.length != 1) {
            return a.getEntitiesWithinAABB(a3, a6);
        }
        return a.getEntitiesWithinAABB(a3, a6, a4[0]);
    }

    public BlockRailDetector() {
        BlockRailDetector a;
        BlockRailDetector blockRailDetector = a;
        super(true);
        blockRailDetector.setDefaultState(blockRailDetector.blockState.getBaseState().withProperty(POWERED, Boolean.valueOf(false)).withProperty(SHAPE, (Comparable)((Object)BlockRailBase$EnumRailDirection.ASCENDING_SOUTH)));
        blockRailDetector.setTickRandomly(true);
    }

    @Override
    public int getStrongPower(IBlockAccess a, BlockPos a2, IBlockState a3, EnumFacing a4) {
        if (((Boolean)a3.getValue(POWERED)).booleanValue()) {
            return 15;
        }
        return 0;
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
    }

    private AxisAlignedBB getDectectionBox(BlockPos a) {
        float a2 = 0.2f;
        return new AxisAlignedBB((float)a.getY() + 0.2f, a.getX(), (float)a.getZ() + 0.2f, (float)(a.getY() + 1) - 0.2f, (float)(a.getX() + 1) - 0.2f, (float)(a.getZ() + 1) - 0.2f);
    }

    @Override
    public IProperty getShapeProperty() {
        return SHAPE;
    }

    static {
        SHAPE = PropertyEnum.create(ImplicitTuple.method711("VnDv@"), BlockRailBase$EnumRailDirection.class, new BlockRailPowered$1());
        POWERED = PropertyBool.create("powered");
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockRailDetector a2;
        return a2.getDefaultState().withProperty(SHAPE, (Comparable)((Object)BlockRailBase$EnumRailDirection.byMetadata(a & 7))).withProperty(POWERED, Boolean.valueOf((a & 8) > 0));
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World a, BlockPos a2) {
        if (((Boolean)a.getBlockState(a2).getValue(POWERED)).booleanValue()) {
            BlockRailDetector a3;
            List a4 = a3.findMinecarts(a, a2, EntityMinecartCommandBlock.class, new Predicate[0]);
            if (!a4.isEmpty()) {
                return ((EntityMinecartCommandBlock)a4.get(0)).getCommandBlockLogic().func_145751_f();
            }
            Predicate[] predicateArray = new Predicate[1];
            predicateArray[0] = EntitySelectors.selectAnything;
            List a5 = a3.findMinecarts(a, a2, EntityMinecart.class, predicateArray);
            if (!a5.isEmpty()) {
                return Container.calcRedstoneFromInventory((IInventory)a5.get(0));
            }
        }
        return 0;
    }

    @Override
    private void onBlockAdded(World a, BlockPos a2, IBlockState a3) {
        BlockRailDetector a4;
        boolean a5 = (Boolean)a3.getValue(POWERED);
        boolean a6 = false;
        if (!a4.findMinecarts(a, a2, EntityMinecart.class, new Predicate[0]).isEmpty()) {
            a6 = true;
        }
        if (a6 && !a5) {
            a.setBlockState(a2, a3.withProperty(POWERED, Boolean.valueOf(true)), 3);
            BlockPos blockPos = a2;
            World world = a;
            BlockPos blockPos2 = a2;
            a.updateComparatorOutputLevel(blockPos2, a4);
            world.updateComparatorOutputLevel(blockPos2.up(), a4);
            world.markBlockRangeForRenderUpdate(blockPos, blockPos);
        }
        if (!a6 && a5) {
            a.setBlockState(a2, a3.withProperty(POWERED, Boolean.valueOf(false)), 3);
            BlockPos blockPos = a2;
            World world = a;
            BlockPos blockPos3 = a2;
            a.updateComparatorOutputLevel(blockPos3, a4);
            world.updateComparatorOutputLevel(blockPos3.up(), a4);
            world.markBlockRangeForRenderUpdate(blockPos, blockPos);
        }
        if (a6) {
            BlockRailDetector blockRailDetector = a4;
            a.scheduleUpdate(a2, blockRailDetector, blockRailDetector.tickRate(a));
        }
        a.notifyNeighborsOfStateChange(a2, a4);
    }
}

