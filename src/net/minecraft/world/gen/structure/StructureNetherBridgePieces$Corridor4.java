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

public class StructureNetherBridgePieces$Corridor4
extends StructureNetherBridgePieces$Piece {
    public StructureNetherBridgePieces$Corridor4() {
        StructureNetherBridgePieces$Corridor4 a;
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Corridor4(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$Corridor4 a3;
        StructureNetherBridgePieces$Corridor4 structureNetherBridgePieces$Corridor4 = a3;
        super((int)a2);
        structureNetherBridgePieces$Corridor4.coordBaseMode = a;
        structureNetherBridgePieces$Corridor4.boundingBox = structureBoundingBox;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$Corridor4 a4;
        int a5 = 1;
        if (a4.coordBaseMode == EnumFacing.UP || a4.coordBaseMode == EnumFacing.WEST) {
            a5 = 5;
        }
        Random random = a3;
        a4.getNextComponentX((StructureNetherBridgePieces$Start)a, a2, random, 0, a5, random.nextInt(8) > 0);
        Random random2 = a3;
        a4.getNextComponentNormal((StructureNetherBridgePieces$Start)a, a2, random2, 0, a5, random2.nextInt(8) > 0);
    }

    public static StructureNetherBridgePieces$Corridor4 func_175880_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -3, 0, 0, 9, 7, 9, a6);
        if (StructureNetherBridgePieces$Corridor4.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Corridor4(a7, a2, a8, a6);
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
        StructureNetherBridgePieces$Corridor4 a4;
        StructureNetherBridgePieces$Corridor4 structureNetherBridgePieces$Corridor4 = a4;
        void v1 = a3;
        void v2 = a2;
        StructureNetherBridgePieces$Corridor4 structureNetherBridgePieces$Corridor42 = a4;
        void v4 = a3;
        void v5 = a2;
        StructureNetherBridgePieces$Corridor4 structureNetherBridgePieces$Corridor43 = a4;
        void v7 = a3;
        void v8 = a2;
        StructureNetherBridgePieces$Corridor4 structureNetherBridgePieces$Corridor44 = a4;
        void v10 = a3;
        void v11 = a2;
        StructureNetherBridgePieces$Corridor4 structureNetherBridgePieces$Corridor45 = a4;
        void v13 = a3;
        a4.fillWithBlocks((World)v13, (StructureBoundingBox)a2, 0, 0, 0, 8, 1, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Corridor45.fillWithBlocks((World)v13, (StructureBoundingBox)a2, 0, 2, 0, 8, 5, 8, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Corridor45.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 6, 0, 8, 6, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v11, 0, 2, 0, 2, 5, 0, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v10, (StructureBoundingBox)v11, 6, 2, 0, 8, 5, 0, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Corridor44.fillWithBlocks((World)v10, (StructureBoundingBox)a2, 1, 3, 0, 1, 4, 0, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Corridor44.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 7, 3, 0, 7, 4, 0, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v8, 0, 2, 4, 8, 2, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v7, (StructureBoundingBox)v8, 1, 1, 4, 2, 2, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Corridor43.fillWithBlocks((World)v7, (StructureBoundingBox)a2, 6, 1, 4, 7, 2, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Corridor43.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 3, 8, 8, 3, 8, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v5, 0, 3, 6, 0, 3, 7, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 8, 3, 6, 8, 3, 7, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Corridor42.fillWithBlocks((World)v4, (StructureBoundingBox)a2, 0, 3, 4, 0, 5, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Corridor42.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 8, 3, 4, 8, 5, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v2, 1, 3, 5, 2, 5, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 6, 3, 5, 7, 5, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Corridor4.fillWithBlocks((World)v1, (StructureBoundingBox)a2, 1, 4, 5, 1, 5, 5, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Corridor4.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 7, 4, 5, 7, 5, 5, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        int n = a = 0;
        while (true) {
            int a5;
            if (n > 5) break;
            int n2 = a5 = 0;
            while (true) {
                if (n2 > 8) break;
                a4.setBlockState((World)a3, Blocks.light_weighted_pressure_plate.getDefaultState(), a5++, -1, a, (StructureBoundingBox)a2);
                n2 = a5;
            }
            n = ++a;
        }
        return true;
    }
}

