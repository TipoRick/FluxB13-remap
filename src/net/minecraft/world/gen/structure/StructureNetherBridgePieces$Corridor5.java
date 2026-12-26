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

public class StructureNetherBridgePieces$Corridor5
extends StructureNetherBridgePieces$Piece {
    public StructureNetherBridgePieces$Corridor5() {
        StructureNetherBridgePieces$Corridor5 a;
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Corridor5(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$Corridor5 a3;
        StructureNetherBridgePieces$Corridor5 structureNetherBridgePieces$Corridor5 = a3;
        super((int)a2);
        structureNetherBridgePieces$Corridor5.coordBaseMode = a;
        structureNetherBridgePieces$Corridor5.boundingBox = structureBoundingBox;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$Corridor5 a4;
        a4.getNextComponentZ((StructureNetherBridgePieces$Start)a, a2, a3, 1, 0, true);
    }

    public static StructureNetherBridgePieces$Corridor5 func_175877_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, 0, 0, 5, 7, 5, a6);
        if (StructureNetherBridgePieces$Corridor5.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Corridor5(a7, a2, a8, a6);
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
        StructureNetherBridgePieces$Corridor5 a4;
        StructureNetherBridgePieces$Corridor5 structureNetherBridgePieces$Corridor5 = a4;
        void v1 = a3;
        void v2 = a2;
        StructureNetherBridgePieces$Corridor5 structureNetherBridgePieces$Corridor52 = a4;
        void v4 = a3;
        void v5 = a2;
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 0, 0, 4, 1, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v5, 0, 2, 0, 4, 5, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a4.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 0, 2, 0, 0, 5, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Corridor52.fillWithBlocks((World)v4, (StructureBoundingBox)a2, 4, 2, 0, 4, 5, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Corridor52.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 3, 1, 0, 4, 1, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v2, 0, 3, 3, 0, 4, 3, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 4, 3, 1, 4, 4, 1, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Corridor5.fillWithBlocks((World)v1, (StructureBoundingBox)a2, 4, 3, 3, 4, 4, 3, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Corridor5.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 6, 0, 4, 6, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        int n = a = 0;
        while (true) {
            int a5;
            if (n > 4) break;
            int n2 = a5 = 0;
            while (true) {
                if (n2 > 4) break;
                a4.setBlockState((World)a3, Blocks.light_weighted_pressure_plate.getDefaultState(), a, -1, a5++, (StructureBoundingBox)a2);
                n2 = a5;
            }
            n = ++a;
        }
        return true;
    }
}

