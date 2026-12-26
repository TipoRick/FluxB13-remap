/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockFlowerPot$EnumFlowerType;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$Feature;
import net.minecraft.world.gen.structure.StructureBoundingBox;

public class ComponentScatteredFeaturePieces$SwampHut
extends ComponentScatteredFeaturePieces$Feature {
    private boolean hasWitch;

    public ComponentScatteredFeaturePieces$SwampHut(Random a, int a2, int a3) {
        super(a, a2, 64, a3, 7, 7, 9);
        ComponentScatteredFeaturePieces$SwampHut a4;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        ComponentScatteredFeaturePieces$SwampHut a2;
        super.readStructureFromNBT((NBTTagCompound)a);
        a2.hasWitch = nBTTagCompound.getBoolean("Witch");
    }

    public ComponentScatteredFeaturePieces$SwampHut() {
        ComponentScatteredFeaturePieces$SwampHut a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        ComponentScatteredFeaturePieces$SwampHut a;
        void a2;
        void v0 = a2;
        super.writeStructureToNBT((NBTTagCompound)v0);
        v0.setBoolean("Witch", a.hasWitch);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        int a5;
        ComponentScatteredFeaturePieces$SwampHut a6;
        if (!a6.func_74935_a(a, a3, 0)) {
            return false;
        }
        ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut = a6;
        World world = a;
        ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut2 = a6;
        ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut3 = a6;
        ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut4 = a6;
        World world2 = a;
        ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut5 = a6;
        World world3 = a;
        ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut6 = a6;
        World world4 = a;
        ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut7 = a6;
        World world5 = a;
        StructureBoundingBox structureBoundingBox = a3;
        ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut8 = a6;
        World world6 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut9 = a6;
        World world7 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        a6.fillWithBlocks(a, structureBoundingBox3, 1, 1, 1, 5, 1, 7, Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), false);
        a6.fillWithBlocks(world7, structureBoundingBox3, 1, 4, 2, 5, 4, 7, Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), false);
        componentScatteredFeaturePieces$SwampHut9.fillWithBlocks(world7, a3, 2, 1, 0, 4, 1, 0, Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), false);
        componentScatteredFeaturePieces$SwampHut9.fillWithBlocks(a, a3, 2, 2, 2, 3, 3, 2, Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), false);
        a6.fillWithBlocks(a, structureBoundingBox2, 1, 2, 3, 1, 3, 6, Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), false);
        a6.fillWithBlocks(world6, structureBoundingBox2, 5, 2, 3, 5, 3, 6, Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), false);
        componentScatteredFeaturePieces$SwampHut8.fillWithBlocks(world6, a3, 2, 2, 7, 4, 3, 7, Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), Blocks.dark_oak_fence.getStateById(BlockPlanks$EnumType.DARK_OAK.getMetadata()), false);
        componentScatteredFeaturePieces$SwampHut8.fillWithBlocks(a, a3, 1, 0, 2, 1, 3, 2, Blocks.mossy_cobblestone.getDefaultState(), Blocks.mossy_cobblestone.getDefaultState(), false);
        a6.fillWithBlocks(a, structureBoundingBox, 5, 0, 2, 5, 3, 2, Blocks.mossy_cobblestone.getDefaultState(), Blocks.mossy_cobblestone.getDefaultState(), false);
        a6.fillWithBlocks(world5, structureBoundingBox, 1, 0, 7, 1, 3, 7, Blocks.mossy_cobblestone.getDefaultState(), Blocks.mossy_cobblestone.getDefaultState(), false);
        componentScatteredFeaturePieces$SwampHut7.fillWithBlocks(world5, a3, 5, 0, 7, 5, 3, 7, Blocks.mossy_cobblestone.getDefaultState(), Blocks.mossy_cobblestone.getDefaultState(), false);
        componentScatteredFeaturePieces$SwampHut7.replaceAirAndLiquidDownwards(a, Blocks.nether_brick.getDefaultState(), 2, 3, 2, a3);
        a6.replaceAirAndLiquidDownwards(world4, Blocks.nether_brick.getDefaultState(), 3, 3, 7, a3);
        componentScatteredFeaturePieces$SwampHut6.replaceAirAndLiquidDownwards(world4, Blocks.obsidian.getDefaultState(), 1, 3, 4, a3);
        componentScatteredFeaturePieces$SwampHut6.replaceAirAndLiquidDownwards(a, Blocks.obsidian.getDefaultState(), 5, 3, 4, a3);
        a6.replaceAirAndLiquidDownwards(world3, Blocks.obsidian.getDefaultState(), 5, 3, 5, a3);
        componentScatteredFeaturePieces$SwampHut5.replaceAirAndLiquidDownwards(world3, Blocks.birch_door.getDefaultState().withProperty(BlockFlowerPot.CONTENTS, (Comparable)((Object)BlockFlowerPot$EnumFlowerType.BLUE_ORCHID)), 1, 3, 5, a3);
        componentScatteredFeaturePieces$SwampHut5.replaceAirAndLiquidDownwards(a, Blocks.acacia_fence_gate.getDefaultState(), 3, 2, 6, a3);
        a6.replaceAirAndLiquidDownwards(world2, Blocks.cauldron.getDefaultState(), 4, 2, 6, a3);
        componentScatteredFeaturePieces$SwampHut4.replaceAirAndLiquidDownwards(world2, Blocks.nether_brick.getDefaultState(), 1, 2, 1, a3);
        componentScatteredFeaturePieces$SwampHut3.replaceAirAndLiquidDownwards(a, Blocks.nether_brick.getDefaultState(), 5, 2, 1, a3);
        int a7 = componentScatteredFeaturePieces$SwampHut4.getMetadataWithOffset(Blocks.melon_stem, 3);
        int a8 = componentScatteredFeaturePieces$SwampHut3.getMetadataWithOffset(Blocks.melon_stem, 1);
        int a9 = componentScatteredFeaturePieces$SwampHut3.getMetadataWithOffset(Blocks.melon_stem, 0);
        int a10 = componentScatteredFeaturePieces$SwampHut3.getMetadataWithOffset(Blocks.melon_stem, 2);
        componentScatteredFeaturePieces$SwampHut2.fillWithBlocks(a, a3, 0, 4, 1, 6, 4, 1, Blocks.clay.getStateById(a7), Blocks.clay.getStateById(a7), false);
        componentScatteredFeaturePieces$SwampHut2.fillWithBlocks(a, a3, 0, 4, 2, 0, 4, 7, Blocks.clay.getStateById(a9), Blocks.clay.getStateById(a9), false);
        componentScatteredFeaturePieces$SwampHut.fillWithBlocks(world, a3, 6, 4, 2, 6, 4, 7, Blocks.clay.getStateById(a8), Blocks.clay.getStateById(a8), false);
        componentScatteredFeaturePieces$SwampHut.fillWithBlocks(world, a3, 0, 4, 8, 6, 4, 8, Blocks.clay.getStateById(a10), Blocks.clay.getStateById(a10), false);
        int n = a5 = 2;
        while (true) {
            if (n > 7) break;
            int n2 = a4 = 1;
            while (true) {
                if (n2 > 5) break;
                int n3 = a4;
                a6.setBlockState(a, Blocks.mossy_cobblestone.getDefaultState(), n3, -1, a5, a3);
                n2 = a4 += 4;
            }
            n = a5 += 5;
        }
        if (!a6.hasWitch) {
            void a11;
            ComponentScatteredFeaturePieces$SwampHut componentScatteredFeaturePieces$SwampHut10 = a6;
            a5 = componentScatteredFeaturePieces$SwampHut10.getXWithOffset(2, 5);
            a4 = componentScatteredFeaturePieces$SwampHut10.getYWithOffset(2);
            int n4 = componentScatteredFeaturePieces$SwampHut10.getZWithOffset(2, 5);
            if (a3.isVecInside(new BlockPos(a5, a4, (int)a11))) {
                void a12;
                a6.hasWitch = true;
                EntityWitch entityWitch = new EntityWitch(a);
                void v23 = a12;
                v23.setLocationAndAngles((double)a5 + 0.5, a4, (double)a11 + 0.5, 0.0f, 0.0f);
                World world8 = a;
                v23.method2868(a.getDifficultyForLocation(new BlockPos(a5, a4, (int)a11)), null);
                a.spawnEntityInWorld((Entity)a12);
            }
        }
        return true;
    }
}

