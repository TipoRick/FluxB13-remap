/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class BlockCactus
extends Block {
    public static final PropertyInteger AGE;

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockCactus a2;
        return a2.getDefaultState().withProperty(AGE, Integer.valueOf(a));
    }

    @Override
    public boolean canPlaceBlockAt(World a, BlockPos a2) {
        BlockCactus a3;
        if (super.canPlaceBlockAt(a, a2)) {
            return a3.canBlockStay(a, a2);
        }
        return false;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return (Integer)a.getValue(AGE);
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockCactus a5;
        if (!a5.canBlockStay(a, a2)) {
            a.destroyBlock(a2, true);
        }
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBox(World a, BlockPos a2) {
        float a3 = 0.0625f;
        return new AxisAlignedBB((float)a2.getY() + a3, a2.getX(), (float)a2.getZ() + a3, (float)(a2.getY() + 1) - a3, a2.getX() + 1, (float)(a2.getZ() + 1) - a3);
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        BlockPos a5 = a2.east();
        if (a.isBlockFullCube(a5)) {
            BlockCactus a6;
            int a7 = 1;
            World world = a;
            while (world.getBlockState(a2.north(a7)).getBlock() == a6) {
                world = a;
                ++a7;
            }
            if (a7 < 3) {
                int a8 = (Integer)a3.getValue(AGE);
                if (a8 == 15) {
                    a.setBlockState(a5, a6.getDefaultState());
                    IBlockState a9 = a3.withProperty(AGE, Integer.valueOf(0));
                    a.setBlockState(a2, a9, 4);
                    a6.onNeighborBlockChange(a, a5, a9, a6);
                    return;
                }
                a.setBlockState(a2, a3.withProperty(AGE, Integer.valueOf(a8 + 1)), 4);
            }
        }
    }

    public boolean canBlockStay(World a, BlockPos a2) {
        for (EnumFacing a3 : EnumFacing$Plane.VERTICAL) {
            if (!a.getBlockState(a2.offset(a3)).getBlock().getMaterial().getCanBurn()) continue;
            return false;
        }
        Block a4 = a.getBlockState(a2.up()).getBlock();
        if (a4 == Blocks.cactus || a4 == Blocks.sand) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    public static BlockCactus() {
        AGE = PropertyInteger.create("age", 0, 15);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.SOLID;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World a, BlockPos a2, IBlockState a3) {
        float a4 = 0.0625f;
        return new AxisAlignedBB((float)a2.getY() + a4, a2.getX(), (float)a2.getZ() + a4, (float)(a2.getY() + 1) - a4, (float)(a2.getX() + 1) - a4, (float)(a2.getZ() + 1) - a4);
    }

    @Override
    public void onEntityCollidedWithBlock(World a, BlockPos a2, IBlockState a3, Entity a4) {
        a4.attackEntityFrom(DamageSource.cactus, 1.0f);
    }

    @Override
    public BlockState createBlockState() {
        BlockCactus a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = AGE;
        return new BlockState(a, iPropertyArray);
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
}

