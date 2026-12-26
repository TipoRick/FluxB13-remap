/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.client.gui.GuiOverlayDebug$1;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Piece;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Start;

public class StructureNetherBridgePieces$Crossing3
extends StructureNetherBridgePieces$Piece {
    /*
     * Enabled aggressive block sorting
     */
    public StructureNetherBridgePieces$Crossing3(Random a, int a2, int a3) {
        super(0);
        StructureNetherBridgePieces$Crossing3 a4;
        a4.coordBaseMode = EnumFacing$Plane.VERTICAL.random(a);
        switch (GuiOverlayDebug$1.field_178907_a[a4.coordBaseMode.ordinal()]) {
            case 1: 
            case 2: {
                int n = a2;
                a4.boundingBox = new StructureBoundingBox(n, 64, a3, n + 19 - 1, 73, a3 + 19 - 1);
                return;
            }
        }
        int n = a2;
        a4.boundingBox = new StructureBoundingBox(n, 64, a3, n + 19 - 1, 73, a3 + 19 - 1);
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$Crossing3 a4;
        a4.getNextComponentZ((StructureNetherBridgePieces$Start)a, a2, a3, 8, 3, false);
        a4.getNextComponentX((StructureNetherBridgePieces$Start)a, a2, a3, 3, 8, false);
        a4.getNextComponentNormal((StructureNetherBridgePieces$Start)a, a2, a3, 3, 8, false);
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Crossing3(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$Crossing3 a3;
        StructureNetherBridgePieces$Crossing3 structureNetherBridgePieces$Crossing3 = a3;
        super((int)a2);
        structureNetherBridgePieces$Crossing3.coordBaseMode = a;
        structureNetherBridgePieces$Crossing3.boundingBox = structureBoundingBox;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBoundingBox) {
        int a;
        int a2;
        void a3;
        void a4;
        StructureNetherBridgePieces$Crossing3 a5;
        StructureNetherBridgePieces$Crossing3 structureNetherBridgePieces$Crossing3 = a5;
        void v1 = a4;
        void v2 = a3;
        StructureNetherBridgePieces$Crossing3 structureNetherBridgePieces$Crossing32 = a5;
        void v4 = a4;
        void v5 = a3;
        StructureNetherBridgePieces$Crossing3 structureNetherBridgePieces$Crossing33 = a5;
        void v7 = a4;
        void v8 = a3;
        StructureNetherBridgePieces$Crossing3 structureNetherBridgePieces$Crossing34 = a5;
        void v10 = a4;
        void v11 = a3;
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v11, 7, 3, 0, 11, 4, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v10, (StructureBoundingBox)v11, 0, 3, 7, 18, 4, 11, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing34.fillWithBlocks((World)v10, (StructureBoundingBox)a3, 8, 5, 0, 10, 7, 18, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureNetherBridgePieces$Crossing34.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 0, 5, 8, 18, 7, 10, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v8, 7, 5, 0, 7, 5, 7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v7, (StructureBoundingBox)v8, 7, 5, 11, 7, 5, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing33.fillWithBlocks((World)v7, (StructureBoundingBox)a3, 11, 5, 0, 11, 5, 7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing33.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 11, 5, 11, 11, 5, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v5, 0, 5, 7, 7, 5, 7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 11, 5, 7, 18, 5, 7, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing32.fillWithBlocks((World)v4, (StructureBoundingBox)a3, 0, 5, 11, 7, 5, 11, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing32.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 11, 5, 11, 18, 5, 11, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v2, 7, 2, 0, 11, 2, 5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 7, 2, 13, 11, 2, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing3.fillWithBlocks((World)v1, (StructureBoundingBox)a3, 7, 0, 0, 11, 1, 3, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Crossing3.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 7, 0, 15, 11, 1, 18, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        int n = a2 = 7;
        while (true) {
            if (n > 11) break;
            int n2 = a = 0;
            while (true) {
                if (n2 > 2) break;
                StructureNetherBridgePieces$Crossing3 structureNetherBridgePieces$Crossing35 = a5;
                structureNetherBridgePieces$Crossing35.setBlockState((World)a4, Blocks.light_weighted_pressure_plate.getDefaultState(), a2, -1, a, (StructureBoundingBox)a3);
                structureNetherBridgePieces$Crossing35.setBlockState((World)a4, Blocks.light_weighted_pressure_plate.getDefaultState(), a2, -1, 18 - a++, (StructureBoundingBox)a3);
                n2 = a;
            }
            n = ++a2;
        }
        void v15 = a4;
        void v16 = a3;
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 0, 2, 7, 5, 2, 11, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v16, 13, 2, 7, 18, 2, 11, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v15, (StructureBoundingBox)v16, 0, 0, 7, 3, 1, 11, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a5.fillWithBlocks((World)v15, (StructureBoundingBox)a3, 15, 0, 7, 18, 1, 11, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        int n3 = a2 = 0;
        while (true) {
            if (n3 > 2) break;
            int n4 = a = 7;
            while (true) {
                if (n4 > 11) break;
                StructureNetherBridgePieces$Crossing3 structureNetherBridgePieces$Crossing36 = a5;
                structureNetherBridgePieces$Crossing36.setBlockState((World)a4, Blocks.light_weighted_pressure_plate.getDefaultState(), a2, -1, a, (StructureBoundingBox)a3);
                structureNetherBridgePieces$Crossing36.setBlockState((World)a4, Blocks.light_weighted_pressure_plate.getDefaultState(), 18 - a2, -1, a++, (StructureBoundingBox)a3);
                n4 = a;
            }
            n3 = ++a2;
        }
        return true;
    }

    public static StructureNetherBridgePieces$Crossing3 func_175885_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -8, -3, 0, 19, 10, 19, a6);
        if (StructureNetherBridgePieces$Crossing3.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Crossing3(a7, a2, a8, a6);
        }
        return null;
    }

    public StructureNetherBridgePieces$Crossing3() {
        StructureNetherBridgePieces$Crossing3 a;
    }
}

