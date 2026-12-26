/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlab$EnumBlockHalf;
import net.minecraft.block.BlockStoneSlabNew$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public abstract class BlockStoneSlab
extends BlockSlab {
    public static final PropertyEnum VARIANT;
    public static final PropertyBool SEAMLESS;

    public String method2012() {
        BlockStoneSlab a;
        return StatCollector.translateToLocal(new StringBuilder().insert(0, a.getLocalizedName()).append(".red_sandstone.name").toString());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        if (a != Item.getItemFromBlock(Blocks.double_stone_slab)) {
            int n;
            BlockStoneSlabNew$EnumType[] blockStoneSlabNew$EnumTypeArray = BlockStoneSlabNew$EnumType.values();
            int n2 = blockStoneSlabNew$EnumTypeArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                void a4;
                BlockStoneSlabNew$EnumType blockStoneSlabNew$EnumType = blockStoneSlabNew$EnumTypeArray[n];
                a3.add(new ItemStack(a, 1, a4.getMetadata()));
                n3 = ++n;
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Item.getItemFromBlock(Blocks.stone_slab2);
    }

    public static BlockStoneSlab() {
        SEAMLESS = PropertyBool.create("seamless");
        VARIANT = PropertyEnum.create("variant", BlockStoneSlabNew$EnumType.class);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        BlockStoneSlab a2;
        int a3 = 0;
        a3 = 0 | ((BlockStoneSlabNew$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
        if (a2.isOpaqueCube()) {
            if (((Boolean)a.getValue(SEAMLESS)).booleanValue()) {
                return a3 |= 8;
            }
        } else if (a.getValue(SEAMLESS) == BlockSlab$EnumBlockHalf.TOP) {
            a3 |= 8;
        }
        return a3;
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockStoneSlab a2;
        BlockStoneSlab blockStoneSlab = a2;
        IBlockState a3 = blockStoneSlab.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockStoneSlabNew$EnumType.byMetadata(a & 7)));
        if (blockStoneSlab.isOpaqueCube()) {
            a3 = a3.withProperty(SEAMLESS, Boolean.valueOf((a & 8) != 0));
            return a3;
        }
        a3 = a3.withProperty(SEAMLESS, (Comparable)((Object)((a & 8) == 0 ? BlockSlab$EnumBlockHalf.BOTTOM : BlockSlab$EnumBlockHalf.TOP)));
        return a3;
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        return Item.getItemFromBlock(Blocks.stone_slab2);
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return ((BlockStoneSlabNew$EnumType)((Object)a.getValue(VARIANT))).func_181068_c();
    }

    @Override
    public int damageDropped(IBlockState a) {
        return ((BlockStoneSlabNew$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    @Override
    public IProperty getVariantProperty() {
        return VARIANT;
    }

    @Override
    public BlockState createBlockState() {
        BlockStoneSlab a;
        if (a.isOpaqueCube()) {
            IProperty[] iPropertyArray = new IProperty[2];
            iPropertyArray[0] = SEAMLESS;
            iPropertyArray[1] = VARIANT;
            return new BlockState(a, iPropertyArray);
        }
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = SEAMLESS;
        iPropertyArray[1] = VARIANT;
        return new BlockState(a, iPropertyArray);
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
    public String getUnlocalizedName(int a) {
        BlockStoneSlab a2;
        return new StringBuilder().insert(0, super.getLocalizedName()).append(".").append(BlockStoneSlabNew$EnumType.byMetadata(a).getName()).toString();
    }

    @Override
    public Object getVariant(ItemStack a) {
        return BlockStoneSlabNew$EnumType.byMetadata(a.getMetadata() & 7);
    }
}

