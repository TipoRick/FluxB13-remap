/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRailBase$EnumRailDirection;
import net.minecraft.block.BlockRailBase$Rail;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockRail
extends BlockRailBase {
    public static final PropertyEnum SHAPE;

    public static BlockRail() {
        SHAPE = PropertyEnum.create("shape", BlockRailBase$EnumRailDirection.class);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockRail a2;
        return a2.getDefaultState().withProperty(SHAPE, (Comparable)((Object)BlockRailBase$EnumRailDirection.byMetadata(a)));
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockRailBase$EnumRailDirection)((Object)a.getValue(SHAPE))).getMetadata();
    }

    @Override
    public IProperty getShapeProperty() {
        return SHAPE;
    }

    @Override
    public void onNeighborChangedInternal(World a, BlockPos a2, IBlockState a3, Block a4) {
        if (a4.isTranslucent()) {
            BlockRail a5;
            if (new BlockRailBase$Rail(a5, a, a2, a3).countAdjacentRails() == 3) {
                a5.func_176564_a(a, a2, a3, false);
            }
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

    @Override
    public BlockState createBlockState() {
        BlockRail a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = SHAPE;
        return new BlockState(a, iPropertyArray);
    }
}

