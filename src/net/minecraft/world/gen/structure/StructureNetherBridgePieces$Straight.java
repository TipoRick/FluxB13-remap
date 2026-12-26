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

public class StructureNetherBridgePieces$Straight
extends StructureNetherBridgePieces$Piece {
    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$Straight a4;
        a4.getNextComponentZ((StructureNetherBridgePieces$Start)a, a2, a3, 1, 3, false);
    }

    public static StructureNetherBridgePieces$Straight func_175882_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -3, 0, 5, 10, 19, a6);
        if (StructureNetherBridgePieces$Straight.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Straight(a7, a2, a8, a6);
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
        StructureNetherBridgePieces$Straight a4;
        StructureNetherBridgePieces$Straight structureNetherBridgePieces$Straight = a4;
        void v1 = a3;
        void v2 = a2;
        StructureNetherBridgePieces$Straight structureNetherBridgePieces$Straight2 = a4;
        void v4 = a3;
        void v5 = a2;
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v5, 0, 3, 0, 4, 4, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 1, 5, 0, 3, 7, 18, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Straight2.fillWithBlocks((World)v4, (StructureBoundingBox)a2, 0, 5, 0, 0, 5, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Straight2.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 4, 5, 0, 4, 5, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v2, 0, 2, 0, 4, 2, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 0, 2, 13, 4, 2, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Straight.fillWithBlocks((World)v1, (StructureBoundingBox)a2, 0, 0, 0, 4, 1, 3, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Straight.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 0, 15, 4, 1, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        int n = a = 0;
        while (true) {
            int a5;
            if (n > 4) break;
            int n2 = a5 = 0;
            while (true) {
                if (n2 > 2) break;
                StructureNetherBridgePieces$Straight structureNetherBridgePieces$Straight3 = a4;
                structureNetherBridgePieces$Straight3.setBlockState((World)a3, Blocks.light_weighted_pressure_plate.getDefaultState(), a, -1, a5, (StructureBoundingBox)a2);
                structureNetherBridgePieces$Straight3.setBlockState((World)a3, Blocks.light_weighted_pressure_plate.getDefaultState(), a, -1, 18 - a5++, (StructureBoundingBox)a2);
                n2 = a5;
            }
            n = ++a;
        }
        void v9 = a3;
        void v10 = a2;
        StructureNetherBridgePieces$Straight structureNetherBridgePieces$Straight4 = a4;
        void v12 = a3;
        void v13 = a2;
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 1, 1, 0, 4, 1, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v13, 0, 3, 4, 0, 4, 4, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)v12, (StructureBoundingBox)v13, 0, 3, 14, 0, 4, 14, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Straight4.fillWithBlocks((World)v12, (StructureBoundingBox)a2, 0, 1, 17, 0, 4, 17, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Straight4.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 4, 1, 1, 4, 4, 1, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v10, 4, 3, 4, 4, 4, 4, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)v9, (StructureBoundingBox)v10, 4, 3, 14, 4, 4, 14, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)v9, (StructureBoundingBox)a2, 4, 1, 17, 4, 4, 17, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        return true;
    }

    public StructureNetherBridgePieces$Straight() {
        StructureNetherBridgePieces$Straight a;
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Straight(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$Straight a3;
        StructureNetherBridgePieces$Straight structureNetherBridgePieces$Straight = a3;
        super((int)a2);
        structureNetherBridgePieces$Straight.coordBaseMode = a;
        structureNetherBridgePieces$Straight.boundingBox = structureBoundingBox;
    }
}

