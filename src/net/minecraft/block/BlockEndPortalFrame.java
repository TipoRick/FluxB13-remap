/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.world.World;

public class BlockEndPortalFrame
extends Block {
    public static final PropertyBool EYE;
    public static final PropertyDirection FACING;

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockEndPortalFrame a2;
        return a2.getDefaultState().withProperty(EYE, Boolean.valueOf((a & 4) != 0)).withProperty(FACING, (Comparable)((Object)EnumFacing.getFront(a & 3)));
    }

    public BlockEndPortalFrame() {
        BlockEndPortalFrame a;
        a.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 0.8125f, 1.0f);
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
        BlockEndPortalFrame a6;
        void a7;
        void v0 = a7;
        a6.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 0.8125f, 1.0f);
        super.addCollisionBoxesToList((World)v0, (BlockPos)a5, (IBlockState)a4, (AxisAlignedBB)a3, (List)a2, (Entity)a);
        if (((Boolean)v0.getBlockState(blockPos).getValue(EYE)).booleanValue()) {
            BlockEndPortalFrame blockEndPortalFrame = a6;
            blockEndPortalFrame.setBlockBounds(0.3125f, 0.8125f, 0.3125f, 0.6875f, 1.0f, 0.6875f);
            super.addCollisionBoxesToList((World)a7, (BlockPos)a5, (IBlockState)a4, (AxisAlignedBB)a3, (List)a2, (Entity)a);
        }
        a6();
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((EnumFacing)((Object)a.getValue(FACING))).getIndex();
        if (((Boolean)a.getValue(EYE)).booleanValue()) {
            a2 |= 4;
        }
        return a2;
    }

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockEndPortalFrame a9;
        return a9.getDefaultState().withProperty(FACING, (Comparable)((Object)a8.getHorizontalFacing().rotateX())).withProperty(EYE, Boolean.valueOf(false));
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return null;
    }

    @Override
    public BlockState createBlockState() {
        BlockEndPortalFrame a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = FACING;
        iPropertyArray[1] = EYE;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public boolean isOpaqueCube() {
        return true;
    }

    public static void setBlockBoundsForItemRender() {
        FACING = PropertyDirection.create("facing", EnumFacing$Plane.VERTICAL);
        EYE = PropertyBool.create("eye");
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

    @Override
    public boolean hasComparatorInputOverride() {
        return false;
    }

    @Override
    public int getComparatorInputOverride(World a, BlockPos a2) {
        if (((Boolean)a.getBlockState(a2).getValue(EYE)).booleanValue()) {
            return 15;
        }
        return 0;
    }
}

