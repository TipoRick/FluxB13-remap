/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces$Start;
import net.minecraft.world.gen.structure.StructureVillagePieces$Village;

public class StructureVillagePieces$House1
extends StructureVillagePieces$Village {
    public StructureVillagePieces$House1() {
        StructureVillagePieces$House1 a;
    }

    @Override
    public int func_180779_c(int a, int a2) {
        return 1;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        int a5;
        StructureVillagePieces$House1 a6;
        if (a6.field_143015_k < 0) {
            StructureVillagePieces$House1 structureVillagePieces$House1 = a6;
            structureVillagePieces$House1.field_143015_k = structureVillagePieces$House1.getAverageGroundLevel(a, a3);
            if (structureVillagePieces$House1.field_143015_k < 0) {
                return true;
            }
            StructureVillagePieces$House1 structureVillagePieces$House12 = a6;
            a6.villagersSpawned.offset(0, structureVillagePieces$House12.field_143015_k - structureVillagePieces$House12.villagersSpawned.minY + 9 - 1, 0);
        }
        StructureVillagePieces$House1 structureVillagePieces$House1 = a6;
        StructureVillagePieces$House1 structureVillagePieces$House13 = a6;
        World world = a;
        StructureBoundingBox structureBoundingBox = a3;
        a6.fillWithBlocks(a, a3, 1, 1, 1, 7, 5, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a6.fillWithBlocks(a, structureBoundingBox, 0, 0, 0, 8, 0, 5, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        a6.fillWithBlocks(world, structureBoundingBox, 0, 5, 0, 8, 5, 5, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        structureVillagePieces$House13.fillWithBlocks(world, a3, 0, 6, 1, 8, 6, 4, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        structureVillagePieces$House13.fillWithBlocks(a, a3, 0, 7, 2, 8, 7, 3, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        int a7 = structureVillagePieces$House1.getMetadataWithOffset(Blocks.melon_stem, 3);
        int a8 = structureVillagePieces$House1.getMetadataWithOffset(Blocks.melon_stem, 2);
        int n = a5 = -1;
        while (true) {
            if (n > 2) break;
            int n2 = a4 = 0;
            while (true) {
                if (n2 > 8) break;
                StructureVillagePieces$House1 structureVillagePieces$House14 = a6;
                structureVillagePieces$House14.setBlockState(a, Blocks.melon_stem.getStateById(a7), a4, 6 + a5, a5, a3);
                structureVillagePieces$House14.setBlockState(a, Blocks.melon_stem.getStateById(a8), a4++, 6 + a5, 5 - a5, a3);
                n2 = a4;
            }
            n = ++a5;
        }
        World world2 = a;
        StructureVillagePieces$House1 structureVillagePieces$House15 = a6;
        World world3 = a;
        StructureVillagePieces$House1 structureVillagePieces$House16 = a6;
        World world4 = a;
        StructureVillagePieces$House1 structureVillagePieces$House17 = a6;
        World world5 = a;
        StructureVillagePieces$House1 structureVillagePieces$House18 = a6;
        World world6 = a;
        StructureVillagePieces$House1 structureVillagePieces$House19 = a6;
        World world7 = a;
        StructureVillagePieces$House1 structureVillagePieces$House110 = a6;
        World world8 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureVillagePieces$House1 structureVillagePieces$House111 = a6;
        World world9 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        StructureVillagePieces$House1 structureVillagePieces$House112 = a6;
        World world10 = a;
        StructureBoundingBox structureBoundingBox4 = a3;
        StructureVillagePieces$House1 structureVillagePieces$House113 = a6;
        structureVillagePieces$House113.fillWithBlocks(a, a3, 0, 1, 0, 0, 1, 5, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        structureVillagePieces$House113.fillWithBlocks(a, a3, 1, 1, 5, 8, 1, 5, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        a6.fillWithBlocks(a, structureBoundingBox4, 8, 1, 0, 8, 1, 4, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        a6.fillWithBlocks(world10, structureBoundingBox4, 2, 1, 0, 7, 1, 0, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        structureVillagePieces$House112.fillWithBlocks(world10, a3, 0, 2, 0, 0, 4, 0, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        structureVillagePieces$House112.fillWithBlocks(a, a3, 0, 2, 5, 0, 4, 5, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        a6.fillWithBlocks(a, structureBoundingBox3, 8, 2, 5, 8, 4, 5, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        a6.fillWithBlocks(world9, structureBoundingBox3, 8, 2, 0, 8, 4, 0, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        structureVillagePieces$House111.fillWithBlocks(world9, a3, 0, 2, 1, 0, 4, 4, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        structureVillagePieces$House111.fillWithBlocks(a, a3, 1, 2, 5, 7, 4, 5, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        a6.fillWithBlocks(a, structureBoundingBox2, 8, 2, 1, 8, 4, 4, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        a6.fillWithBlocks(world8, structureBoundingBox2, 1, 2, 0, 7, 4, 0, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        structureVillagePieces$House110.setBlockState(world8, Blocks.birch_fence.getDefaultState(), 4, 2, 0, a3);
        structureVillagePieces$House110.setBlockState(a, Blocks.birch_fence.getDefaultState(), 5, 2, 0, a3);
        a6.setBlockState(world7, Blocks.birch_fence.getDefaultState(), 6, 2, 0, a3);
        structureVillagePieces$House19.setBlockState(world7, Blocks.birch_fence.getDefaultState(), 4, 3, 0, a3);
        structureVillagePieces$House19.setBlockState(a, Blocks.birch_fence.getDefaultState(), 5, 3, 0, a3);
        a6.setBlockState(world6, Blocks.birch_fence.getDefaultState(), 6, 3, 0, a3);
        structureVillagePieces$House18.setBlockState(world6, Blocks.birch_fence.getDefaultState(), 0, 2, 2, a3);
        structureVillagePieces$House18.setBlockState(a, Blocks.birch_fence.getDefaultState(), 0, 2, 3, a3);
        a6.setBlockState(world5, Blocks.birch_fence.getDefaultState(), 0, 3, 2, a3);
        structureVillagePieces$House17.setBlockState(world5, Blocks.birch_fence.getDefaultState(), 0, 3, 3, a3);
        structureVillagePieces$House17.setBlockState(a, Blocks.birch_fence.getDefaultState(), 8, 2, 2, a3);
        a6.setBlockState(world4, Blocks.birch_fence.getDefaultState(), 8, 2, 3, a3);
        structureVillagePieces$House16.setBlockState(world4, Blocks.birch_fence.getDefaultState(), 8, 3, 2, a3);
        structureVillagePieces$House16.setBlockState(a, Blocks.birch_fence.getDefaultState(), 8, 3, 3, a3);
        a6.setBlockState(world3, Blocks.birch_fence.getDefaultState(), 2, 2, 5, a3);
        structureVillagePieces$House15.setBlockState(world3, Blocks.birch_fence.getDefaultState(), 3, 2, 5, a3);
        structureVillagePieces$House15.setBlockState(a, Blocks.birch_fence.getDefaultState(), 5, 2, 5, a3);
        a6.setBlockState(world2, Blocks.birch_fence.getDefaultState(), 6, 2, 5, a3);
        a6.fillWithBlocks(world2, a3, 1, 4, 1, 7, 4, 1, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        StructureVillagePieces$House1 structureVillagePieces$House114 = a6;
        World world11 = a;
        StructureVillagePieces$House1 structureVillagePieces$House115 = a6;
        World world12 = a;
        StructureVillagePieces$House1 structureVillagePieces$House116 = a6;
        World world13 = a;
        StructureVillagePieces$House1 structureVillagePieces$House117 = a6;
        World world14 = a;
        StructureVillagePieces$House1 structureVillagePieces$House118 = a6;
        World world15 = a;
        StructureVillagePieces$House1 structureVillagePieces$House119 = a6;
        structureVillagePieces$House119.fillWithBlocks(a, a3, 1, 4, 4, 7, 4, 4, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        structureVillagePieces$House119.fillWithBlocks(a, a3, 1, 3, 4, 7, 3, 4, Blocks.wall_banner.getDefaultState(), Blocks.wall_banner.getDefaultState(), false);
        a6.setBlockState(world15, Blocks.dark_oak_fence.getDefaultState(), 7, 1, 4, a3);
        structureVillagePieces$House118.setBlockState(world15, Blocks.melon_stem.getStateById(a6.getMetadataWithOffset(Blocks.melon_stem, 0)), 7, 1, 3, a3);
        a5 = structureVillagePieces$House118.getMetadataWithOffset(Blocks.melon_stem, 3);
        structureVillagePieces$House118.setBlockState(a, Blocks.melon_stem.getStateById(a5), 6, 1, 4, a3);
        a6.setBlockState(world14, Blocks.melon_stem.getStateById(a5), 5, 1, 4, a3);
        structureVillagePieces$House117.setBlockState(world14, Blocks.melon_stem.getStateById(a5), 4, 1, 4, a3);
        structureVillagePieces$House117.setBlockState(a, Blocks.melon_stem.getStateById(a5), 3, 1, 4, a3);
        a6.setBlockState(world13, Blocks.nether_brick.getDefaultState(), 6, 1, 3, a3);
        structureVillagePieces$House116.setBlockState(world13, Blocks.lapis_block.getDefaultState(), 6, 2, 3, a3);
        structureVillagePieces$House116.setBlockState(a, Blocks.nether_brick.getDefaultState(), 4, 1, 3, a3);
        a6.setBlockState(world12, Blocks.lapis_block.getDefaultState(), 4, 2, 3, a3);
        structureVillagePieces$House115.setBlockState(world12, Blocks.acacia_fence_gate.getDefaultState(), 7, 1, 1, a3);
        structureVillagePieces$House115.setBlockState(a, Blocks.obsidian.getDefaultState(), 1, 1, 0, a3);
        a6.setBlockState(world11, Blocks.obsidian.getDefaultState(), 1, 2, 0, a3);
        structureVillagePieces$House114.placeDoorCurrentPosition(world11, a3, a2, 1, 1, 0, EnumFacing.getFront(a6.getMetadataWithOffset(Blocks.ice, 1)));
        if (structureVillagePieces$House114.getBlockStateFromPos(a, 1, 0, -1, a3).getBlock().getMaterial() == Material.clay) {
            if (a6.getBlockStateFromPos(a, 1, -1, -1, a3).getBlock().getMaterial() != Material.clay) {
                StructureVillagePieces$House1 structureVillagePieces$House120 = a6;
                structureVillagePieces$House120.setBlockState(a, Blocks.end_stone.getStateById(structureVillagePieces$House120.getMetadataWithOffset(Blocks.end_stone, 3)), 1, 0, -1, a3);
            }
        }
        int n3 = a4 = 0;
        while (true) {
            int a9;
            if (n3 >= 6) break;
            int n4 = a9 = 0;
            while (true) {
                if (n4 >= 9) break;
                StructureVillagePieces$House1 structureVillagePieces$House121 = a6;
                structureVillagePieces$House121.clearCurrentPositionBlocksUpwards(a, a9, 9, a4, a3);
                structureVillagePieces$House121.replaceAirAndLiquidDownwards(a, Blocks.barrier.getDefaultState(), a9++, -1, a4, a3);
                n4 = a9;
            }
            n3 = ++a4;
        }
        a6.spawnVillagers(a, a3, 2, 1, 2, 1);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public StructureVillagePieces$House1(StructureVillagePieces$Start structureVillagePieces$Start, int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        StructureVillagePieces$House1 a4;
        StructureVillagePieces$House1 structureVillagePieces$House1 = a4;
        super((StructureVillagePieces$Start)a3, (int)a2);
        structureVillagePieces$House1.field_143015_k = a;
        structureVillagePieces$House1.villagersSpawned = structureBoundingBox;
    }

    public static StructureVillagePieces$House1 func_175850_a(StructureVillagePieces$Start a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        StructureBoundingBox a9 = StructureBoundingBox.getComponentToAddBoundingBox(a4, a5, a6, 0, 0, 0, 9, 9, 6, a7);
        if (StructureVillagePieces$House1.canVillageGoDeeper(a9) && StructureComponent.findIntersecting(a2, a9) == null) {
            return new StructureVillagePieces$House1(a, a8, a3, a9, a7);
        }
        return null;
    }
}

