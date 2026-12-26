/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRedSandstone$EnumType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockRedSandstone
extends Block {
    public static final PropertyEnum TYPE;

    @Override
    public int damageDropped(IBlockState a) {
        return ((BlockRedSandstone$EnumType)((Object)a.getValue(TYPE))).getMetadata();
    }

    public static BlockRedSandstone() {
        TYPE = PropertyEnum.create("type", BlockRedSandstone$EnumType.class);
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
    public IBlockState getStateFromMeta(int a) {
        BlockRedSandstone a2;
        return a2.getDefaultState().withProperty(TYPE, (Comparable)((Object)BlockRedSandstone$EnumType.byMetadata(a)));
    }

    @Override
    public BlockState createBlockState() {
        BlockRedSandstone a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = TYPE;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockRedSandstone$EnumType)((Object)a.getValue(TYPE))).getMetadata();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int n;
        BlockRedSandstone$EnumType[] blockRedSandstone$EnumTypeArray = BlockRedSandstone$EnumType.values();
        int n2 = blockRedSandstone$EnumTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a4;
            BlockRedSandstone$EnumType blockRedSandstone$EnumType = blockRedSandstone$EnumTypeArray[n];
            a3.add(new ItemStack(a, 1, a4.getMetadata()));
            n3 = ++n;
        }
    }
}

