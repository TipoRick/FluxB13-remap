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
import net.minecraft.world.gen.structure.StructureStrongholdPieces$LeftTurn;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs2;

public class StructureStrongholdPieces$RightTurn
extends StructureStrongholdPieces$LeftTurn {
    public StructureStrongholdPieces$RightTurn() {
        StructureStrongholdPieces$RightTurn a;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureStrongholdPieces$RightTurn a4;
        if (a4.coordBaseMode != EnumFacing.WEST && a4.coordBaseMode != EnumFacing.EAST) {
            a4.getNextComponentZ((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 1);
            return;
        }
        a4.getNextComponentX((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 1);
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        StructureStrongholdPieces$RightTurn a4;
        if (a4.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        StructureStrongholdPieces$RightTurn structureStrongholdPieces$RightTurn = a4;
        structureStrongholdPieces$RightTurn.fillWithRandomizedBlocks(a, a3, 0, 0, 0, 4, 4, 4, true, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$RightTurn.placeDoor(a, a2, a3, a4.field_143013_d, 1, 1, 0);
        if (a4.coordBaseMode != EnumFacing.WEST && a4.coordBaseMode != EnumFacing.EAST) {
            a4.fillWithBlocks(a, a3, 0, 1, 1, 0, 3, 3, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        } else {
            a4.fillWithBlocks(a, a3, 4, 1, 1, 4, 3, 3, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        return true;
    }
}

