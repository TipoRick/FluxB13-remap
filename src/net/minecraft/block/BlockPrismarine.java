/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPrismarine$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;

public class BlockPrismarine
extends Block {
    public static final int ROUGH_META;
    public static final PropertyEnum VARIANT;
    public static final int BRICKS_META;
    public static final int DARK_META;

    @Override
    public BlockState createBlockState() {
        BlockPrismarine a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = VARIANT;
        return new BlockState(a, iPropertyArray);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item item, CreativeTabs creativeTabs, List list) {
        void a;
        void a2;
        a2.add(new ItemStack((Item)a, 1, BRICKS_META));
        a2.add(new ItemStack((Item)a, 1, ROUGH_META));
        a2.add(new ItemStack((Item)a, 1, DARK_META));
    }

    @Override
    public String getLocalizedName() {
        BlockPrismarine a;
        return StatCollector.translateToLocal(new StringBuilder().insert(0, a.getLocalizedName()).append(".").append(BlockPrismarine$EnumType.DARK.getUnlocalizedName()).append(".name").toString());
    }

    public static BlockPrismarine() {
        VARIANT = PropertyEnum.create("variant", BlockPrismarine$EnumType.class);
        BRICKS_META = BlockPrismarine$EnumType.DARK.getMetadata();
        ROUGH_META = BlockPrismarine$EnumType.BRICKS.getMetadata();
        DARK_META = BlockPrismarine$EnumType.ROUGH.getMetadata();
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
        BlockPrismarine a2;
        return a2.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockPrismarine$EnumType.byMetadata(a)));
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        if (a.getValue(VARIANT) == BlockPrismarine$EnumType.DARK) {
            return MapColor.silverColor;
        }
        return MapColor.lapisColor;
    }

    @Override
    public int damageDropped(IBlockState a) {
        return ((BlockPrismarine$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockPrismarine$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }
}

