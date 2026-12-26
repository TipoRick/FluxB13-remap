/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces$Start;
import net.minecraft.world.gen.structure.StructureVillagePieces$Village;
import org.yaml.snakeyaml.events.ImplicitTuple;

public class StructureVillagePieces$House4Garden
extends StructureVillagePieces$Village {
    private boolean isRoofAccessible;

    public static StructureVillagePieces$House4Garden func_175858_a(StructureVillagePieces$Start a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        StructureBoundingBox a9 = StructureBoundingBox.getComponentToAddBoundingBox(a4, a5, a6, 0, 0, 0, 5, 6, 5, a7);
        if (StructureComponent.findIntersecting(a2, a9) != null) {
            return null;
        }
        return new StructureVillagePieces$House4Garden(a, a8, a3, a9, a7);
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureVillagePieces$House4Garden a5;
        if (a5.field_143015_k < 0) {
            StructureVillagePieces$House4Garden structureVillagePieces$House4Garden = a5;
            structureVillagePieces$House4Garden.field_143015_k = structureVillagePieces$House4Garden.getAverageGroundLevel(a, a3);
            if (structureVillagePieces$House4Garden.field_143015_k < 0) {
                return true;
            }
            StructureVillagePieces$House4Garden structureVillagePieces$House4Garden2 = a5;
            a5.villagersSpawned.offset(0, structureVillagePieces$House4Garden2.field_143015_k - structureVillagePieces$House4Garden2.villagersSpawned.minY + 6 - 1, 0);
        }
        World world = a;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden = a5;
        World world2 = a;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden3 = a5;
        World world3 = a;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden4 = a5;
        World world4 = a;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden5 = a5;
        World world5 = a;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden6 = a5;
        World world6 = a;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden7 = a5;
        World world7 = a;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden8 = a5;
        World world8 = a;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden9 = a5;
        World world9 = a;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden10 = a5;
        World world10 = a;
        a5.fillWithBlocks(world10, a3, 0, 0, 0, 4, 0, 4, Blocks.barrier.getDefaultState(), Blocks.barrier.getDefaultState(), false);
        structureVillagePieces$House4Garden10.fillWithBlocks(world10, a3, 0, 4, 0, 4, 4, 4, Blocks.mossy_cobblestone.getDefaultState(), Blocks.mossy_cobblestone.getDefaultState(), false);
        structureVillagePieces$House4Garden10.fillWithBlocks(a, a3, 1, 4, 1, 3, 4, 3, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        a5.setBlockState(world9, Blocks.barrier.getDefaultState(), 0, 1, 0, a3);
        structureVillagePieces$House4Garden9.setBlockState(world9, Blocks.barrier.getDefaultState(), 0, 2, 0, a3);
        structureVillagePieces$House4Garden9.setBlockState(a, Blocks.barrier.getDefaultState(), 0, 3, 0, a3);
        a5.setBlockState(world8, Blocks.barrier.getDefaultState(), 4, 1, 0, a3);
        structureVillagePieces$House4Garden8.setBlockState(world8, Blocks.barrier.getDefaultState(), 4, 2, 0, a3);
        structureVillagePieces$House4Garden8.setBlockState(a, Blocks.barrier.getDefaultState(), 4, 3, 0, a3);
        a5.setBlockState(world7, Blocks.barrier.getDefaultState(), 0, 1, 4, a3);
        structureVillagePieces$House4Garden7.setBlockState(world7, Blocks.barrier.getDefaultState(), 0, 2, 4, a3);
        structureVillagePieces$House4Garden7.setBlockState(a, Blocks.barrier.getDefaultState(), 0, 3, 4, a3);
        a5.setBlockState(world6, Blocks.barrier.getDefaultState(), 4, 1, 4, a3);
        structureVillagePieces$House4Garden6.setBlockState(world6, Blocks.barrier.getDefaultState(), 4, 2, 4, a3);
        structureVillagePieces$House4Garden6.setBlockState(a, Blocks.barrier.getDefaultState(), 4, 3, 4, a3);
        a5.fillWithBlocks(world5, a3, 0, 1, 1, 0, 3, 3, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        structureVillagePieces$House4Garden5.fillWithBlocks(world5, a3, 4, 1, 1, 4, 3, 3, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        structureVillagePieces$House4Garden5.fillWithBlocks(a, a3, 1, 1, 4, 3, 3, 4, Blocks.dark_oak_fence.getDefaultState(), Blocks.dark_oak_fence.getDefaultState(), false);
        a5.setBlockState(world4, Blocks.birch_fence.getDefaultState(), 0, 2, 2, a3);
        structureVillagePieces$House4Garden4.setBlockState(world4, Blocks.birch_fence.getDefaultState(), 2, 2, 4, a3);
        structureVillagePieces$House4Garden4.setBlockState(a, Blocks.birch_fence.getDefaultState(), 4, 2, 2, a3);
        a5.setBlockState(world3, Blocks.dark_oak_fence.getDefaultState(), 1, 1, 0, a3);
        structureVillagePieces$House4Garden3.setBlockState(world3, Blocks.dark_oak_fence.getDefaultState(), 1, 2, 0, a3);
        structureVillagePieces$House4Garden3.setBlockState(a, Blocks.dark_oak_fence.getDefaultState(), 1, 3, 0, a3);
        a5.setBlockState(world2, Blocks.dark_oak_fence.getDefaultState(), 2, 3, 0, a3);
        structureVillagePieces$House4Garden.setBlockState(world2, Blocks.dark_oak_fence.getDefaultState(), 3, 3, 0, a3);
        structureVillagePieces$House4Garden.setBlockState(a, Blocks.dark_oak_fence.getDefaultState(), 3, 2, 0, a3);
        a5.setBlockState(world, Blocks.dark_oak_fence.getDefaultState(), 3, 1, 0, a3);
        if (a5.getBlockStateFromPos(world, 2, 0, -1, a3).getBlock().getMaterial() == Material.clay) {
            if (a5.getBlockStateFromPos(a, 2, -1, -1, a3).getBlock().getMaterial() != Material.clay) {
                StructureVillagePieces$House4Garden structureVillagePieces$House4Garden11 = a5;
                structureVillagePieces$House4Garden11.setBlockState(a, Blocks.end_stone.getStateById(structureVillagePieces$House4Garden11.getMetadataWithOffset(Blocks.end_stone, 3)), 2, 0, -1, a3);
            }
        }
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden12 = a5;
        structureVillagePieces$House4Garden12.fillWithBlocks(a, a3, 1, 1, 1, 3, 3, 3, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        if (structureVillagePieces$House4Garden12.isRoofAccessible) {
            StructureVillagePieces$House4Garden structureVillagePieces$House4Garden13 = a5;
            World world11 = a;
            StructureVillagePieces$House4Garden structureVillagePieces$House4Garden14 = a5;
            World world12 = a;
            StructureVillagePieces$House4Garden structureVillagePieces$House4Garden15 = a5;
            World world13 = a;
            StructureVillagePieces$House4Garden structureVillagePieces$House4Garden16 = a5;
            World world14 = a;
            StructureVillagePieces$House4Garden structureVillagePieces$House4Garden17 = a5;
            World world15 = a;
            a5.setBlockState(a, Blocks.nether_brick.getDefaultState(), 0, 5, 0, a3);
            a5.setBlockState(world15, Blocks.nether_brick.getDefaultState(), 1, 5, 0, a3);
            structureVillagePieces$House4Garden17.setBlockState(world15, Blocks.nether_brick.getDefaultState(), 2, 5, 0, a3);
            structureVillagePieces$House4Garden17.setBlockState(a, Blocks.nether_brick.getDefaultState(), 3, 5, 0, a3);
            a5.setBlockState(world14, Blocks.nether_brick.getDefaultState(), 4, 5, 0, a3);
            structureVillagePieces$House4Garden16.setBlockState(world14, Blocks.nether_brick.getDefaultState(), 0, 5, 4, a3);
            structureVillagePieces$House4Garden16.setBlockState(a, Blocks.nether_brick.getDefaultState(), 1, 5, 4, a3);
            a5.setBlockState(world13, Blocks.nether_brick.getDefaultState(), 2, 5, 4, a3);
            structureVillagePieces$House4Garden15.setBlockState(world13, Blocks.nether_brick.getDefaultState(), 3, 5, 4, a3);
            structureVillagePieces$House4Garden15.setBlockState(a, Blocks.nether_brick.getDefaultState(), 4, 5, 4, a3);
            a5.setBlockState(world12, Blocks.nether_brick.getDefaultState(), 4, 5, 1, a3);
            structureVillagePieces$House4Garden14.setBlockState(world12, Blocks.nether_brick.getDefaultState(), 4, 5, 2, a3);
            structureVillagePieces$House4Garden14.setBlockState(a, Blocks.nether_brick.getDefaultState(), 4, 5, 3, a3);
            a5.setBlockState(world11, Blocks.nether_brick.getDefaultState(), 0, 5, 1, a3);
            structureVillagePieces$House4Garden13.setBlockState(world11, Blocks.nether_brick.getDefaultState(), 0, 5, 2, a3);
            structureVillagePieces$House4Garden13.setBlockState(a, Blocks.nether_brick.getDefaultState(), 0, 5, 3, a3);
        }
        if (a5.isRoofAccessible) {
            StructureVillagePieces$House4Garden structureVillagePieces$House4Garden18 = a5;
            World world16 = a;
            StructureVillagePieces$House4Garden structureVillagePieces$House4Garden19 = a5;
            a4 = structureVillagePieces$House4Garden19.getMetadataWithOffset(Blocks.dropper, 3);
            structureVillagePieces$House4Garden19.setBlockState(a, Blocks.dropper.getStateById(a4), 3, 1, 3, a3);
            a5.setBlockState(world16, Blocks.dropper.getStateById(a4), 3, 2, 3, a3);
            structureVillagePieces$House4Garden18.setBlockState(world16, Blocks.dropper.getStateById(a4), 3, 3, 3, a3);
            structureVillagePieces$House4Garden18.setBlockState(a, Blocks.dropper.getStateById(a4), 3, 4, 3, a3);
        }
        a5.setBlockState(a, Blocks.lit_furnace.getDefaultState().withProperty(BlockTorch.FACING, (Comparable)((Object)a5.field_143015_k)), 2, 3, 1, a3);
        int n = a4 = 0;
        while (true) {
            int a6;
            if (n >= 5) break;
            int n2 = a6 = 0;
            while (true) {
                if (n2 >= 5) break;
                StructureVillagePieces$House4Garden structureVillagePieces$House4Garden20 = a5;
                structureVillagePieces$House4Garden20.clearCurrentPositionBlocksUpwards(a, a6, 6, a4, a3);
                structureVillagePieces$House4Garden20.replaceAirAndLiquidDownwards(a, Blocks.barrier.getDefaultState(), a6++, -1, a4, a3);
                n2 = a6;
            }
            n = ++a4;
        }
        a5.spawnVillagers(a, a3, 1, 1, 2, 1);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        StructureVillagePieces$House4Garden a;
        void a2;
        void v0 = a2;
        super.writeStructureToNBT((NBTTagCompound)v0);
        v0.setBoolean(ImplicitTuple.method711("qcWtDe@"), a.isRoofAccessible);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureVillagePieces$House4Garden a2;
        super.readStructureFromNBT((NBTTagCompound)a);
        a2.isRoofAccessible = nBTTagCompound.getBoolean("Terrace");
    }

    public StructureVillagePieces$House4Garden() {
        StructureVillagePieces$House4Garden a;
    }

    /*
     * WARNING - void declaration
     */
    public StructureVillagePieces$House4Garden(StructureVillagePieces$Start structureVillagePieces$Start, int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        void a4;
        StructureVillagePieces$House4Garden a5;
        StructureVillagePieces$House4Garden structureVillagePieces$House4Garden = a5;
        super((StructureVillagePieces$Start)a4, (int)a3);
        a5.field_143015_k = a2;
        structureVillagePieces$House4Garden.villagersSpawned = a;
        structureVillagePieces$House4Garden.isRoofAccessible = random.nextBoolean();
    }
}

