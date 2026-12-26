/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRailBase$EnumRailDirection;
import net.minecraft.block.BlockRailDetector$1;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BreakingFour$1;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockRailPowered
extends BlockRailBase {
    public static final PropertyBool POWERED;
    public static final PropertyEnum SHAPE;

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockRailPowered a2;
        return a2.getDefaultState().withProperty(SHAPE, (Comparable)((Object)BlockRailBase$EnumRailDirection.byMetadata(a & 7))).withProperty(POWERED, Boolean.valueOf((a & 8) > 0));
    }

    public static BlockRailPowered() {
        SHAPE = PropertyEnum.create("shape", BlockRailBase$EnumRailDirection.class, new BlockRailDetector$1());
        POWERED = PropertyBool.create("powered");
    }

    @Override
    public BlockState createBlockState() {
        BlockRailPowered a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = SHAPE;
        iPropertyArray[1] = POWERED;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public IProperty getShapeProperty() {
        return SHAPE;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((BlockRailBase$EnumRailDirection)((Object)a.getValue(SHAPE))).getMetadata();
        if (((Boolean)a.getValue(POWERED)).booleanValue()) {
            a2 |= 8;
        }
        return a2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean func_176566_a(World a, BlockPos a2, IBlockState a3, boolean a4, int a5) {
        BlockRailPowered blockRailPowered;
        BlockRailPowered a6;
        if (a5 >= 8) {
            return false;
        }
        BlockPos blockPos = a2;
        int a7 = blockPos.getY();
        int a8 = blockPos.getX();
        int a9 = blockPos.getZ();
        boolean a10 = true;
        BlockRailBase$EnumRailDirection a11 = (BlockRailBase$EnumRailDirection)((Object)a3.getValue(SHAPE));
        switch (BreakingFour$1.field_178419_a[a11.ordinal()]) {
            case 1: {
                if (a4) {
                    blockRailPowered = a6;
                    ++a9;
                    break;
                }
                --a9;
                blockRailPowered = a6;
                break;
            }
            case 2: {
                if (a4) {
                    blockRailPowered = a6;
                    --a7;
                    break;
                }
                ++a7;
                blockRailPowered = a6;
                break;
            }
            case 3: {
                if (a4) {
                    --a7;
                } else {
                    ++a7;
                    ++a8;
                    a10 = false;
                }
                a11 = BlockRailBase$EnumRailDirection.ASCENDING_WEST;
                blockRailPowered = a6;
                break;
            }
            case 4: {
                if (a4) {
                    ++a8;
                    --a7;
                    a10 = false;
                } else {
                    ++a7;
                }
                a11 = BlockRailBase$EnumRailDirection.ASCENDING_WEST;
                blockRailPowered = a6;
                break;
            }
            case 5: {
                if (a4) {
                    ++a9;
                } else {
                    --a9;
                    ++a8;
                    a10 = false;
                }
                a11 = BlockRailBase$EnumRailDirection.ASCENDING_SOUTH;
                blockRailPowered = a6;
                break;
            }
            case 6: {
                if (a4) {
                    ++a8;
                    ++a9;
                    a10 = false;
                } else {
                    --a9;
                }
                a11 = BlockRailBase$EnumRailDirection.ASCENDING_SOUTH;
            }
            default: {
                blockRailPowered = a6;
            }
        }
        World world = a;
        if (blockRailPowered.func_176567_a(a, new BlockPos(a7, a8, a9), a4, a5, a11)) {
            return true;
        }
        if (a10) {
            if (a6.func_176567_a(a, new BlockPos(a7, a8 - 1, a9), a4, a5, a11)) {
                return true;
            }
        }
        return false;
    }

    public boolean func_176567_a(World a, BlockPos a2, boolean a3, int a4, BlockRailBase$EnumRailDirection a5) {
        BlockRailPowered a6;
        IBlockState a7 = a.getBlockState(a2);
        if (a7.getBlock() != a6) {
            return false;
        }
        BlockRailBase$EnumRailDirection a8 = (BlockRailBase$EnumRailDirection)((Object)a7.getValue(SHAPE));
        if (a5 != BlockRailBase$EnumRailDirection.ASCENDING_WEST || a8 != BlockRailBase$EnumRailDirection.ASCENDING_SOUTH && a8 != BlockRailBase$EnumRailDirection.NORTH_WEST && a8 != BlockRailBase$EnumRailDirection.SOUTH_EAST) {
            if (a5 != BlockRailBase$EnumRailDirection.ASCENDING_SOUTH || a8 != BlockRailBase$EnumRailDirection.ASCENDING_WEST && a8 != BlockRailBase$EnumRailDirection.ASCENDING_NORTH && a8 != BlockRailBase$EnumRailDirection.NORTH_SOUTH) {
                if (((Boolean)a7.getValue(POWERED)).booleanValue()) {
                    if (a.checkLight(a2)) {
                        return true;
                    }
                    return a6.func_176566_a(a, a2, a7, a3, a4 + 1);
                }
                return false;
            }
            return false;
        }
        return false;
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
     */
    @Override
    public void onNeighborChangedInternal(World a, BlockPos a, IBlockState a, Block a) {
        a = (Boolean)a.getValue(BlockRailPowered.POWERED);
        if (a.checkLight(a)) ** GOTO lbl-1000
        if (a.func_176566_a(a, a, a, true, 0)) ** GOTO lbl-1000
        if (a.func_176566_a(a, a, a, false, 0)) lbl-1000:
        // 3 sources

        {
            v0 = true;
        } else {
            v0 = false;
        }
        a = v0;
        if (a != a) {
            v1 = a;
            a.setBlockState(a, v1.withProperty(BlockRailPowered.POWERED, Boolean.valueOf(a)), 3);
            a.updateComparatorOutputLevel(a.up(), a);
            if (((BlockRailBase$EnumRailDirection)v1.getValue(BlockRailPowered.SHAPE)).isAscending()) {
                a.updateComparatorOutputLevel(a.east(), a);
            }
        }
    }
}

