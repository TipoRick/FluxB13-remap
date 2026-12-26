/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces$Start;
import net.minecraft.world.gen.structure.StructureVillagePieces$Village;

public class StructureVillagePieces$House2
extends StructureVillagePieces$Village {
    private boolean hasMadeChest;
    private static final List villageBlacksmithChestContents;

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureVillagePieces$House2 a5;
        if (a5.field_143015_k < 0) {
            StructureVillagePieces$House2 structureVillagePieces$House2 = a5;
            structureVillagePieces$House2.field_143015_k = structureVillagePieces$House2.getAverageGroundLevel(a, a3);
            if (structureVillagePieces$House2.field_143015_k < 0) {
                return true;
            }
            StructureVillagePieces$House2 structureVillagePieces$House22 = a5;
            a5.hasMadeChest.offset(0, structureVillagePieces$House22.field_143015_k - structureVillagePieces$House22.hasMadeChest.minY + 6 - 1, 0);
        }
        StructureVillagePieces$House2 structureVillagePieces$House2 = a5;
        World world = a;
        StructureVillagePieces$House2 structureVillagePieces$House23 = a5;
        World world2 = a;
        StructureVillagePieces$House2 structureVillagePieces$House24 = a5;
        World world3 = a;
        StructureVillagePieces$House2 structureVillagePieces$House25 = a5;
        World world4 = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureVillagePieces$House2 structureVillagePieces$House26 = a5;
        World world5 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureVillagePieces$House2 structureVillagePieces$House27 = a5;
        World world6 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        StructureVillagePieces$House2 structureVillagePieces$House28 = a5;
        World world7 = a;
        StructureBoundingBox structureBoundingBox4 = a3;
        StructureVillagePieces$House2 structureVillagePieces$House29 = a5;
        World world8 = a;
        a5.fillWithBlocks(world8, a3, 0, 1, 0, 9, 4, 6, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureVillagePieces$House29.fillWithBlocks(world8, a3, 0, 0, 0, 9, 0, 6, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        structureVillagePieces$House29.fillWithBlocks(a, a3, 0, 4, 0, 9, 4, 6, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        a5.fillWithBlocks(a, structureBoundingBox4, 0, 5, 0, 9, 5, 6, Blocks.double_wooden_slab.getDefaultState(), Blocks.double_wooden_slab.getDefaultState(), false);
        a5.fillWithBlocks(world7, structureBoundingBox4, 1, 5, 1, 8, 5, 5, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureVillagePieces$House28.fillWithBlocks(world7, a3, 1, 1, 0, 2, 3, 0, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        structureVillagePieces$House28.fillWithBlocks(a, a3, 0, 1, 0, 0, 4, 0, Blocks.mossy_cobblestone.getDefaultState(), Blocks.mossy_cobblestone.getDefaultState(), false);
        a5.fillWithBlocks(a, structureBoundingBox3, 3, 1, 0, 3, 4, 0, Blocks.mossy_cobblestone.getDefaultState(), Blocks.mossy_cobblestone.getDefaultState(), false);
        a5.fillWithBlocks(world6, structureBoundingBox3, 0, 1, 6, 0, 4, 6, Blocks.mossy_cobblestone.getDefaultState(), Blocks.mossy_cobblestone.getDefaultState(), false);
        structureVillagePieces$House27.setBlockState(world6, Blocks.dark_oak_fence.getDefaultState(), 3, 3, 1, a3);
        structureVillagePieces$House27.fillWithBlocks(a, a3, 3, 1, 2, 3, 3, 2, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        a5.fillWithBlocks(a, structureBoundingBox2, 4, 1, 3, 5, 3, 3, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        a5.fillWithBlocks(world5, structureBoundingBox2, 0, 1, 1, 0, 3, 5, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        structureVillagePieces$House26.fillWithBlocks(world5, a3, 1, 1, 6, 5, 3, 6, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        structureVillagePieces$House26.fillWithBlocks(a, a3, 5, 1, 0, 5, 3, 0, Blocks.nether_brick.getDefaultState(), Blocks.nether_brick.getDefaultState(), false);
        a5.fillWithBlocks(a, structureBoundingBox, 9, 1, 0, 9, 3, 0, Blocks.nether_brick.getDefaultState(), Blocks.nether_brick.getDefaultState(), false);
        a5.fillWithBlocks(world4, structureBoundingBox, 6, 1, 4, 9, 4, 6, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        structureVillagePieces$House25.setBlockState(world4, Blocks.flowing_water.getDefaultState(), 7, 1, 5, a3);
        structureVillagePieces$House25.setBlockState(a, Blocks.flowing_water.getDefaultState(), 8, 1, 5, a3);
        a5.setBlockState(world3, Blocks.standing_banner.getDefaultState(), 9, 2, 5, a3);
        structureVillagePieces$House24.setBlockState(world3, Blocks.standing_banner.getDefaultState(), 9, 2, 4, a3);
        structureVillagePieces$House24.fillWithBlocks(a, a3, 7, 2, 4, 8, 2, 5, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a5.setBlockState(world2, Blocks.barrier.getDefaultState(), 6, 1, 3, a3);
        structureVillagePieces$House23.setBlockState(world2, Blocks.standing_sign.getDefaultState(), 6, 2, 3, a3);
        structureVillagePieces$House23.setBlockState(a, Blocks.standing_sign.getDefaultState(), 6, 3, 3, a3);
        structureVillagePieces$House2.setBlockState(world, Blocks.double_stone_slab2.getDefaultState(), 8, 1, 1, a3);
        structureVillagePieces$House2.setBlockState(world, Blocks.birch_fence.getDefaultState(), 0, 2, 2, a3);
        StructureVillagePieces$House2 structureVillagePieces$House210 = a5;
        World world9 = a;
        StructureVillagePieces$House2 structureVillagePieces$House211 = a5;
        World world10 = a;
        StructureVillagePieces$House2 structureVillagePieces$House212 = a5;
        structureVillagePieces$House212.setBlockState(a, Blocks.birch_fence.getDefaultState(), 0, 2, 4, a3);
        structureVillagePieces$House212.setBlockState(a, Blocks.birch_fence.getDefaultState(), 2, 2, 6, a3);
        a5.setBlockState(world10, Blocks.birch_fence.getDefaultState(), 4, 2, 6, a3);
        structureVillagePieces$House211.setBlockState(world10, Blocks.nether_brick.getDefaultState(), 2, 1, 4, a3);
        structureVillagePieces$House211.setBlockState(a, Blocks.lapis_block.getDefaultState(), 2, 2, 4, a3);
        a5.setBlockState(world9, Blocks.dark_oak_fence.getDefaultState(), 1, 1, 5, a3);
        structureVillagePieces$House210.setBlockState(world9, Blocks.melon_stem.getStateById(a5.getMetadataWithOffset(Blocks.melon_stem, 3)), 2, 1, 5, a3);
        structureVillagePieces$House210.setBlockState(a, Blocks.melon_stem.getStateById(a5.getMetadataWithOffset(Blocks.melon_stem, 1)), 1, 1, 4, a3);
        if (!structureVillagePieces$House210.hasMadeChest) {
            if (a3.isVecInside(new BlockPos(a5.getXWithOffset(5, 5), a5.getYWithOffset(1), a5.getZWithOffset(5, 5)))) {
                a5.hasMadeChest = true;
                a5.generateChestContents(a, a3, a2, 5, 1, 5, villageBlacksmithChestContents, 3 + a2.nextInt(6));
            }
        }
        int n = a4 = 6;
        while (true) {
            if (n > 8) break;
            if (a5.getBlockStateFromPos(a, a4, 0, -1, a3).getBlock().getMaterial() == Material.clay) {
                if (a5.getBlockStateFromPos(a, a4, -1, -1, a3).getBlock().getMaterial() != Material.clay) {
                    StructureVillagePieces$House2 structureVillagePieces$House213 = a5;
                    structureVillagePieces$House213.setBlockState(a, Blocks.end_stone.getStateById(structureVillagePieces$House213.getMetadataWithOffset(Blocks.end_stone, 3)), a4, 0, -1, a3);
                }
            }
            n = ++a4;
        }
        int n2 = a4 = 0;
        while (true) {
            int a6;
            if (n2 >= 7) break;
            int n3 = a6 = 0;
            while (true) {
                if (n3 >= 10) break;
                StructureVillagePieces$House2 structureVillagePieces$House214 = a5;
                structureVillagePieces$House214.clearCurrentPositionBlocksUpwards(a, a6, 6, a4, a3);
                structureVillagePieces$House214.replaceAirAndLiquidDownwards(a, Blocks.barrier.getDefaultState(), a6++, -1, a4, a3);
                n3 = a6;
            }
            n2 = ++a4;
        }
        a5.spawnVillagers(a, a3, 7, 1, 1, 1);
        return true;
    }

    @Override
    public int func_180779_c(int a, int a2) {
        return 3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        StructureVillagePieces$House2 a;
        void a2;
        void v0 = a2;
        super.writeStructureToNBT((NBTTagCompound)v0);
        v0.setBoolean("Chest", a.hasMadeChest);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureVillagePieces$House2 a2;
        super.readStructureFromNBT((NBTTagCompound)a);
        a2.hasMadeChest = nBTTagCompound.getBoolean("Chest");
    }

    public static StructureVillagePieces$House2 func_175855_a(StructureVillagePieces$Start a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        StructureBoundingBox a9 = StructureBoundingBox.getComponentToAddBoundingBox(a4, a5, a6, 0, 0, 0, 10, 6, 7, a7);
        if (StructureVillagePieces$House2.canVillageGoDeeper(a9) && StructureComponent.findIntersecting(a2, a9) == null) {
            return new StructureVillagePieces$House2(a, a8, a3, a9, a7);
        }
        return null;
    }

    public static StructureVillagePieces$House2() {
        Object[] objectArray = new WeightedRandomChestContent[17];
        objectArray[0] = new WeightedRandomChestContent(Items.blaze_powder, 0, 1, 3, 3);
        objectArray[1] = new WeightedRandomChestContent(Items.magma_cream, 0, 1, 5, 10);
        objectArray[2] = new WeightedRandomChestContent(Items.record_13, 0, 1, 3, 5);
        objectArray[3] = new WeightedRandomChestContent(Items.record_chirp, 0, 1, 3, 15);
        objectArray[4] = new WeightedRandomChestContent(Items.beef, 0, 1, 3, 15);
        objectArray[5] = new WeightedRandomChestContent(Items.cookie, 0, 1, 1, 5);
        objectArray[6] = new WeightedRandomChestContent(Items.painting, 0, 1, 1, 5);
        objectArray[7] = new WeightedRandomChestContent(Items.leather_chestplate, 0, 1, 1, 5);
        objectArray[8] = new WeightedRandomChestContent(Items.golden_chestplate, 0, 1, 1, 5);
        objectArray[9] = new WeightedRandomChestContent(Items.leather_helmet, 0, 1, 1, 5);
        objectArray[10] = new WeightedRandomChestContent(Items.leather_boots, 0, 1, 1, 5);
        objectArray[11] = new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.crafting_table), 0, 3, 7, 5);
        objectArray[12] = new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.wheat), 0, 3, 7, 5);
        objectArray[13] = new WeightedRandomChestContent(Items.oak_door, 0, 1, 1, 3);
        objectArray[14] = new WeightedRandomChestContent(Items.melon, 0, 1, 1, 1);
        objectArray[15] = new WeightedRandomChestContent(Items.feather, 0, 1, 1, 1);
        objectArray[16] = new WeightedRandomChestContent(Items.fermented_spider_eye, 0, 1, 1, 1);
        villageBlacksmithChestContents = Lists.newArrayList((Object[])objectArray);
    }

    /*
     * WARNING - void declaration
     */
    public StructureVillagePieces$House2(StructureVillagePieces$Start structureVillagePieces$Start, int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        StructureVillagePieces$House2 a4;
        StructureVillagePieces$House2 structureVillagePieces$House2 = a4;
        super((StructureVillagePieces$Start)a3, (int)a2);
        structureVillagePieces$House2.field_143015_k = a;
        structureVillagePieces$House2.hasMadeChest = structureBoundingBox;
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
}

