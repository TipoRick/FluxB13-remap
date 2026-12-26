/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Piece;

public class StructureNetherBridgePieces$Throne
extends StructureNetherBridgePieces$Piece {
    private boolean hasSpawner;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        StructureNetherBridgePieces$Throne a;
        void a2;
        void v0 = a2;
        super.writeStructureToNBT((NBTTagCompound)v0);
        v0.setBoolean("Mob", a.hasSpawner);
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Throne(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$Throne a3;
        StructureNetherBridgePieces$Throne structureNetherBridgePieces$Throne = a3;
        super((int)a2);
        structureNetherBridgePieces$Throne.coordBaseMode = a;
        structureNetherBridgePieces$Throne.boundingBox = structureBoundingBox;
    }

    public StructureNetherBridgePieces$Throne() {
        StructureNetherBridgePieces$Throne a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBoundingBox) {
        int a;
        void a2;
        void a3;
        StructureNetherBridgePieces$Throne a4;
        StructureNetherBridgePieces$Throne structureNetherBridgePieces$Throne = a4;
        void v1 = a3;
        void v2 = a2;
        StructureNetherBridgePieces$Throne structureNetherBridgePieces$Throne2 = a4;
        void v4 = a3;
        void v5 = a2;
        StructureNetherBridgePieces$Throne structureNetherBridgePieces$Throne3 = a4;
        void v7 = a3;
        void v8 = a2;
        StructureNetherBridgePieces$Throne structureNetherBridgePieces$Throne4 = a4;
        void v10 = a3;
        void v11 = a2;
        StructureNetherBridgePieces$Throne structureNetherBridgePieces$Throne5 = a4;
        structureNetherBridgePieces$Throne5.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 2, 0, 6, 7, 7, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Throne5.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 1, 0, 0, 5, 1, 7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v11, 1, 2, 1, 5, 2, 7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v10, (StructureBoundingBox)v11, 1, 3, 2, 5, 3, 7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Throne4.fillWithBlocks((World)v10, (StructureBoundingBox)a2, 1, 4, 3, 5, 4, 7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Throne4.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 1, 2, 0, 1, 4, 2, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v8, 5, 2, 0, 5, 4, 2, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v7, (StructureBoundingBox)v8, 1, 5, 2, 1, 5, 3, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Throne3.fillWithBlocks((World)v7, (StructureBoundingBox)a2, 5, 5, 2, 5, 5, 3, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Throne3.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 5, 3, 0, 5, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v5, 6, 5, 3, 6, 5, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 1, 5, 8, 5, 5, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Throne2.replaceAirAndLiquidDownwards((World)v4, Blocks.vine.getDefaultState(), 1, 6, 3, (StructureBoundingBox)a2);
        structureNetherBridgePieces$Throne2.replaceAirAndLiquidDownwards((World)a3, Blocks.vine.getDefaultState(), 5, 6, 3, (StructureBoundingBox)a2);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v2, 0, 6, 3, 0, 6, 8, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 6, 6, 3, 6, 6, 8, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Throne.fillWithBlocks((World)v1, (StructureBoundingBox)a2, 1, 6, 8, 5, 7, 8, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Throne.fillWithBlocks(world, (StructureBoundingBox)a2, 2, 8, 8, 4, 8, 8, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        if (!structureNetherBridgePieces$Throne.hasSpawner) {
            BlockPos a5 = new BlockPos(a4.getXWithOffset(3, 5), a4.getYWithOffset(5), a4.getZWithOffset(3, 5));
            if (a2.isVecInside(a5)) {
                void a6;
                a4.hasSpawner = true;
                a3.setBlockState(a5, Blocks.log.getDefaultState(), 2);
                TileEntity tileEntity = a3.getTileEntity(a5);
                if (a6 instanceof TileEntityMobSpawner) {
                    ((TileEntityMobSpawner)a6).getSpawnerBaseLogic().setEntityName("Blaze");
                }
            }
        }
        int n = a = 0;
        while (true) {
            int a7;
            if (n > 6) break;
            int n2 = a7 = 0;
            while (true) {
                if (n2 > 6) break;
                a4.setBlockState((World)a3, Blocks.light_weighted_pressure_plate.getDefaultState(), a, -1, a7++, (StructureBoundingBox)a2);
                n2 = a7;
            }
            n = ++a;
        }
        return true;
    }

    public static StructureNetherBridgePieces$Throne func_175874_a(List a, Random a2, int a3, int a4, int a5, int a6, EnumFacing a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -2, 0, 0, 7, 8, 9, a7);
        if (StructureNetherBridgePieces$Throne.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Throne(a6, a2, a8, a7);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureNetherBridgePieces$Throne a2;
        super.readStructureFromNBT((NBTTagCompound)a);
        a2.hasSpawner = nBTTagCompound.getBoolean("Mob");
    }
}

