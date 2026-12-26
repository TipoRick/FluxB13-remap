/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockQuartz$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockQuartz
extends Block {
    public static final PropertyEnum VARIANT;

    @Override
    public BlockState createBlockState() {
        BlockQuartz a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = VARIANT;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public ItemStack createStackedBlock(IBlockState a) {
        BlockQuartz a2;
        BlockQuartz$EnumType a3 = (BlockQuartz$EnumType)((Object)a.getValue(VARIANT));
        if (a3 != BlockQuartz$EnumType.LINES_Y && a3 != BlockQuartz$EnumType.LINES_X) {
            return super.createStackedBlock(a);
        }
        return new ItemStack(Item.getItemFromBlock(a2), 1, BlockQuartz$EnumType.LINES_Z.getMetadata());
    }

    public static BlockQuartz() {
        VARIANT = PropertyEnum.create("variant", BlockQuartz$EnumType.class);
    }

    @Override
    public int damageDropped(IBlockState a) {
        BlockQuartz$EnumType a2 = (BlockQuartz$EnumType)((Object)a.getValue(VARIANT));
        if (a2 != BlockQuartz$EnumType.LINES_Y && a2 != BlockQuartz$EnumType.LINES_X) {
            return a2.getMetadata();
        }
        return BlockQuartz$EnumType.LINES_Z.getMetadata();
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockQuartz$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item item, CreativeTabs creativeTabs, List list) {
        void a;
        void a2;
        a2.add(new ItemStack((Item)a, 1, BlockQuartz$EnumType.CHISELED.getMetadata()));
        a2.add(new ItemStack((Item)a, 1, BlockQuartz$EnumType.DEFAULT.getMetadata()));
        a2.add(new ItemStack((Item)a, 1, BlockQuartz$EnumType.LINES_Z.getMetadata()));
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
        BlockQuartz a2;
        return a2.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockQuartz$EnumType.byMetadata(a)));
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockQuartz a9;
        if (a7 == BlockQuartz$EnumType.LINES_Z.getMetadata()) {
            switch (a3.getAxis()) {
                case X: {
                    return a9.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockQuartz$EnumType.LINES_X));
                }
                case Y: {
                    return a9.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockQuartz$EnumType.LINES_Y));
                }
            }
            return a9.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockQuartz$EnumType.LINES_Z));
        }
        if (a7 == BlockQuartz$EnumType.DEFAULT.getMetadata()) {
            return a9.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockQuartz$EnumType.DEFAULT));
        }
        return a9.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockQuartz$EnumType.CHISELED));
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.limeColor;
    }
}

