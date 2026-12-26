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

public class StructureNetherBridgePieces$Stairs
extends StructureNetherBridgePieces$Piece {
    public static StructureNetherBridgePieces$Stairs func_175872_a(List a, Random a2, int a3, int a4, int a5, int a6, EnumFacing a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -2, 0, 0, 7, 11, 7, a7);
        if (StructureNetherBridgePieces$Stairs.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Stairs(a6, a2, a8, a7);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBoundingBox) {
        int a;
        void a2;
        void a3;
        StructureNetherBridgePieces$Stairs a4;
        StructureNetherBridgePieces$Stairs structureNetherBridgePieces$Stairs = a4;
        void v1 = a3;
        void v2 = a2;
        StructureNetherBridgePieces$Stairs structureNetherBridgePieces$Stairs2 = a4;
        void v4 = a3;
        void v5 = a2;
        StructureNetherBridgePieces$Stairs structureNetherBridgePieces$Stairs3 = a4;
        void v7 = a3;
        void v8 = a2;
        StructureNetherBridgePieces$Stairs structureNetherBridgePieces$Stairs4 = a4;
        void v10 = a3;
        void v11 = a2;
        StructureNetherBridgePieces$Stairs structureNetherBridgePieces$Stairs5 = a4;
        void v13 = a3;
        a4.fillWithBlocks((World)v13, (StructureBoundingBox)a2, 0, 0, 0, 6, 1, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Stairs5.fillWithBlocks((World)v13, (StructureBoundingBox)a2, 0, 2, 0, 6, 10, 6, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Stairs5.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 2, 0, 1, 8, 0, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v11, 5, 2, 0, 6, 8, 0, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v10, (StructureBoundingBox)v11, 0, 2, 1, 0, 8, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Stairs4.fillWithBlocks((World)v10, (StructureBoundingBox)a2, 6, 2, 1, 6, 8, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Stairs4.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 1, 2, 6, 5, 8, 6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v8, 0, 3, 2, 0, 5, 4, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)v7, (StructureBoundingBox)v8, 6, 3, 2, 6, 5, 2, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Stairs3.fillWithBlocks((World)v7, (StructureBoundingBox)a2, 6, 3, 4, 6, 5, 4, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Stairs3.replaceAirAndLiquidDownwards((World)a3, Blocks.light_weighted_pressure_plate.getDefaultState(), 5, 2, 5, (StructureBoundingBox)a2);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v5, 4, 2, 5, 4, 3, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 3, 2, 5, 3, 4, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Stairs2.fillWithBlocks((World)v4, (StructureBoundingBox)a2, 2, 2, 5, 2, 5, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Stairs2.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 1, 2, 5, 1, 6, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v2, 1, 7, 1, 5, 7, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 6, 8, 2, 6, 8, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Stairs.fillWithBlocks((World)v1, (StructureBoundingBox)a2, 2, 6, 0, 4, 8, 0, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Stairs.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 2, 5, 0, 4, 5, 0, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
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

    public StructureNetherBridgePieces$Stairs() {
        StructureNetherBridgePieces$Stairs a;
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Stairs(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$Stairs a3;
        StructureNetherBridgePieces$Stairs structureNetherBridgePieces$Stairs = a3;
        super((int)a2);
        structureNetherBridgePieces$Stairs.coordBaseMode = a;
        structureNetherBridgePieces$Stairs.boundingBox = structureBoundingBox;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$Stairs a4;
        a4.getNextComponentNormal((StructureNetherBridgePieces$Start)a, a2, a3, 6, 2, false);
    }
}

