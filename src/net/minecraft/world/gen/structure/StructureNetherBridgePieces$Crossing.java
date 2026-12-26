/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Piece;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Start;

public class StructureNetherBridgePieces$Crossing
extends StructureNetherBridgePieces$Piece {
    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$Crossing a4;
        a4.getNextComponentZ((StructureNetherBridgePieces$Start)a, a2, a3, 2, 0, false);
        a4.getNextComponentX((StructureNetherBridgePieces$Start)a, a2, a3, 0, 2, false);
        a4.getNextComponentNormal((StructureNetherBridgePieces$Start)a, a2, a3, 0, 2, false);
    }

    public static StructureNetherBridgePieces$Crossing func_175873_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -2, 0, 0, 7, 9, 7, a6);
        if (StructureNetherBridgePieces$Crossing.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Crossing(a7, a2, a8, a6);
        }
        return null;
    }

    public StructureNetherBridgePieces$Crossing() {
        StructureNetherBridgePieces$Crossing a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBoundingBox) {
        int a;
        void a2;
        void a3;
        StructureNetherBridgePieces$Crossing a4;
        StructureNetherBridgePieces$Crossing structureNetherBridgePieces$Crossing = a4;
        void v1 = a3;
        void v2 = a2;
        StructureNetherBridgePieces$Crossing structureNetherBridgePieces$Crossing2 = a4;
        void v4 = a3;
        void v5 = a2;
        StructureNetherBridgePieces$Crossing structureNetherBridgePieces$Crossing3 = a4;
        void v7 = a3;
        void v8 = a2;
        StructureNetherBridgePieces$Crossing structureNetherBridgePieces$Crossing4 = a4;
        void v10 = a3;
        void v11 = a2;
        StructureNetherBridgePieces$Crossing structureNetherBridgePieces$Crossing5 = a4;
        structureNetherBridgePieces$Crossing5.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 0, 0, 6, 1, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing5.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 2, 0, 6, 7, 6, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v11, 0, 2, 0, 1, 6, 0, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v10, (StructureBoundingBox)v11, 0, 2, 6, 1, 6, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing4.fillWithBlocks((World)v10, (StructureBoundingBox)a2, 5, 2, 0, 6, 6, 0, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing4.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 5, 2, 6, 6, 6, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v8, 0, 2, 0, 0, 6, 1, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v7, (StructureBoundingBox)v8, 0, 2, 5, 0, 6, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing3.fillWithBlocks((World)v7, (StructureBoundingBox)a2, 6, 2, 0, 6, 6, 1, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing3.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 6, 2, 5, 6, 6, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v5, 2, 6, 0, 4, 6, 0, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 2, 5, 0, 4, 5, 0, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Crossing2.fillWithBlocks((World)v4, (StructureBoundingBox)a2, 2, 6, 6, 4, 6, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing2.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 2, 5, 6, 4, 5, 6, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v2, 0, 6, 2, 0, 6, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 0, 5, 2, 0, 5, 4, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Crossing.fillWithBlocks((World)v1, (StructureBoundingBox)a2, 6, 6, 2, 6, 6, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 6, 5, 2, 6, 5, 4, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        int n = a = 0;
        while (true) {
            int a5;
            if (n > 6) break;
            int n2 = a5 = 0;
            while (true) {
                if (n2 > 6) break;
                a4.setBlockState((World)a3, Blocks.light_weighted_pressure_plate.getDefaultState(), a, -1, a5++, (StructureBoundingBox)a2);
                n2 = a5;
            }
            n = ++a;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Crossing(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$Crossing a3;
        StructureNetherBridgePieces$Crossing structureNetherBridgePieces$Crossing = a3;
        super((int)a2);
        structureNetherBridgePieces$Crossing.coordBaseMode = a;
        structureNetherBridgePieces$Crossing.boundingBox = structureBoundingBox;
    }
}

