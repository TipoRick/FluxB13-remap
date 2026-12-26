/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Piece;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Start;

public class StructureNetherBridgePieces$Entrance
extends StructureNetherBridgePieces$Piece {
    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBoundingBox) {
        int a;
        int a2;
        void a3;
        void a4;
        StructureNetherBridgePieces$Entrance a5;
        StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance = a5;
        void v1 = a4;
        void v2 = a3;
        StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance2 = a5;
        void v4 = a4;
        void v5 = a3;
        StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance3 = a5;
        void v7 = a4;
        void v8 = a3;
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v8, 0, 3, 0, 12, 4, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v7, (StructureBoundingBox)v8, 0, 5, 0, 12, 13, 12, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Entrance3.fillWithBlocks((World)v7, (StructureBoundingBox)a3, 0, 5, 0, 1, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Entrance3.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 11, 5, 0, 12, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v5, 2, 5, 11, 4, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 8, 5, 11, 10, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Entrance2.fillWithBlocks((World)v4, (StructureBoundingBox)a3, 5, 9, 11, 7, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Entrance2.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 2, 5, 0, 4, 12, 1, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v2, 8, 5, 0, 10, 12, 1, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 5, 9, 0, 7, 12, 1, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Entrance.fillWithBlocks((World)v1, (StructureBoundingBox)a3, 2, 11, 2, 10, 12, 10, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Entrance.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 5, 8, 0, 7, 8, 0, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        int n = a2 = 1;
        while (true) {
            if (n > 11) break;
            StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance4 = a5;
            void v11 = a4;
            StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance5 = a5;
            void v13 = a4;
            StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance6 = a5;
            void v15 = a4;
            void v16 = a3;
            StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance7 = a5;
            int n2 = a2;
            structureNetherBridgePieces$Entrance7.fillWithBlocks((World)a4, (StructureBoundingBox)a3, n2, 10, 0, n2, 11, 0, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            int n3 = a2;
            structureNetherBridgePieces$Entrance7.fillWithBlocks((World)a4, (StructureBoundingBox)a3, n3, 10, 12, n3, 11, 12, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            int n4 = a2;
            a5.fillWithBlocks((World)a4, (StructureBoundingBox)v16, 0, 10, n4, 0, 11, n4, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            int n5 = a2;
            a5.fillWithBlocks((World)v15, (StructureBoundingBox)v16, 12, 10, n5, 12, 11, n5, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            structureNetherBridgePieces$Entrance6.replaceAirAndLiquidDownwards((World)v15, Blocks.light_weighted_pressure_plate.getDefaultState(), a2, 13, 0, (StructureBoundingBox)a3);
            structureNetherBridgePieces$Entrance6.replaceAirAndLiquidDownwards((World)a4, Blocks.light_weighted_pressure_plate.getDefaultState(), a2, 13, 12, (StructureBoundingBox)a3);
            a5.replaceAirAndLiquidDownwards((World)v13, Blocks.light_weighted_pressure_plate.getDefaultState(), 0, 13, a2, (StructureBoundingBox)a3);
            structureNetherBridgePieces$Entrance5.replaceAirAndLiquidDownwards((World)v13, Blocks.light_weighted_pressure_plate.getDefaultState(), 12, 13, a2, (StructureBoundingBox)a3);
            structureNetherBridgePieces$Entrance5.replaceAirAndLiquidDownwards((World)a4, Blocks.vine.getDefaultState(), a2 + 1, 13, 0, (StructureBoundingBox)a3);
            a5.replaceAirAndLiquidDownwards((World)v11, Blocks.vine.getDefaultState(), a2 + 1, 13, 12, (StructureBoundingBox)a3);
            structureNetherBridgePieces$Entrance4.replaceAirAndLiquidDownwards((World)v11, Blocks.vine.getDefaultState(), 0, 13, a2 + 1, (StructureBoundingBox)a3);
            int n6 = a2;
            structureNetherBridgePieces$Entrance4.replaceAirAndLiquidDownwards((World)a4, Blocks.vine.getDefaultState(), 12, 13, n6 + 1, (StructureBoundingBox)a3);
            n = a2 += 2;
        }
        StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance8 = a5;
        void v24 = a4;
        StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance9 = a5;
        structureNetherBridgePieces$Entrance9.replaceAirAndLiquidDownwards((World)a4, Blocks.vine.getDefaultState(), 0, 13, 0, (StructureBoundingBox)a3);
        structureNetherBridgePieces$Entrance9.replaceAirAndLiquidDownwards((World)a4, Blocks.vine.getDefaultState(), 0, 13, 12, (StructureBoundingBox)a3);
        structureNetherBridgePieces$Entrance8.replaceAirAndLiquidDownwards((World)v24, Blocks.vine.getDefaultState(), 0, 13, 0, (StructureBoundingBox)a3);
        structureNetherBridgePieces$Entrance8.replaceAirAndLiquidDownwards((World)v24, Blocks.vine.getDefaultState(), 12, 13, 0, (StructureBoundingBox)a3);
        int n7 = a2 = 3;
        while (true) {
            if (n7 > 9) break;
            StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance10 = a5;
            int n8 = a2;
            structureNetherBridgePieces$Entrance10.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 1, 7, n8, 1, 8, n8, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            int n9 = a2;
            structureNetherBridgePieces$Entrance10.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 11, 7, n9, 11, 8, n9, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            n7 = a2 += 2;
        }
        void v30 = a4;
        void v31 = a3;
        StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance11 = a5;
        void v33 = a4;
        a5.fillWithBlocks((World)v33, (StructureBoundingBox)a3, 4, 2, 0, 8, 2, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Entrance11.fillWithBlocks((World)v33, (StructureBoundingBox)a3, 0, 2, 4, 12, 2, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Entrance11.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 4, 0, 0, 8, 1, 3, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v31, 4, 0, 9, 8, 1, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v30, (StructureBoundingBox)v31, 0, 0, 4, 3, 1, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v30, (StructureBoundingBox)a3, 9, 0, 4, 12, 1, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        int n10 = a2 = 4;
        while (true) {
            if (n10 > 8) break;
            int n11 = a = 0;
            while (true) {
                if (n11 > 2) break;
                StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance12 = a5;
                structureNetherBridgePieces$Entrance12.setBlockState((World)a4, Blocks.light_weighted_pressure_plate.getDefaultState(), a2, -1, a, (StructureBoundingBox)a3);
                structureNetherBridgePieces$Entrance12.setBlockState((World)a4, Blocks.light_weighted_pressure_plate.getDefaultState(), a2, -1, 12 - a++, (StructureBoundingBox)a3);
                n11 = a;
            }
            n10 = ++a2;
        }
        int n12 = a2 = 0;
        while (true) {
            if (n12 > 2) break;
            int n13 = a = 4;
            while (true) {
                if (n13 > 8) break;
                StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance13 = a5;
                structureNetherBridgePieces$Entrance13.setBlockState((World)a4, Blocks.light_weighted_pressure_plate.getDefaultState(), a2, -1, a, (StructureBoundingBox)a3);
                structureNetherBridgePieces$Entrance13.setBlockState((World)a4, Blocks.light_weighted_pressure_plate.getDefaultState(), 12 - a2, -1, a++, (StructureBoundingBox)a3);
                n13 = a;
            }
            n12 = ++a2;
        }
        StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance14 = a5;
        void v41 = a4;
        StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance15 = a5;
        structureNetherBridgePieces$Entrance15.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 5, 5, 5, 7, 5, 7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Entrance15.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 6, 1, 6, 6, 4, 6, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Entrance14.replaceAirAndLiquidDownwards((World)v41, Blocks.light_weighted_pressure_plate.getDefaultState(), 6, 0, 6, (StructureBoundingBox)a3);
        structureNetherBridgePieces$Entrance14.replaceAirAndLiquidDownwards((World)v41, Blocks.flowing_water.getDefaultState(), 6, 5, 6, (StructureBoundingBox)a3);
        BlockPos a22 = new BlockPos(a5.getXWithOffset(6, 6), a5.getYWithOffset(5), a5.getZWithOffset(6, 6));
        if (a3.isVecInside(a22)) {
            void a6;
            a4.forceBlockUpdateTick(Blocks.flowing_water, a22, (Random)a6);
        }
        return true;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$Entrance a4;
        a4.getNextComponentZ((StructureNetherBridgePieces$Start)a, a2, a3, 5, 3, true);
    }

    public StructureNetherBridgePieces$Entrance() {
        StructureNetherBridgePieces$Entrance a;
    }

    public static StructureNetherBridgePieces$Entrance func_175881_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -5, -3, 0, 13, 14, 13, a6);
        if (StructureNetherBridgePieces$Entrance.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Entrance(a7, a2, a8, a6);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Entrance(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$Entrance a3;
        StructureNetherBridgePieces$Entrance structureNetherBridgePieces$Entrance = a3;
        super((int)a2);
        structureNetherBridgePieces$Entrance.coordBaseMode = a;
        structureNetherBridgePieces$Entrance.boundingBox = structureBoundingBox;
    }
}

