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

public class StructureNetherBridgePieces$Corridor3
extends StructureNetherBridgePieces$Piece {
    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureNetherBridgePieces$Corridor3 a5;
        int a6 = a5.getMetadataWithOffset(Blocks.web, 2);
        int n = a4 = 0;
        while (true) {
            int a7;
            if (n > 9) break;
            int a8 = Math.max(1, 7 - a4);
            int a9 = Math.min(Math.max(a8 + 5, 14 - a4), 13);
            int n2 = a4;
            StructureNetherBridgePieces$Corridor3 structureNetherBridgePieces$Corridor3 = a5;
            int n3 = a4;
            structureNetherBridgePieces$Corridor3.fillWithBlocks(a, a3, 0, 0, n3, 4, a8, n3, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
            int n4 = a4;
            structureNetherBridgePieces$Corridor3.fillWithBlocks(a, a3, 1, a8 + 1, n4, 3, a9 - 1, n4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
            if (a4 <= 6) {
                StructureNetherBridgePieces$Corridor3 structureNetherBridgePieces$Corridor32 = a5;
                World world = a;
                a5.replaceAirAndLiquidDownwards(world, Blocks.web.getStateById(a6), 1, a8 + 1, a4, a3);
                structureNetherBridgePieces$Corridor32.replaceAirAndLiquidDownwards(world, Blocks.web.getStateById(a6), 2, a8 + 1, a4, a3);
                structureNetherBridgePieces$Corridor32.replaceAirAndLiquidDownwards(a, Blocks.web.getStateById(a6), 3, a8 + 1, a4, a3);
            }
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            int n5 = a9;
            a5.fillWithBlocks(a, structureBoundingBox, 0, n5, a4, 4, n5, a4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
            int n6 = a4;
            a5.fillWithBlocks(world, structureBoundingBox, 0, a8 + 1, n6, 0, a9 - 1, n6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
            int n7 = a4;
            a5.fillWithBlocks(world, a3, 4, a8 + 1, n7, 4, a9 - 1, n7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
            if ((a4 & 1) == 0) {
                StructureNetherBridgePieces$Corridor3 structureNetherBridgePieces$Corridor33 = a5;
                int n8 = a4;
                structureNetherBridgePieces$Corridor33.fillWithBlocks(a, a3, 0, a8 + 2, n8, 0, a8 + 3, n8, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
                int n9 = a4;
                structureNetherBridgePieces$Corridor33.fillWithBlocks(a, a3, 4, a8 + 2, n9, 4, a8 + 3, n9, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            }
            int n10 = a7 = 0;
            while (true) {
                void a10;
                if (n10 > 4) break;
                a5.setBlockState(a, Blocks.light_weighted_pressure_plate.getDefaultState(), a7++, -1, (int)a10, a3);
                n10 = a7;
            }
            n = ++a4;
        }
        return true;
    }

    public StructureNetherBridgePieces$Corridor3() {
        StructureNetherBridgePieces$Corridor3 a;
    }

    public static StructureNetherBridgePieces$Corridor3 func_175883_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -7, 0, 5, 14, 10, a6);
        if (StructureNetherBridgePieces$Corridor3.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Corridor3(a7, a2, a8, a6);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Corridor3(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$Corridor3 a3;
        StructureNetherBridgePieces$Corridor3 structureNetherBridgePieces$Corridor3 = a3;
        super((int)a2);
        structureNetherBridgePieces$Corridor3.coordBaseMode = a;
        structureNetherBridgePieces$Corridor3.boundingBox = structureBoundingBox;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$Corridor3 a4;
        a4.getNextComponentZ((StructureNetherBridgePieces$Start)a, a2, a3, 1, 0, true);
    }
}

