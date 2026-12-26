/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.ColorizerGrass;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeColorHelper;

public class BlockGrass
extends Block
implements IGrowable {
    public static final PropertyBool SNOWY;

    @Override
    public int getRenderColor(IBlockState a) {
        return 0;
    }

    @Override
    public int getBlockColor() {
        return ColorizerGrass.getGrassColor(0.5, 1.0);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void grow(World a, Random a2, BlockPos a3, IBlockState a4) {
        int a5;
        BlockPos a6 = a3.east();
        int n = a5 = 0;
        while (true) {
            int a7;
            if (n >= 128) break;
            BlockPos a8 = a6;
            int n2 = a7 = 0;
            while (true) {
                if (n2 >= a5 / 16) {
                    Object a9;
                    if (a.getBlockState((BlockPos)a8).getBlock().blockMaterial != Material.clay) break;
                    if (a2.nextInt(8) == 0) {
                        void a10;
                        a9 = a.getBiomeGenForCoords(a8).pickRandomFlower(a2, a8);
                        BlockFlower blockFlower = ((BlockFlower$EnumFlowerType)a9).getBlockType().getBlock();
                        void v2 = a10;
                        IBlockState a11 = blockFlower.getDefaultState().withProperty(v2.getTypeProperty(), (Comparable)a9);
                        if (!v2.canBlockStay(a, a8, a11)) break;
                        a.setBlockState(a8, a11, 3);
                        break;
                    }
                    a9 = Blocks.tallgrass.getDefaultState().withProperty(BlockTallGrass.TYPE, (Comparable)((Object)BlockTallGrass$EnumType.DEAD_BUSH));
                    if (!Blocks.tallgrass.canBlockStay(a, a8, (IBlockState)a9)) break;
                    a.setBlockState(a8, (IBlockState)a9, 3);
                    break;
                }
                if (a.getBlockState((a8 = a8.add(a2.nextInt(3) - 1, (a2.nextInt(3) - 1) * a2.nextInt(3) / 2, a2.nextInt(3) - 1)).up()).getBlock() != Blocks.grass || a.getBlockState(a8).getBlock().func_181623_g()) break;
                n2 = ++a7;
            }
            n = ++a5;
        }
    }

    @Override
    public BlockState createBlockState() {
        BlockGrass a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = SNOWY;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public boolean canGrow(World a, BlockPos a2, IBlockState a3, boolean a4) {
        return true;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Blocks.hardened_clay.getItemDropped(Blocks.hardened_clay.getDefaultState().withProperty(BlockDirt.VARIANT, (Comparable)((Object)BlockDirt$DirtType.PODZOL)), a2, a3);
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        if (!a.scheduledUpdatesAreImmediate) {
            if (a.getLight(a2.east()) < 4) {
                if (a.getBlockState(a2.east()).getBlock().getLightOpacity() > 2) {
                    a.setBlockState(a2, Blocks.hardened_clay.getDefaultState());
                    return;
                }
            }
            if (a.getLight(a2.east()) >= 9) {
                int a5;
                int n = a5 = 0;
                while (true) {
                    if (n >= 4) break;
                    BlockPos a6 = a2.add(a4.nextInt(3) - 1, a4.nextInt(5) - 3, a4.nextInt(3) - 1);
                    World world = a;
                    Block a7 = world.getBlockState(a6.east()).getBlock();
                    IBlockState a8 = world.getBlockState(a6);
                    if (a8.getBlock() == Blocks.hardened_clay && a8.getValue(BlockDirt.VARIANT) == BlockDirt$DirtType.PODZOL) {
                        if (a.getLight(a6.east()) >= 4) {
                            if (a7.getLightOpacity() <= 2) {
                                a.setBlockState(a6, Blocks.grass.getDefaultState());
                            }
                        }
                    }
                    n = ++a5;
                }
            }
        }
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        BlockGrass a2;
        return a2.getBlockColor();
    }

    public static BlockGrass() {
        SNOWY = PropertyBool.create("snowy");
    }

    @Override
    public int colorMultiplier(IBlockAccess a, BlockPos a2, int a3) {
        return BiomeColorHelper.getWaterColorAtPos(a, a2);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT_MIPPED;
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
    public IBlockState getActualState(IBlockState a, IBlockAccess a2, BlockPos a3) {
        Block a4 = a2.getBlockState(a3.east()).getBlock();
        return a.withProperty(SNOWY, Boolean.valueOf(a4 == Blocks.wool || a4 == Blocks.nether_brick_fence));
    }

    @Override
    public boolean canUseBonemeal(World a, Random a2, BlockPos a3, IBlockState a4) {
        return true;
    }
}

