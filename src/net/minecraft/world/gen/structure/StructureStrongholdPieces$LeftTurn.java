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
import net.minecraft.world.gen.structure.StructureStrongholdPieces;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs2;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold;

public class StructureStrongholdPieces$LeftTurn
extends StructureStrongholdPieces$Stronghold {
    public StructureStrongholdPieces$LeftTurn() {
        StructureStrongholdPieces$LeftTurn a;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureStrongholdPieces$LeftTurn a4;
        if (a4.coordBaseMode != EnumFacing.WEST && a4.coordBaseMode != EnumFacing.EAST) {
            a4.getNextComponentX((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 1);
            return;
        }
        a4.getNextComponentZ((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 1);
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        StructureStrongholdPieces$LeftTurn a4;
        if (a4.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        StructureStrongholdPieces$LeftTurn structureStrongholdPieces$LeftTurn = a4;
        structureStrongholdPieces$LeftTurn.fillWithRandomizedBlocks(a, a3, 0, 0, 0, 4, 4, 4, true, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$LeftTurn.placeDoor(a, a2, a3, a4.field_143013_d, 1, 1, 0);
        if (a4.coordBaseMode != EnumFacing.WEST && a4.coordBaseMode != EnumFacing.EAST) {
            a4.fillWithBlocks(a, a3, 4, 1, 1, 4, 3, 3, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        } else {
            a4.fillWithBlocks(a, a3, 0, 1, 1, 0, 3, 3, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public StructureStrongholdPieces$LeftTurn(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        super((int)a3);
        void a;
        void a2;
        void a3;
        StructureStrongholdPieces$LeftTurn a4;
        a4.coordBaseMode = a2;
        a4.field_143013_d = a4.getRandomDoor((Random)a);
        a4.boundingBox = structureBoundingBox;
    }

    public static StructureStrongholdPieces$LeftTurn func_175867_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -1, 0, 5, 5, 5, a6);
        if (StructureStrongholdPieces$LeftTurn.canStrongholdGoDeeper(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureStrongholdPieces$LeftTurn(a7, a2, a8, a6);
        }
        return null;
    }
}

