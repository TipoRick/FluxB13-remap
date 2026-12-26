/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockLog$EnumAxis;
import net.minecraft.block.BlockNewLog$1;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockNewLog
extends BlockLog {
    public static final PropertyEnum VARIANT;

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item item, CreativeTabs creativeTabs, List list) {
        void a;
        void a2;
        a2.add(new ItemStack((Item)a, 1, BlockPlanks$EnumType.SPRUCE.getMetadata() - 4));
        a2.add(new ItemStack((Item)a, 1, BlockPlanks$EnumType.JUNGLE.getMetadata() - 4));
    }

    public static BlockNewLog() {
        VARIANT = PropertyEnum.create("variant", BlockPlanks$EnumType.class, new BlockNewLog$1());
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockNewLog a2;
        IBlockState a3 = a2.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockPlanks$EnumType.byMetadata((a & 3) + 4)));
        switch (a & 0xC) {
            case 0: {
                return a3.withProperty(LOG_AXIS, (Comparable)((Object)BlockLog$EnumAxis.Z));
            }
            case 4: {
                return a3.withProperty(LOG_AXIS, (Comparable)((Object)BlockLog$EnumAxis.X));
            }
            case 8: {
                return a3.withProperty(LOG_AXIS, (Comparable)((Object)BlockLog$EnumAxis.NONE));
            }
        }
        return a3.withProperty(LOG_AXIS, (Comparable)((Object)BlockLog$EnumAxis.Y));
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((BlockPlanks$EnumType)((Object)a.getValue(VARIANT))).getMetadata() - 4;
        switch ((BlockLog$EnumAxis)((Object)a.getValue(LOG_AXIS))) {
            case X: {
                return a2 |= 4;
            }
            case NONE: {
                return a2 |= 8;
            }
            case Y: {
                a2 |= 0xC;
                return a2;
            }
        }
        return a2;
    }

    @Override
    public BlockState createBlockState() {
        BlockNewLog a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = VARIANT;
        iPropertyArray[1] = LOG_AXIS;
        return new BlockState(a, iPropertyArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public MapColor getMapColor(IBlockState a) {
        BlockPlanks$EnumType a2 = (BlockPlanks$EnumType)((Object)a.getValue(VARIANT));
        switch ((BlockLog$EnumAxis)((Object)a.getValue(LOG_AXIS))) {
            default: {
                switch (a2) {
                    default: {
                        return MapColor.stoneColor;
                    }
                    case JUNGLE: 
                }
                return BlockPlanks$EnumType.JUNGLE.func_181070_c();
            }
            case Z: 
        }
        return a2.func_181070_c();
    }

    @Override
    public ItemStack createStackedBlock(IBlockState a) {
        BlockNewLog a2;
        return new ItemStack(Item.getItemFromBlock(a2), 1, ((BlockPlanks$EnumType)((Object)a.getValue(VARIANT))).getMetadata() - 4);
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
    public int damageDropped(IBlockState a) {
        return ((BlockPlanks$EnumType)((Object)a.getValue(VARIANT))).getMetadata() - 4;
    }
}

