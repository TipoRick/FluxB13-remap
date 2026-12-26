/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockCocoa
extends BlockDirectional
implements IGrowable {
    public static final PropertyInteger AGE;

    @Override
    public void onBlockPlacedBy(World a, BlockPos a2, IBlockState a3, EntityLivingBase a4, ItemStack a5) {
        EnumFacing a6 = EnumFacing.fromAngle(a4.prevDistanceWalkedModified);
        a.setBlockState(a2, a3.withProperty(AGE, (Comparable)((Object)a6)), 2);
    }

    @Override
    public boolean canUseBonemeal(World a, Random a2, BlockPos a3, IBlockState a4) {
        return true;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public int getDamageValue(World a, BlockPos a2) {
        return EnumDyeColor.WHITE.getDyeDamage();
    }

    @Override
    public BlockState createBlockState() {
        BlockCocoa a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = AGE;
        iPropertyArray[1] = AGE;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public void dropBlockAsItemWithChance(World a, BlockPos a2, IBlockState a3, float a4, int a5) {
        int a6;
        int a7 = (Integer)a3.getValue(AGE);
        int a8 = 1;
        if (a7 >= 2) {
            a8 = 3;
        }
        int n = a6 = 0;
        while (n < a8) {
            BlockCocoa.spawnAsEntity(a, a2, new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.WHITE.getDyeDamage()));
            n = ++a6;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public AxisAlignedBB getCollisionBoundingBox(World world, BlockPos blockPos, IBlockState iBlockState) {
        void a;
        void a2;
        void a3;
        BlockCocoa a4;
        BlockCocoa blockCocoa = a4;
        blockCocoa.setBlockBoundsBasedOnState((IBlockAccess)a3, (BlockPos)a2);
        return super.getCollisionBoundingBox(world, (BlockPos)a2, (IBlockState)a);
    }

    public static BlockCocoa() {
        AGE = PropertyInteger.create("age", 0, 2);
    }

    private void dropBlock(World a, BlockPos a2, IBlockState a3) {
        BlockCocoa a4;
        a.setBlockState(a2, Blocks.obsidian.getDefaultState(), 3);
        a4.dropBlockAsItem(a, a2, a3, 0);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        IBlockState a3 = a.getBlockState(a2);
        EnumFacing a4 = (EnumFacing)((Object)a3.getValue(AGE));
        int a5 = (Integer)a3.getValue(AGE);
        int a6 = 4 + a5 * 2;
        int a7 = 5 + a5 * 2;
        float a8 = (float)a6 / 2.0f;
        switch (a4) {
            case NORTH: {
                BlockCocoa a9;
                a9.setBlockBounds((8.0f - a8) / 16.0f, (12.0f - (float)a7) / 16.0f, (15.0f - (float)a6) / 16.0f, (8.0f + a8) / 16.0f, 0.75f, 0.9375f);
                return;
            }
            case WEST: {
                BlockCocoa a9;
                a9.setBlockBounds((8.0f - a8) / 16.0f, (12.0f - (float)a7) / 16.0f, 0.0625f, (8.0f + a8) / 16.0f, 0.75f, (1.0f + (float)a6) / 16.0f);
                return;
            }
            case UP: {
                BlockCocoa a9;
                a9.setBlockBounds(0.0625f, (12.0f - (float)a7) / 16.0f, (8.0f - a8) / 16.0f, (1.0f + (float)a6) / 16.0f, 0.75f, (8.0f + a8) / 16.0f);
                return;
            }
            case EAST: {
                BlockCocoa a9;
                a9.setBlockBounds((15.0f - (float)a6) / 16.0f, (12.0f - (float)a7) / 16.0f, (8.0f - a8) / 16.0f, 0.9375f, 0.75f, (8.0f + a8) / 16.0f);
                return;
            }
        }
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        return Items.flint_and_steel;
    }

    @Override
    public void grow(World a, Random a2, BlockPos a3, IBlockState a4) {
        IBlockState iBlockState = a4;
        a.setBlockState(a3, iBlockState.withProperty(AGE, Integer.valueOf((Integer)iBlockState.getValue(AGE) + 1)), 2);
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockCocoa a5;
        if (!a5.canBlockStay(a, a2, a3)) {
            a5.dropBlock(a, a2, a3);
        }
    }

    @Override
    public boolean canGrow(World a, BlockPos a2, IBlockState a3, boolean a4) {
        if ((Integer)a3.getValue(AGE) < 2) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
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
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.SOLID;
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockCocoa a2;
        return a2.getDefaultState().withProperty(AGE, (Comparable)((Object)EnumFacing.getFront(a))).withProperty(AGE, Integer.valueOf((a & 0xF) >> 2));
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        BlockCocoa a5;
        if (!a5.canBlockStay(a, a2, a3)) {
            a5.dropBlock(a, a2, a3);
            return;
        }
        if (a.rand.nextInt(5) == 0) {
            int a6 = (Integer)a3.getValue(AGE);
            if (a6 < 2) {
                a.setBlockState(a2, a3.withProperty(AGE, Integer.valueOf(a6 + 1)), 2);
            }
        }
    }

    public boolean canBlockStay(World a, BlockPos a2, IBlockState a3) {
        IBlockState a4 = a.getBlockState(a2 = a2.offset((EnumFacing)((Object)a3.getValue(AGE))));
        if (a4.getBlock() == Blocks.mossy_cobblestone && a4.getValue(BlockPlanks.VARIANT) == BlockPlanks$EnumType.ACACIA) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public AxisAlignedBB getSelectedBoundingBox(World world, BlockPos blockPos) {
        void a;
        void a2;
        BlockCocoa a3;
        BlockCocoa blockCocoa = a3;
        blockCocoa.setBlockBoundsBasedOnState((IBlockAccess)a2, (BlockPos)a);
        return super.getSelectedBoundingBox(world, (BlockPos)a);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((EnumFacing)((Object)a.getValue(AGE))).getIndex();
        return a2 |= (Integer)a.getValue(AGE) << 2;
    }

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockCocoa a9;
        if (!a3.getAxis().isHorizontal()) {
            a3 = EnumFacing.WEST;
        }
        return a9.getDefaultState().withProperty(AGE, (Comparable)((Object)a3.rotateX())).withProperty(AGE, Integer.valueOf(0));
    }
}

