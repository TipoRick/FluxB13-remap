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
import net.minecraft.block.BlockSandStone$EnumType;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$Feature;
import net.minecraft.world.gen.structure.StructureBoundingBox;

public class ComponentScatteredFeaturePieces$DesertPyramid
extends ComponentScatteredFeaturePieces$Feature {
    private static final List itemsToGenerateInTemple;
    private boolean[] field_74940_h;

    @Override
    public void writeStructureToNBT(NBTTagCompound a) {
        ComponentScatteredFeaturePieces$DesertPyramid a2;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid = a2;
        super.readStructureFromNBT(a);
        componentScatteredFeaturePieces$DesertPyramid.field_74940_h[0] = a.getBoolean("hasPlacedChest0");
        componentScatteredFeaturePieces$DesertPyramid.field_74940_h[1] = a.getBoolean("hasPlacedChest1");
        componentScatteredFeaturePieces$DesertPyramid.field_74940_h[2] = a.getBoolean("hasPlacedChest2");
        componentScatteredFeaturePieces$DesertPyramid.field_74940_h[3] = a.getBoolean("hasPlacedChest3");
    }

    /*
     * WARNING - void declaration
     */
    public ComponentScatteredFeaturePieces$DesertPyramid(Random random, int n, int n2) {
        super((Random)a3, (int)a2, 64, (int)a, 21, 15, 21);
        void a;
        void a2;
        void a3;
        ComponentScatteredFeaturePieces$DesertPyramid a4;
        a4.field_74940_h = new boolean[4];
    }

    public ComponentScatteredFeaturePieces$DesertPyramid() {
        ComponentScatteredFeaturePieces$DesertPyramid a;
        a.field_74940_h = new boolean[4];
    }

    @Override
    public void readStructureFromNBT(NBTTagCompound a) {
        ComponentScatteredFeaturePieces$DesertPyramid a2;
        NBTTagCompound nBTTagCompound = a;
        super.writeStructureToNBT(nBTTagCompound);
        NBTTagCompound nBTTagCompound2 = a;
        nBTTagCompound2.setBoolean("hasPlacedChest0", a2.field_74940_h[0]);
        nBTTagCompound2.setBoolean("hasPlacedChest1", a2.field_74940_h[1]);
        nBTTagCompound.setBoolean("hasPlacedChest2", a2.field_74940_h[2]);
        nBTTagCompound.setBoolean("hasPlacedChest3", a2.field_74940_h[3]);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBoundingBox) {
        int a;
        int a2;
        int a3;
        int a4;
        void a5;
        void a6;
        ComponentScatteredFeaturePieces$DesertPyramid a7;
        a7.fillWithBlocks((World)a6, (StructureBoundingBox)a5, 0, -4, 0, a7.scatteredFeatureSizeZ - 1, 0, a7.scatteredFeatureSizeY - 1, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        int n = a4 = 1;
        while (true) {
            if (n > 9) break;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid = a7;
            int n2 = a4;
            int n3 = a4;
            int n4 = a4;
            componentScatteredFeaturePieces$DesertPyramid.fillWithBlocks((World)a6, (StructureBoundingBox)a5, n2, n3, n2, a7.scatteredFeatureSizeZ - 1 - n3, n4, a7.scatteredFeatureSizeY - 1 - n4, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
            int n5 = a4 + 1;
            int n6 = a4;
            int n7 = a4++;
            componentScatteredFeaturePieces$DesertPyramid.fillWithBlocks((World)a6, (StructureBoundingBox)a5, n5, n6, a4 + 1, a7.scatteredFeatureSizeZ - 2 - n6, n7, a7.scatteredFeatureSizeY - 2 - n7, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
            n = a4;
        }
        int n8 = a4 = 0;
        while (n8 < a7.scatteredFeatureSizeZ) {
            int n9 = a3 = 0;
            while (n9 < a7.scatteredFeatureSizeY) {
                a2 = -5;
                a7.setBlockState((World)a6, Blocks.gold_block.getDefaultState(), a4, a2, a3++, (StructureBoundingBox)a5);
                n9 = a3;
            }
            n8 = ++a4;
        }
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid = a7;
        void v11 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid2 = a7;
        void v13 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid3 = a7;
        void v15 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid4 = a7;
        void v17 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid5 = a7;
        void v19 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid6 = a7;
        void v21 = a6;
        void v22 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid7 = a7;
        void v24 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid8 = a7;
        void v26 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid9 = a7;
        a4 = componentScatteredFeaturePieces$DesertPyramid9.getMetadataWithOffset(Blocks.soul_sand, 3);
        a3 = componentScatteredFeaturePieces$DesertPyramid9.getMetadataWithOffset(Blocks.soul_sand, 2);
        a2 = componentScatteredFeaturePieces$DesertPyramid9.getMetadataWithOffset(Blocks.soul_sand, 0);
        int a8 = componentScatteredFeaturePieces$DesertPyramid9.getMetadataWithOffset(Blocks.soul_sand, 1);
        int a9 = ~EnumDyeColor.GRAY.getDyeDamage() & 0xF;
        int a10 = ~EnumDyeColor.GREEN.getDyeDamage() & 0xF;
        a7.fillWithBlocks((World)v26, (StructureBoundingBox)a5, 0, 0, 0, 4, 9, 4, Blocks.gold_block.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid8.fillWithBlocks((World)v26, (StructureBoundingBox)a5, 1, 10, 1, 3, 10, 3, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid8.replaceAirAndLiquidDownwards((World)a6, Blocks.soul_sand.getStateById(a4), 2, 10, 0, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v24, Blocks.soul_sand.getStateById(a3), 2, 10, 4, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid7.replaceAirAndLiquidDownwards((World)v24, Blocks.soul_sand.getStateById(a2), 0, 10, 2, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid7.replaceAirAndLiquidDownwards((World)v22, Blocks.soul_sand.getStateById(a8), 4, 10, 2, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid10 = a7;
        componentScatteredFeaturePieces$DesertPyramid10.fillWithBlocks((World)v22, (StructureBoundingBox)a5, componentScatteredFeaturePieces$DesertPyramid10.scatteredFeatureSizeZ - 5, 0, 0, a7.scatteredFeatureSizeZ - 1, 9, 4, Blocks.gold_block.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid11 = a7;
        componentScatteredFeaturePieces$DesertPyramid11.fillWithBlocks((World)v22, (StructureBoundingBox)a5, componentScatteredFeaturePieces$DesertPyramid11.scatteredFeatureSizeZ - 4, 10, 1, a7.scatteredFeatureSizeZ - 2, 10, 3, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid12 = a7;
        componentScatteredFeaturePieces$DesertPyramid12.replaceAirAndLiquidDownwards((World)v22, Blocks.soul_sand.getStateById(a4), componentScatteredFeaturePieces$DesertPyramid12.scatteredFeatureSizeZ - 3, 10, 0, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid13 = a7;
        componentScatteredFeaturePieces$DesertPyramid13.replaceAirAndLiquidDownwards((World)v22, Blocks.soul_sand.getStateById(a3), componentScatteredFeaturePieces$DesertPyramid13.scatteredFeatureSizeZ - 3, 10, 4, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v21, Blocks.soul_sand.getStateById(a2), a7.scatteredFeatureSizeZ - 5, 10, 2, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid6.replaceAirAndLiquidDownwards((World)v21, Blocks.soul_sand.getStateById(a8), a7.scatteredFeatureSizeZ - 1, 10, 2, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid6.fillWithBlocks((World)a6, (StructureBoundingBox)a5, 8, 0, 0, 12, 4, 4, Blocks.gold_block.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a7.fillWithBlocks((World)v19, (StructureBoundingBox)a5, 9, 1, 0, 11, 3, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid5.replaceAirAndLiquidDownwards((World)v19, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 9, 1, 1, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid5.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 9, 2, 1, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v17, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 9, 3, 1, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid4.replaceAirAndLiquidDownwards((World)v17, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 10, 3, 1, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid4.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 11, 3, 1, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v15, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 11, 2, 1, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid3.replaceAirAndLiquidDownwards((World)v15, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 11, 1, 1, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid3.fillWithBlocks((World)a6, (StructureBoundingBox)a5, 4, 1, 1, 8, 3, 3, Blocks.gold_block.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a7.fillWithBlocks((World)v13, (StructureBoundingBox)a5, 4, 1, 2, 8, 2, 2, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid2.fillWithBlocks((World)v13, (StructureBoundingBox)a5, 12, 1, 1, 16, 3, 3, Blocks.gold_block.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid2.fillWithBlocks((World)a6, (StructureBoundingBox)a5, 12, 1, 2, 16, 2, 2, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid.fillWithBlocks((World)v11, (StructureBoundingBox)a5, 5, 4, 5, a7.scatteredFeatureSizeZ - 6, 4, a7.scatteredFeatureSizeY - 6, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid.fillWithBlocks((World)v11, (StructureBoundingBox)a5, 9, 4, 9, 11, 4, 11, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        void v32 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid14 = a7;
        void v34 = a6;
        void v35 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid15 = a7;
        void v37 = a6;
        void v38 = a5;
        void v39 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid16 = a7;
        void v41 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid17 = a7;
        void v43 = a6;
        void v44 = a5;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid18 = a7;
        void v46 = a6;
        void v47 = a5;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid19 = a7;
        componentScatteredFeaturePieces$DesertPyramid19.fillWithBlocks((World)a6, (StructureBoundingBox)a5, 8, 1, 8, 8, 3, 8, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), false);
        componentScatteredFeaturePieces$DesertPyramid19.fillWithBlocks((World)a6, (StructureBoundingBox)a5, 12, 1, 8, 12, 3, 8, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), false);
        a7.fillWithBlocks((World)a6, (StructureBoundingBox)v47, 8, 1, 12, 8, 3, 12, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), false);
        a7.fillWithBlocks((World)v46, (StructureBoundingBox)v47, 12, 1, 12, 12, 3, 12, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), false);
        componentScatteredFeaturePieces$DesertPyramid18.fillWithBlocks((World)v46, (StructureBoundingBox)a5, 1, 1, 5, 4, 4, 11, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid18.fillWithBlocks((World)a6, (StructureBoundingBox)a5, a7.scatteredFeatureSizeZ - 5, 1, 5, a7.scatteredFeatureSizeZ - 2, 4, 11, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        a7.fillWithBlocks((World)a6, (StructureBoundingBox)v44, 6, 7, 9, 6, 7, 11, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        a7.fillWithBlocks((World)v43, (StructureBoundingBox)v44, a7.scatteredFeatureSizeZ - 7, 7, 9, a7.scatteredFeatureSizeZ - 7, 7, 11, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid17.fillWithBlocks((World)v43, (StructureBoundingBox)a5, 5, 5, 9, 5, 7, 11, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), false);
        componentScatteredFeaturePieces$DesertPyramid17.fillWithBlocks((World)a6, (StructureBoundingBox)a5, a7.scatteredFeatureSizeZ - 6, 5, 9, a7.scatteredFeatureSizeZ - 6, 7, 11, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), false);
        a7.replaceAirAndLiquidDownwards((World)v41, Blocks.obsidian.getDefaultState(), 5, 5, 10, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid16.replaceAirAndLiquidDownwards((World)v41, Blocks.obsidian.getDefaultState(), 5, 6, 10, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid16.replaceAirAndLiquidDownwards((World)v39, Blocks.obsidian.getDefaultState(), 6, 6, 10, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid20 = a7;
        componentScatteredFeaturePieces$DesertPyramid20.replaceAirAndLiquidDownwards((World)v39, Blocks.obsidian.getDefaultState(), componentScatteredFeaturePieces$DesertPyramid20.scatteredFeatureSizeZ - 6, 5, 10, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid21 = a7;
        componentScatteredFeaturePieces$DesertPyramid21.replaceAirAndLiquidDownwards((World)v39, Blocks.obsidian.getDefaultState(), componentScatteredFeaturePieces$DesertPyramid21.scatteredFeatureSizeZ - 6, 6, 10, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid22 = a7;
        componentScatteredFeaturePieces$DesertPyramid22.replaceAirAndLiquidDownwards((World)v39, Blocks.obsidian.getDefaultState(), componentScatteredFeaturePieces$DesertPyramid22.scatteredFeatureSizeZ - 7, 6, 10, (StructureBoundingBox)a5);
        a7.fillWithBlocks((World)a6, (StructureBoundingBox)v38, 2, 4, 4, 2, 6, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a7.fillWithBlocks((World)v37, (StructureBoundingBox)v38, a7.scatteredFeatureSizeZ - 3, 4, 4, a7.scatteredFeatureSizeZ - 3, 6, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid15.replaceAirAndLiquidDownwards((World)v37, Blocks.soul_sand.getStateById(a4), 2, 4, 5, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid15.replaceAirAndLiquidDownwards((World)v35, Blocks.soul_sand.getStateById(a4), 2, 3, 4, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid23 = a7;
        componentScatteredFeaturePieces$DesertPyramid23.replaceAirAndLiquidDownwards((World)v35, Blocks.soul_sand.getStateById(a4), componentScatteredFeaturePieces$DesertPyramid23.scatteredFeatureSizeZ - 3, 4, 5, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid24 = a7;
        componentScatteredFeaturePieces$DesertPyramid24.replaceAirAndLiquidDownwards((World)v35, Blocks.soul_sand.getStateById(a4), componentScatteredFeaturePieces$DesertPyramid24.scatteredFeatureSizeZ - 3, 3, 4, (StructureBoundingBox)a5);
        a7.fillWithBlocks((World)v34, (StructureBoundingBox)a5, 1, 1, 3, 2, 2, 3, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid14.fillWithBlocks((World)v34, (StructureBoundingBox)a5, a7.scatteredFeatureSizeZ - 3, 1, 3, a7.scatteredFeatureSizeZ - 2, 2, 3, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid14.replaceAirAndLiquidDownwards((World)v32, Blocks.soul_sand.getDefaultState(), 1, 1, 2, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid25 = a7;
        componentScatteredFeaturePieces$DesertPyramid25.replaceAirAndLiquidDownwards((World)v32, Blocks.soul_sand.getDefaultState(), componentScatteredFeaturePieces$DesertPyramid25.scatteredFeatureSizeZ - 2, 1, 2, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid26 = a7;
        void v56 = a6;
        void v57 = a5;
        void v58 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid27 = a7;
        void v60 = a6;
        a7.replaceAirAndLiquidDownwards((World)v60, Blocks.double_wooden_slab.getStateById(BlockStoneSlab$EnumType.NETHERBRICK.getMetadata()), 1, 2, 2, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid27.replaceAirAndLiquidDownwards((World)v60, Blocks.double_wooden_slab.getStateById(BlockStoneSlab$EnumType.NETHERBRICK.getMetadata()), a7.scatteredFeatureSizeZ - 2, 2, 2, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid27.replaceAirAndLiquidDownwards((World)v58, Blocks.soul_sand.getStateById(a8), 2, 1, 2, (StructureBoundingBox)a5);
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid28 = a7;
        componentScatteredFeaturePieces$DesertPyramid28.replaceAirAndLiquidDownwards((World)v58, Blocks.soul_sand.getStateById(a2), componentScatteredFeaturePieces$DesertPyramid28.scatteredFeatureSizeZ - 3, 1, 2, (StructureBoundingBox)a5);
        a7.fillWithBlocks((World)a6, (StructureBoundingBox)v57, 4, 3, 5, 4, 3, 18, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        a7.fillWithBlocks((World)v56, (StructureBoundingBox)v57, a7.scatteredFeatureSizeZ - 5, 3, 5, a7.scatteredFeatureSizeZ - 5, 3, 17, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid26.fillWithBlocks((World)v56, (StructureBoundingBox)a5, 3, 1, 5, 4, 2, 16, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid26.fillWithBlocks((World)a6, (StructureBoundingBox)a5, a7.scatteredFeatureSizeZ - 6, 1, 5, a7.scatteredFeatureSizeZ - 5, 2, 16, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        int n10 = a = 5;
        while (true) {
            if (n10 > 17) break;
            void v63 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid29 = a7;
            componentScatteredFeaturePieces$DesertPyramid29.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 4, 1, a, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid29.replaceAirAndLiquidDownwards((World)v63, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), 4, 2, a, (StructureBoundingBox)a5);
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid30 = a7;
            componentScatteredFeaturePieces$DesertPyramid30.replaceAirAndLiquidDownwards((World)v63, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), componentScatteredFeaturePieces$DesertPyramid30.scatteredFeatureSizeZ - 5, 1, a, (StructureBoundingBox)a5);
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid31 = a7;
            int n11 = a;
            componentScatteredFeaturePieces$DesertPyramid31.replaceAirAndLiquidDownwards((World)v63, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), componentScatteredFeaturePieces$DesertPyramid31.scatteredFeatureSizeZ - 5, 2, n11, (StructureBoundingBox)a5);
            n10 = a += 2;
        }
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid32 = a7;
        void v69 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid33 = a7;
        void v71 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid34 = a7;
        void v73 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid35 = a7;
        void v75 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid36 = a7;
        componentScatteredFeaturePieces$DesertPyramid36.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), 10, 0, 7, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid36.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), 10, 0, 8, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v75, Blocks.end_portal_frame.getStateById(a9), 9, 0, 9, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid35.replaceAirAndLiquidDownwards((World)v75, Blocks.end_portal_frame.getStateById(a9), 11, 0, 9, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid35.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), 8, 0, 10, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v73, Blocks.end_portal_frame.getStateById(a9), 12, 0, 10, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid34.replaceAirAndLiquidDownwards((World)v73, Blocks.end_portal_frame.getStateById(a9), 7, 0, 10, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid34.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), 13, 0, 10, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v71, Blocks.end_portal_frame.getStateById(a9), 9, 0, 11, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid33.replaceAirAndLiquidDownwards((World)v71, Blocks.end_portal_frame.getStateById(a9), 11, 0, 11, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid33.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), 10, 0, 12, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid32.replaceAirAndLiquidDownwards((World)v69, Blocks.end_portal_frame.getStateById(a9), 10, 0, 13, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid32.replaceAirAndLiquidDownwards((World)v69, Blocks.end_portal_frame.getStateById(a10), 10, 0, 10, (StructureBoundingBox)a5);
        int n12 = a = 0;
        while (true) {
            if (n12 > a7.scatteredFeatureSizeZ - 1) break;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid37 = a7;
            void v79 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid38 = a7;
            void v81 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid39 = a7;
            void v83 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid40 = a7;
            void v85 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid41 = a7;
            void v87 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid42 = a7;
            void v89 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid43 = a7;
            void v91 = a6;
            a7.replaceAirAndLiquidDownwards((World)v91, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 2, 1, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid43.replaceAirAndLiquidDownwards((World)v91, Blocks.end_portal_frame.getStateById(a9), a, 2, 2, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid43.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 2, 3, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v89, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 3, 1, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid42.replaceAirAndLiquidDownwards((World)v89, Blocks.end_portal_frame.getStateById(a9), a, 3, 2, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid42.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 3, 3, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v87, Blocks.end_portal_frame.getStateById(a9), a, 4, 1, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid41.replaceAirAndLiquidDownwards((World)v87, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), a, 4, 2, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid41.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), a, 4, 3, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v85, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 5, 1, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid40.replaceAirAndLiquidDownwards((World)v85, Blocks.end_portal_frame.getStateById(a9), a, 5, 2, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid40.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 5, 3, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v83, Blocks.end_portal_frame.getStateById(a9), a, 6, 1, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid39.replaceAirAndLiquidDownwards((World)v83, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), a, 6, 2, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid39.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), a, 6, 3, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v81, Blocks.end_portal_frame.getStateById(a9), a, 7, 1, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid38.replaceAirAndLiquidDownwards((World)v81, Blocks.end_portal_frame.getStateById(a9), a, 7, 2, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid38.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), a, 7, 3, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v79, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 8, 1, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid37.replaceAirAndLiquidDownwards((World)v79, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 8, 2, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid37.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 8, 3, (StructureBoundingBox)a5);
            n12 = a + (a7.scatteredFeatureSizeZ - 1);
        }
        int n13 = a = 2;
        while (true) {
            if (n13 > a7.scatteredFeatureSizeZ - 3) break;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid44 = a7;
            void v94 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid45 = a7;
            void v96 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid46 = a7;
            void v98 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid47 = a7;
            void v100 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid48 = a7;
            void v102 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid49 = a7;
            void v104 = a6;
            ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid50 = a7;
            void v106 = a6;
            a7.replaceAirAndLiquidDownwards((World)v106, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a - 1, 2, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid50.replaceAirAndLiquidDownwards((World)v106, Blocks.end_portal_frame.getStateById(a9), a, 2, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid50.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a + 1, 2, 0, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v104, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a - 1, 3, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid49.replaceAirAndLiquidDownwards((World)v104, Blocks.end_portal_frame.getStateById(a9), a, 3, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid49.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a + 1, 3, 0, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v102, Blocks.end_portal_frame.getStateById(a9), a - 1, 4, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid48.replaceAirAndLiquidDownwards((World)v102, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), a, 4, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid48.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), a + 1, 4, 0, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v100, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a - 1, 5, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid47.replaceAirAndLiquidDownwards((World)v100, Blocks.end_portal_frame.getStateById(a9), a, 5, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid47.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a + 1, 5, 0, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v98, Blocks.end_portal_frame.getStateById(a9), a - 1, 6, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid46.replaceAirAndLiquidDownwards((World)v98, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), a, 6, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid46.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), a + 1, 6, 0, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v96, Blocks.end_portal_frame.getStateById(a9), a - 1, 7, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid45.replaceAirAndLiquidDownwards((World)v96, Blocks.end_portal_frame.getStateById(a9), a, 7, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid45.replaceAirAndLiquidDownwards((World)a6, Blocks.end_portal_frame.getStateById(a9), a + 1, 7, 0, (StructureBoundingBox)a5);
            a7.replaceAirAndLiquidDownwards((World)v94, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a - 1, 8, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid44.replaceAirAndLiquidDownwards((World)v94, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a, 8, 0, (StructureBoundingBox)a5);
            componentScatteredFeaturePieces$DesertPyramid44.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), a + 1, 8, 0, (StructureBoundingBox)a5);
            n13 = a + (a7.scatteredFeatureSizeZ - 3 - 2);
        }
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid51 = a7;
        void v108 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid52 = a7;
        void v110 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid53 = a7;
        void v112 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid54 = a7;
        void v114 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid55 = a7;
        void v116 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid56 = a7;
        void v118 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid57 = a7;
        void v120 = a6;
        void v121 = a5;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid58 = a7;
        void v123 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid59 = a7;
        void v125 = a6;
        ComponentScatteredFeaturePieces$DesertPyramid componentScatteredFeaturePieces$DesertPyramid60 = a7;
        componentScatteredFeaturePieces$DesertPyramid60.fillWithBlocks((World)a6, (StructureBoundingBox)a5, 8, 4, 0, 12, 6, 0, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), false);
        componentScatteredFeaturePieces$DesertPyramid60.replaceAirAndLiquidDownwards((World)a6, Blocks.obsidian.getDefaultState(), 8, 6, 0, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v125, Blocks.obsidian.getDefaultState(), 12, 6, 0, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid59.replaceAirAndLiquidDownwards((World)v125, Blocks.end_portal_frame.getStateById(a9), 9, 5, 0, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid59.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), 10, 5, 0, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v123, Blocks.end_portal_frame.getStateById(a9), 11, 5, 0, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid58.fillWithBlocks((World)v123, (StructureBoundingBox)a5, 8, -14, 8, 12, -11, 12, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), false);
        componentScatteredFeaturePieces$DesertPyramid58.fillWithBlocks((World)a6, (StructureBoundingBox)a5, 8, -10, 8, 12, -10, 12, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), false);
        a7.fillWithBlocks((World)a6, (StructureBoundingBox)v121, 8, -9, 8, 12, -9, 12, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), false);
        a7.fillWithBlocks((World)v120, (StructureBoundingBox)v121, 8, -8, 8, 12, -1, 12, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid57.fillWithBlocks((World)v120, (StructureBoundingBox)a5, 9, -11, 9, 11, -1, 11, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid57.replaceAirAndLiquidDownwards((World)a6, Blocks.ender_chest.getDefaultState(), 10, -11, 10, (StructureBoundingBox)a5);
        a7.fillWithBlocks((World)v118, (StructureBoundingBox)a5, 9, -13, 9, 11, -13, 11, Blocks.air.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        componentScatteredFeaturePieces$DesertPyramid56.replaceAirAndLiquidDownwards((World)v118, Blocks.obsidian.getDefaultState(), 8, -11, 10, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid56.replaceAirAndLiquidDownwards((World)a6, Blocks.obsidian.getDefaultState(), 8, -10, 10, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v116, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), 7, -10, 10, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid55.replaceAirAndLiquidDownwards((World)v116, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 7, -11, 10, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid55.replaceAirAndLiquidDownwards((World)a6, Blocks.obsidian.getDefaultState(), 12, -11, 10, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v114, Blocks.obsidian.getDefaultState(), 12, -10, 10, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid54.replaceAirAndLiquidDownwards((World)v114, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), 13, -10, 10, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid54.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 13, -11, 10, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v112, Blocks.obsidian.getDefaultState(), 10, -11, 8, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid53.replaceAirAndLiquidDownwards((World)v112, Blocks.obsidian.getDefaultState(), 10, -10, 8, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid53.replaceAirAndLiquidDownwards((World)a6, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), 10, -10, 7, (StructureBoundingBox)a5);
        a7.replaceAirAndLiquidDownwards((World)v110, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 10, -11, 7, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid52.replaceAirAndLiquidDownwards((World)v110, Blocks.obsidian.getDefaultState(), 10, -11, 12, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid52.replaceAirAndLiquidDownwards((World)a6, Blocks.obsidian.getDefaultState(), 10, -10, 12, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid51.replaceAirAndLiquidDownwards((World)v108, Blocks.gold_block.getStateById(BlockSandStone$EnumType.CHISELED.getMetadata()), 10, -10, 13, (StructureBoundingBox)a5);
        componentScatteredFeaturePieces$DesertPyramid51.replaceAirAndLiquidDownwards((World)v108, Blocks.gold_block.getStateById(BlockSandStone$EnumType.SMOOTH.getMetadata()), 10, -11, 13, (StructureBoundingBox)a5);
        for (EnumFacing a11 : EnumFacing$Plane.VERTICAL) {
            void a12;
            if (a7.field_74940_h[a11.getIndex()]) continue;
            EnumFacing enumFacing = a11;
            int a13 = enumFacing.getHorizontalIndex() * 2;
            int a14 = enumFacing.getFrontOffsetZ() * 2;
            WeightedRandomChestContent[] weightedRandomChestContentArray = new WeightedRandomChestContent[1];
            weightedRandomChestContentArray[0] = Items.enchanted_book.getRandom((Random)a12);
            a7.field_74940_h[a11.getIndex()] = a7.generateChestContents((World)a6, (StructureBoundingBox)a5, (Random)a12, 10 + a13, -11, 10 + a14, WeightedRandomChestContent.func_177629_a(itemsToGenerateInTemple, weightedRandomChestContentArray), 2 + a12.nextInt(5));
        }
        return true;
    }

    static {
        Object[] objectArray = new WeightedRandomChestContent[10];
        objectArray[0] = new WeightedRandomChestContent(Items.blaze_powder, 0, 1, 3, 3);
        objectArray[1] = new WeightedRandomChestContent(Items.magma_cream, 0, 1, 5, 10);
        objectArray[2] = new WeightedRandomChestContent(Items.record_13, 0, 2, 7, 15);
        objectArray[3] = new WeightedRandomChestContent(Items.iron_sword, 0, 1, 3, 2);
        objectArray[4] = new WeightedRandomChestContent(Items.boat, 0, 4, 6, 20);
        objectArray[5] = new WeightedRandomChestContent(Items.chicken, 0, 3, 7, 16);
        objectArray[6] = new WeightedRandomChestContent(Items.oak_door, 0, 1, 1, 3);
        objectArray[7] = new WeightedRandomChestContent(Items.melon, 0, 1, 1, 1);
        objectArray[8] = new WeightedRandomChestContent(Items.feather, 0, 1, 1, 1);
        objectArray[9] = new WeightedRandomChestContent(Items.fermented_spider_eye, 0, 1, 1, 1);
        itemsToGenerateInTemple = Lists.newArrayList((Object[])objectArray);
    }
}

