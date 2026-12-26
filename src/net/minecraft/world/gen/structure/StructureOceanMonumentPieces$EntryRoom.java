/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public class StructureOceanMonumentPieces$EntryRoom
extends StructureOceanMonumentPieces$Piece {
    public StructureOceanMonumentPieces$EntryRoom() {
        StructureOceanMonumentPieces$EntryRoom a;
    }

    public StructureOceanMonumentPieces$EntryRoom(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2) {
        super(1, a, a2, 1, 1, 1);
        StructureOceanMonumentPieces$EntryRoom a3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBoundingBox) {
        void a;
        void a2;
        StructureOceanMonumentPieces$EntryRoom a3;
        StructureOceanMonumentPieces$EntryRoom structureOceanMonumentPieces$EntryRoom = a3;
        void v1 = a2;
        void v2 = a;
        StructureOceanMonumentPieces$EntryRoom structureOceanMonumentPieces$EntryRoom2 = a3;
        void v4 = a2;
        void v5 = a;
        a3.fillWithBlocks((World)a2, (StructureBoundingBox)a, 0, 3, 0, 2, 3, 7, field_175824_d, field_175824_d, false);
        a3.fillWithBlocks((World)a2, (StructureBoundingBox)v5, 5, 3, 0, 7, 3, 7, field_175824_d, field_175824_d, false);
        a3.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 0, 2, 0, 1, 2, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$EntryRoom2.fillWithBlocks((World)v4, (StructureBoundingBox)a, 6, 2, 0, 7, 2, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$EntryRoom2.fillWithBlocks((World)a2, (StructureBoundingBox)a, 0, 1, 0, 0, 1, 7, field_175824_d, field_175824_d, false);
        a3.fillWithBlocks((World)a2, (StructureBoundingBox)v2, 7, 1, 0, 7, 1, 7, field_175824_d, field_175824_d, false);
        a3.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 0, 1, 7, 7, 3, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$EntryRoom.fillWithBlocks((World)v1, (StructureBoundingBox)a, 1, 1, 0, 2, 3, 0, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$EntryRoom.fillWithBlocks(world, (StructureBoundingBox)a, 5, 1, 0, 6, 3, 0, field_175824_d, field_175824_d, false);
        if (structureOceanMonumentPieces$EntryRoom.field_175830_k.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a3.func_181655_a((World)a2, (StructureBoundingBox)a, 3, 1, 7, 4, 2, 7, false);
        }
        if (a3.field_175830_k.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            a3.func_181655_a((World)a2, (StructureBoundingBox)a, 0, 1, 3, 1, 2, 4, false);
        }
        if (a3.field_175830_k.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            a3.func_181655_a((World)a2, (StructureBoundingBox)a, 6, 1, 3, 7, 2, 4, false);
        }
        return true;
    }
}

