/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.BlockPistonExtension$EnumPistonType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPistonExtension
extends Block {
    public static final PropertyBool SHORT;
    public static final PropertyEnum TYPE;
    public static final PropertyDirection FACING;

    @Override
    public int quantityDropped(Random a) {
        return 0;
    }

    public static BlockPistonExtension() {
        FACING = PropertyDirection.create("facing");
        TYPE = PropertyEnum.create("type", BlockPistonExtension$EnumPistonType.class);
        SHORT = PropertyBool.create("short");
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
    public boolean shouldSideBeRendered(IBlockAccess a, BlockPos a2, EnumFacing a3) {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void breakBlock(World world, BlockPos blockPos, IBlockState iBlockState) {
        void a;
        BlockPos a2;
        void a3;
        BlockPistonExtension a4;
        super.onBlockAdded((World)a3, a2, (IBlockState)a);
        EnumFacing a5 = ((EnumFacing)((Object)iBlockState.getValue(FACING))).rotateX();
        a2 = a2.offset(a5);
        IBlockState a6 = a3.getBlockState(a2);
        if ((a6.getBlock() == Blocks.sticky_piston || a6.getBlock() == Blocks.piston) && ((Boolean)a6.getValue(BlockPistonBase.EXTENDED)).booleanValue()) {
            void v0 = a3;
            a6.getBlock().dropBlockAsItem((World)v0, a2, a6, 0);
            v0.canLightningStrike(a2);
        }
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockPistonExtension a2;
        return a2.getDefaultState().withProperty(FACING, (Comparable)((Object)BlockPistonExtension.getFacing(a))).withProperty(TYPE, (Comparable)((Object)((a & 8) > 0 ? BlockPistonExtension$EnumPistonType.STICKY : BlockPistonExtension$EnumPistonType.DEFAULT)));
    }

    @Override
    public void onBlockHarvested(World a, BlockPos a2, IBlockState a3, EntityPlayer a4) {
        BlockPistonExtension a5;
        BlockPos a6;
        Block a7;
        EnumFacing a8;
        if (a4.capabilities.isCreativeMode && (a8 = (EnumFacing)((Object)a3.getValue(FACING))) != null && ((a7 = a.getBlockState(a6 = a2.offset(a8.rotateX())).getBlock()) == Blocks.sticky_piston || a7 == Blocks.piston)) {
            a.canLightningStrike(a6);
        }
        super.onBlockHarvested(a, a2, a3, a4);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void applyCoreBounds(IBlockState a) {
        float a2 = 0.25f;
        EnumFacing a3 = (EnumFacing)((Object)a.getValue(FACING));
        if (a3 == null) return;
        switch (a3) {
            case SOUTH: {
                BlockPistonExtension a4;
                a4.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 0.25f, 1.0f);
                return;
            }
            case DOWN: {
                BlockPistonExtension a4;
                a4.setBlockBounds(0.0f, 0.75f, 0.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
            case WEST: {
                BlockPistonExtension a4;
                a4.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.25f);
                return;
            }
            case NORTH: {
                BlockPistonExtension a4;
                a4.setBlockBounds(0.0f, 0.0f, 0.75f, 1.0f, 1.0f, 1.0f);
                return;
            }
            case UP: {
                BlockPistonExtension a4;
                a4.setBlockBounds(0.0f, 0.0f, 0.0f, 0.25f, 1.0f, 1.0f);
                return;
            }
            case EAST: {
                BlockPistonExtension a4;
                a4.setBlockBounds(0.75f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void applyHeadBounds(IBlockState a) {
        float a2 = 0.25f;
        float a3 = 0.375f;
        float a4 = 0.625f;
        float a5 = 0.25f;
        float a6 = 0.75f;
        switch ((EnumFacing)((Object)a.getValue(FACING))) {
            case SOUTH: {
                BlockPistonExtension a7;
                a7.setBlockBounds(0.375f, 0.25f, 0.375f, 0.625f, 1.0f, 0.625f);
                return;
            }
            case DOWN: {
                BlockPistonExtension a7;
                a7.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 0.75f, 0.625f);
                return;
            }
            case WEST: {
                BlockPistonExtension a7;
                a7.setBlockBounds(0.25f, 0.375f, 0.25f, 0.75f, 0.625f, 1.0f);
                return;
            }
            case NORTH: {
                BlockPistonExtension a7;
                a7.setBlockBounds(0.25f, 0.375f, 0.0f, 0.75f, 0.625f, 0.75f);
                return;
            }
            case UP: {
                BlockPistonExtension a7;
                a7.setBlockBounds(0.375f, 0.25f, 0.25f, 0.625f, 0.75f, 1.0f);
                return;
            }
            case EAST: {
                BlockPistonExtension a7;
                a7.setBlockBounds(0.0f, 0.375f, 0.25f, 0.75f, 0.625f, 0.75f);
                return;
            }
        }
    }

    @Override
    public BlockState createBlockState() {
        BlockPistonExtension a;
        IProperty[] iPropertyArray = new IProperty[3];
        iPropertyArray[0] = FACING;
        iPropertyArray[1] = TYPE;
        iPropertyArray[2] = SHORT;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        if (a.getBlockState(a2).getValue(TYPE) == BlockPistonExtension$EnumPistonType.STICKY) {
            return Item.getItemFromBlock(Blocks.piston);
        }
        return Item.getItemFromBlock(Blocks.sticky_piston);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addCollisionBoxesToList(World world, BlockPos blockPos, IBlockState iBlockState, AxisAlignedBB axisAlignedBB, List list, Entity entity) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        BlockPistonExtension a7;
        BlockPistonExtension blockPistonExtension = a7;
        BlockPistonExtension blockPistonExtension2 = a7;
        a7.applyCoreBounds((IBlockState)a6);
        super.addCollisionBoxesToList((World)a5, (BlockPos)a4, (IBlockState)a6, (AxisAlignedBB)a3, (List)a2, (Entity)a);
        blockPistonExtension2.applyHeadBounds((IBlockState)a6);
        super.addCollisionBoxesToList((World)a5, (BlockPos)a4, (IBlockState)a6, (AxisAlignedBB)a3, (List)a2, (Entity)a);
        blockPistonExtension.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }

    @Override
    public boolean canPlaceBlockOnSide(World a, BlockPos a2, EnumFacing a3) {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean canPlaceBlockAt(World a, BlockPos a2) {
        return false;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockPistonExtension a3;
        a3.applyCoreBounds(a.getBlockState(a2));
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        EnumFacing a5 = (EnumFacing)((Object)a3.getValue(FACING));
        BlockPos a6 = a2.offset(a5.rotateX());
        IBlockState a7 = a.getBlockState(a6);
        if (a7.getBlock() != Blocks.sticky_piston && a7.getBlock() != Blocks.piston) {
            a.canLightningStrike(a2);
            return;
        }
        a7.getBlock().onNeighborBlockChange(a, a6, a7, a4);
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static EnumFacing getFacing(int a) {
        int a2 = a & 7;
        if (a2 > 5) {
            return null;
        }
        return EnumFacing.getHorizontal(a2);
    }
}

