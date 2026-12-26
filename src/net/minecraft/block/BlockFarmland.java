/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockSilverfish$1;
import net.minecraft.block.BlockStem;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFarmland
extends Block {
    public static final PropertyInteger MOISTURE;

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        return Item.getItemFromBlock(Blocks.hardened_clay);
    }

    @Override
    public BlockState createBlockState() {
        BlockFarmland a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = MOISTURE;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Blocks.hardened_clay.getItemDropped(Blocks.hardened_clay.getDefaultState().withProperty(BlockDirt.VARIANT, (Comparable)((Object)BlockDirt$DirtType.PODZOL)), a2, a3);
    }

    public static BlockFarmland() {
        MOISTURE = PropertyInteger.create("moisture", 0, 7);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockFarmland a2;
        return a2.getDefaultState().withProperty(MOISTURE, Integer.valueOf(a & 7));
    }

    private boolean hasCrops(World a, BlockPos a2) {
        Block a3 = a.getBlockState(a2.east()).getBlock();
        if (a3 instanceof BlockCrops || a3 instanceof BlockStem) {
            return true;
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

    private boolean hasWater(World a, BlockPos a2) {
        for (BlockPos$MutableBlockPos a3 : BlockPos.getAllInBox(a2.add(-4, 0, -4), a2.add(4, 1, 4))) {
            if (a.getBlockState(a3).getBlock().getMaterial() != Material.coral) continue;
            return true;
        }
        return false;
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        BlockFarmland a5;
        int a6 = (Integer)a3.getValue(MOISTURE);
        if (!a5.hasWater(a, a2) && !a.isBlockPowered(a2.east())) {
            if (a6 > 0) {
                a.setBlockState(a2, a3.withProperty(MOISTURE, Integer.valueOf(a6 - 1)), 2);
                return;
            }
            if (!a5.hasCrops(a, a2)) {
                a.setBlockState(a2, Blocks.hardened_clay.getDefaultState());
                return;
            }
        } else if (a6 < 7) {
            a.setBlockState(a2, a3.withProperty(MOISTURE, Integer.valueOf(7)), 2);
        }
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return (Integer)a.getValue(MOISTURE);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onNeighborBlockChange(World world, BlockPos blockPos, IBlockState iBlockState, Block block) {
        void a;
        void a2;
        void a3;
        BlockFarmland a4;
        void a5;
        void v0 = a5;
        super.onNeighborBlockChange((World)v0, (BlockPos)a3, (IBlockState)a2, (Block)a);
        if (v0.getBlockState(blockPos.east()).getBlock().getMaterial().getCanBurn()) {
            a5.setBlockState((BlockPos)a3, Blocks.hardened_clay.getDefaultState());
        }
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World a, BlockPos a2, IBlockState a3) {
        return new AxisAlignedBB(a2.getY(), a2.getX(), a2.getZ(), a2.getY() + 1, a2.getX() + 1, a2.getZ() + 1);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public boolean shouldSideBeRendered(IBlockAccess a, BlockPos a2, EnumFacing a3) {
        switch (BlockSilverfish$1.field_180178_a[a3.ordinal()]) {
            case 1: {
                return true;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                Block a4 = a.getBlockState(a2).getBlock();
                if (a4.requiresUpdates() || a4 == Blocks.quartz_block) break;
                return true;
            }
            default: {
                BlockFarmland a5;
                return super.shouldSideBeRendered(a, a2, a3);
            }
        }
        return false;
    }

    @Override
    public void onFallenUpon(World a, BlockPos a2, Entity a3, float a4) {
        if (a3 instanceof EntityLivingBase) {
            BlockFarmland a5;
            if (!a.scheduledUpdatesAreImmediate && a.rand.nextFloat() < a4 - 0.5f) {
                if (!(a3 instanceof EntityPlayer) && !a.getGameRules().getBoolean("mobGriefing")) {
                    return;
                }
                a.setBlockState(a2, Blocks.hardened_clay.getDefaultState());
            }
            super.onFallenUpon(a, a2, a3, a4);
        }
    }
}

