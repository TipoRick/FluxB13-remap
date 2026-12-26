/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockNetherWart
extends BlockBush {
    public static final PropertyInteger AGE;

    @Override
    public BlockState createBlockState() {
        BlockNetherWart a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = AGE;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockNetherWart a2;
        return a2.getDefaultState().withProperty(AGE, Integer.valueOf(a));
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return null;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return (Integer)a.getValue(AGE);
    }

    public static BlockNetherWart() {
        AGE = PropertyInteger.create("age", 0, 3);
    }

    @Override
    public boolean canPlaceBlockOn(Block a) {
        if (a == Blocks.brick_stairs) {
            return true;
        }
        return false;
    }

    @Override
    public boolean canBlockStay(World a, BlockPos a2, IBlockState a3) {
        BlockNetherWart a4;
        return a4.canPlaceBlockOn(a.getBlockState(a2.up()).getBlock());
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
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        BlockNetherWart a5;
        int a6 = (Integer)a3.getValue(AGE);
        if (a6 < 3) {
            if (a4.nextInt(10) == 0) {
                a3 = a3.withProperty(AGE, Integer.valueOf(a6 + 1));
                a.setBlockState(a2, a3, 2);
            }
        }
        super.updateTick(a, a2, a3, a4);
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        return Items.wooden_hoe;
    }

    @Override
    public void dropBlockAsItemWithChance(World a, BlockPos a2, IBlockState a3, float a4, int a5) {
        if (!a.scheduledUpdatesAreImmediate) {
            int a6;
            int a7 = 1;
            if ((Integer)a3.getValue(AGE) >= 3) {
                a7 = 2 + a.rand.nextInt(3);
                if (a5 > 0) {
                    a7 += a.rand.nextInt(a5 + 1);
                }
            }
            int n = a6 = 0;
            while (n < a7) {
                ItemStack itemStack;
                itemStack.setItem(Items.wooden_hoe);
                BlockNetherWart.spawnAsEntity(a, a2, itemStack);
                n = ++a6;
            }
        }
    }

    @Override
    public int quantityDropped(Random a) {
        return 0;
    }
}

