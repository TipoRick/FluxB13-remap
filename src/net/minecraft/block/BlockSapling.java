/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.BlockRailPowered$2;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenBigTree;
import net.minecraft.world.gen.feature.WorldGenCanopyTree;
import net.minecraft.world.gen.feature.WorldGenForest;
import net.minecraft.world.gen.feature.WorldGenMegaJungle;
import net.minecraft.world.gen.feature.WorldGenMegaPineTree;
import net.minecraft.world.gen.feature.WorldGenSavannaTree;
import net.minecraft.world.gen.feature.WorldGenTaiga2;
import net.minecraft.world.gen.feature.WorldGenTrees;

public class BlockSapling
extends BlockBush
implements IGrowable {
    public static final PropertyInteger STAGE;
    public static final PropertyEnum TYPE;

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int n;
        BlockPlanks$EnumType[] blockPlanks$EnumTypeArray = BlockPlanks$EnumType.values();
        int n2 = blockPlanks$EnumTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a4;
            BlockPlanks$EnumType blockPlanks$EnumType = blockPlanks$EnumTypeArray[n];
            a3.add(new ItemStack(a, 1, a4.getMetadata()));
            n3 = ++n;
        }
    }

    private boolean func_181624_a(World a, BlockPos a2, int a3, int a4, BlockPlanks$EnumType a5) {
        BlockSapling a6;
        if (a6.isTypeAt(a, a2.add(a3, 0, a4), a5)) {
            if (a6.isTypeAt(a, a2.add(a3 + 1, 0, a4), a5)) {
                if (a6.isTypeAt(a, a2.add(a3, 0, a4 + 1), a5)) {
                    if (a6.isTypeAt(a, a2.add(a3 + 1, 0, a4 + 1), a5)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public int damageDropped(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((BlockPlanks$EnumType)((Object)a.getValue(TYPE))).getMetadata();
        return a2 |= (Integer)a.getValue(STAGE) << 3;
    }

    @Override
    public void grow(World a, Random a2, BlockPos a3, IBlockState a4) {
        BlockSapling a5;
        a5.updateTick(a, a3, a4, a2);
    }

    public boolean isTypeAt(World a, BlockPos a2, BlockPlanks$EnumType a3) {
        BlockSapling a4;
        IBlockState a5 = a.getBlockState(a2);
        if (a5.getBlock() == a4 && a5.getValue(TYPE) == a3) {
            return true;
        }
        return false;
    }

    @Override
    public boolean canUseBonemeal(World a, Random a2, BlockPos a3, IBlockState a4) {
        if ((double)a.rand.nextFloat() < 0.45) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        BlockSapling a5;
        if ((Integer)a3.getValue(STAGE) == 0) {
            a.setBlockState(a2, a3.cycleProperty(STAGE), 4);
            return;
        }
        a5.grow(a, a2, a3, a4);
    }

    @Override
    public String getLocalizedName() {
        BlockSapling a;
        return StatCollector.translateToLocal(new StringBuilder().insert(0, a.getLocalizedName()).append(".").append(BlockPlanks$EnumType.OAK.getName()).append(".name").toString());
    }

    public static BlockSapling() {
        TYPE = PropertyEnum.create("type", BlockPlanks$EnumType.class);
        STAGE = PropertyInteger.create("stage", 0, 1);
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

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void grow(World a, BlockPos a, IBlockState a, Random a) {
        block29: {
            block28: {
                block27: {
                    block26: {
                        a = a.nextInt(10) == 0 ? new WorldGenBigTree(true) : new WorldGenTrees(true);
                        a = 0;
                        a = 0;
                        a = false;
                        block0 : switch (BlockRailPowered$2.field_180121_a[((BlockPlanks$EnumType)a.getValue(BlockSapling.TYPE)).ordinal()]) {
                            case 1: {
                                v0 = a = 0;
lbl21:
                                // 2 sources

                                while (true) {
                                    if (v0 >= -1) {
                                        v1 = a = 0;
                                        break block26;
                                    }
                                    v2 = a;
lbl28:
                                    // 2 sources

                                    while (true) {
                                        if (v2) break block0;
                                        a = 0;
                                        a = 0;
                                        a = new WorldGenTaiga2(true);
                                        break block0;
                                        break;
                                    }
                                    break;
                                }
                            }
                            case 2: {
                                a = new WorldGenForest(true, false);
                                break;
                            }
                            case 3: {
                                a = Blocks.mossy_cobblestone.getDefaultState().withProperty(BlockOldLog.VARIANT, (Comparable)BlockPlanks$EnumType.ACACIA);
                                a = Blocks.leaves2.getDefaultState().withProperty(BlockOldLeaf.VARIANT, (Comparable)BlockPlanks$EnumType.ACACIA).withProperty(BlockLeaves.CHECK_DECAY, Boolean.valueOf(false));
                                v3 = a = 0;
lbl57:
                                // 2 sources

                                while (true) {
                                    if (v3 >= -1) {
                                        v4 = a = 0;
                                        break block27;
                                    }
                                    v5 = a;
lbl64:
                                    // 2 sources

                                    while (true) {
                                        if (v5) break block0;
                                        a = 0;
                                        a = 0;
                                        a = new WorldGenTrees(true, 4 + a.nextInt(7), a, a, false);
                                        break block0;
                                        break;
                                    }
                                    break;
                                }
                            }
                            case 4: {
                                a = new WorldGenSavannaTree(true);
                                break;
                            }
                            case 5: {
                                v6 = a = 0;
lbl93:
                                // 2 sources

                                while (true) {
                                    if (v6 >= -1) {
                                        v7 = a = 0;
                                        break block28;
                                    }
                                    v8 = a;
lbl100:
                                    // 2 sources

                                    while (true) {
                                        if (v8) break block0;
                                        return;
                                    }
                                    break;
                                }
                            }
                        }
                        break block29;
                    }
                    while (v1 >= -1) {
                        if (a.func_181624_a(a, a, a, a, BlockPlanks$EnumType.DARK_OAK)) {
                            a = new WorldGenMegaPineTree(false, a.nextBoolean());
                            v2 = a = true;
                            ** continue;
                        }
                        v1 = --a;
                    }
                    v0 = --a;
                    ** while (true)
                }
                while (v4 >= -1) {
                    if (a.func_181624_a(a, a, a, a, BlockPlanks$EnumType.ACACIA)) {
                        a = new WorldGenMegaJungle(true, 10, 20, a, a);
                        v5 = a = true;
                        ** continue;
                    }
                    v4 = --a;
                }
                v3 = --a;
                ** while (true)
            }
            while (v7 >= -1) {
                if (a.func_181624_a(a, a, a, a, BlockPlanks$EnumType.JUNGLE)) {
                    a = new WorldGenCanopyTree(true);
                    v8 = a = true;
                    ** continue;
                }
                v7 = --a;
            }
            v6 = --a;
            ** while (true)
        }
        a = Blocks.obsidian.getDefaultState();
        v9 = a;
        if (a) {
            v9.setBlockState(a.add(a, 0, a), a, 4);
            a.setBlockState(a.add(a + 1, 0, a), a, 4);
            a.setBlockState(a.add(a, 0, a + 1), a, 4);
            a.setBlockState(a.add(a + 1, 0, a + 1), a, 4);
            v10 = a;
        } else {
            v9.setBlockState(a, a, 4);
            v10 = a;
        }
        if (!v10.generate(a, a, a.add(a, 0, a))) {
            v11 = a;
            if (a) {
                v11.setBlockState(a.add(a, 0, a), a, 4);
                a.setBlockState(a.add(a + 1, 0, a), a, 4);
                a.setBlockState(a.add(a, 0, a + 1), a, 4);
                a.setBlockState(a.add(a + 1, 0, a + 1), a, 4);
                return;
            }
            v11.setBlockState(a, a, 4);
        }
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockSapling a2;
        return a2.getDefaultState().withProperty(TYPE, (Comparable)((Object)BlockPlanks$EnumType.byMetadata(a & 7))).withProperty(STAGE, Integer.valueOf((a & 8) >> 3));
    }

    @Override
    public BlockState createBlockState() {
        BlockSapling a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = TYPE;
        iPropertyArray[1] = STAGE;
        return new BlockState(a, iPropertyArray);
    }

    public void generateTree(World a, BlockPos a2, IBlockState a3, Random a4) {
        if (!a.scheduledUpdatesAreImmediate) {
            BlockSapling a5;
            World world = a;
            super.updateTick(world, a2, a3, a4);
            if (world.getLight(a2.east()) >= 9) {
                if (a4.nextInt(7) == 0) {
                    a5.updateTick(a, a2, a3, a4);
                }
            }
        }
    }

    @Override
    public boolean canGrow(World a, BlockPos a2, IBlockState a3, boolean a4) {
        return true;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockPlanks$EnumType)((Object)a.getValue(TYPE))).getMetadata();
    }
}

