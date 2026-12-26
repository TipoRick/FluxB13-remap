/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStoneBrick$EnumType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockStoneBrick
extends Block {
    public static final int DEFAULT_META;
    public static final int MOSSY_META;
    public static final int CRACKED_META;
    public static final int CHISELED_META;
    public static final PropertyEnum VARIANT;

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockStoneBrick a2;
        return a2.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockStoneBrick$EnumType.byMetadata(a)));
    }

    public static BlockStoneBrick() {
        VARIANT = PropertyEnum.create("variant", BlockStoneBrick$EnumType.class);
        MOSSY_META = BlockStoneBrick$EnumType.MOSSY.getMetadata();
        DEFAULT_META = BlockStoneBrick$EnumType.DEFAULT.getMetadata();
        CHISELED_META = BlockStoneBrick$EnumType.CHISELED.getMetadata();
        CRACKED_META = BlockStoneBrick$EnumType.CRACKED.getMetadata();
    }

    @Override
    public int damageDropped(IBlockState a) {
        return ((BlockStoneBrick$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    @Override
    public BlockState createBlockState() {
        BlockStoneBrick a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = VARIANT;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockStoneBrick$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int n;
        BlockStoneBrick$EnumType[] blockStoneBrick$EnumTypeArray = BlockStoneBrick$EnumType.values();
        int n2 = blockStoneBrick$EnumTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a4;
            BlockStoneBrick$EnumType blockStoneBrick$EnumType = blockStoneBrick$EnumTypeArray[n];
            a3.add(new ItemStack(a, 1, a4.getMetadata()));
            n3 = ++n;
        }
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

