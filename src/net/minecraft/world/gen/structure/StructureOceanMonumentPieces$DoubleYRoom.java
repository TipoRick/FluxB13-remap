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

public class StructureOceanMonumentPieces$DoubleYRoom
extends StructureOceanMonumentPieces$Piece {
    public StructureOceanMonumentPieces$DoubleYRoom(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        super(1, a, a2, 1, 2, 1);
        StructureOceanMonumentPieces$DoubleYRoom a4;
    }

    public StructureOceanMonumentPieces$DoubleYRoom() {
        StructureOceanMonumentPieces$DoubleYRoom a;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureOceanMonumentPieces$DoubleYRoom a5;
        if (a5.field_175830_k.field_175967_a / 25 > 0) {
            a5.func_175821_a(a, a3, 0, 0, a5.field_175830_k.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
        }
        StructureOceanMonumentPieces$RoomDefinition a6 = a5.field_175830_k.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()];
        if (a6.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a5.func_175819_a(a, a3, 1, 8, 1, 6, 8, 6, field_175825_e);
        }
        StructureOceanMonumentPieces$DoubleYRoom structureOceanMonumentPieces$DoubleYRoom = a5;
        World world = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureOceanMonumentPieces$DoubleYRoom structureOceanMonumentPieces$DoubleYRoom2 = a5;
        World world2 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureOceanMonumentPieces$DoubleYRoom structureOceanMonumentPieces$DoubleYRoom3 = a5;
        World world3 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        a5.fillWithBlocks(a, structureBoundingBox3, 0, 4, 0, 0, 4, 7, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world3, structureBoundingBox3, 7, 4, 0, 7, 4, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleYRoom3.fillWithBlocks(world3, a3, 1, 4, 0, 6, 4, 0, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleYRoom3.fillWithBlocks(a, a3, 1, 4, 7, 6, 4, 7, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox2, 2, 4, 1, 2, 4, 2, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world2, structureBoundingBox2, 1, 4, 2, 1, 4, 2, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleYRoom2.fillWithBlocks(world2, a3, 5, 4, 1, 5, 4, 2, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleYRoom2.fillWithBlocks(a, a3, 6, 4, 2, 6, 4, 2, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox, 2, 4, 5, 2, 4, 6, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world, structureBoundingBox, 1, 4, 5, 1, 4, 5, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleYRoom.fillWithBlocks(world, a3, 5, 4, 5, 5, 4, 6, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleYRoom.fillWithBlocks(a, a3, 6, 4, 5, 6, 4, 5, field_175824_d, field_175824_d, false);
        StructureOceanMonumentPieces$RoomDefinition a7 = a5.field_175830_k;
        int n = a4 = 1;
        while (true) {
            StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition;
            if (n > 5) break;
            int a8 = 0;
            if (a7.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
                StructureOceanMonumentPieces$DoubleYRoom structureOceanMonumentPieces$DoubleYRoom4 = a5;
                World world4 = a;
                int n2 = a4;
                a5.fillWithBlocks(world4, a3, 2, n2, a8, 2, n2 + 2, a8, field_175824_d, field_175824_d, false);
                int n3 = a4;
                structureOceanMonumentPieces$DoubleYRoom4.fillWithBlocks(world4, a3, 5, n3, a8, 5, n3 + 2, a8, field_175824_d, field_175824_d, false);
                int n4 = a8;
                structureOceanMonumentPieces$DoubleYRoom4.fillWithBlocks(a, a3, 3, a4 + 2, n4, 4, a4 + 2, n4, field_175824_d, field_175824_d, false);
            } else {
                World world5 = a;
                int n5 = a4;
                a5.fillWithBlocks(world5, a3, 0, n5, a8, 7, n5 + 2, a8, field_175824_d, field_175824_d, false);
                int n6 = a8;
                a5.fillWithBlocks(world5, a3, 0, a4 + 1, n6, 7, a4 + 1, n6, field_175825_e, field_175825_e, false);
            }
            a8 = 7;
            if (a7.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
                StructureOceanMonumentPieces$DoubleYRoom structureOceanMonumentPieces$DoubleYRoom5 = a5;
                World world6 = a;
                int n7 = a4;
                a5.fillWithBlocks(world6, a3, 2, n7, a8, 2, n7 + 2, a8, field_175824_d, field_175824_d, false);
                int n8 = a4;
                structureOceanMonumentPieces$DoubleYRoom5.fillWithBlocks(world6, a3, 5, n8, a8, 5, n8 + 2, a8, field_175824_d, field_175824_d, false);
                int n9 = a8;
                structureOceanMonumentPieces$DoubleYRoom5.fillWithBlocks(a, a3, 3, a4 + 2, n9, 4, a4 + 2, n9, field_175824_d, field_175824_d, false);
            } else {
                World world7 = a;
                int n10 = a4;
                a5.fillWithBlocks(world7, a3, 0, n10, a8, 7, n10 + 2, a8, field_175824_d, field_175824_d, false);
                int n11 = a8;
                a5.fillWithBlocks(world7, a3, 0, a4 + 1, n11, 7, a4 + 1, n11, field_175825_e, field_175825_e, false);
            }
            int a9 = 0;
            StructureOceanMonumentPieces$DoubleYRoom structureOceanMonumentPieces$DoubleYRoom6 = a5;
            if (a7.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
                int n12 = a9;
                structureOceanMonumentPieces$DoubleYRoom6.fillWithBlocks(a, a3, n12, a4, 2, n12, a4 + 2, 2, field_175824_d, field_175824_d, false);
                StructureOceanMonumentPieces$DoubleYRoom structureOceanMonumentPieces$DoubleYRoom7 = a5;
                int n13 = a9;
                structureOceanMonumentPieces$DoubleYRoom7.fillWithBlocks(a, a3, n13, a4, 5, n13, a4 + 2, 5, field_175824_d, field_175824_d, false);
                int n14 = a9;
                structureOceanMonumentPieces$DoubleYRoom7.fillWithBlocks(a, a3, n14, a4 + 2, 3, n14, a4 + 2, 4, field_175824_d, field_175824_d, false);
            } else {
                int n15 = a9;
                structureOceanMonumentPieces$DoubleYRoom6.fillWithBlocks(a, a3, n15, a4, 0, n15, a4 + 2, 7, field_175824_d, field_175824_d, false);
                int n16 = a9;
                a5.fillWithBlocks(a, a3, n16, a4 + 1, 0, n16, a4 + 1, 7, field_175825_e, field_175825_e, false);
            }
            a9 = 7;
            StructureOceanMonumentPieces$DoubleYRoom structureOceanMonumentPieces$DoubleYRoom8 = a5;
            if (a7.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
                int n17 = a9;
                structureOceanMonumentPieces$DoubleYRoom8.fillWithBlocks(a, a3, n17, a4, 2, n17, a4 + 2, 2, field_175824_d, field_175824_d, false);
                structureOceanMonumentPieces$RoomDefinition = a6;
                StructureOceanMonumentPieces$DoubleYRoom structureOceanMonumentPieces$DoubleYRoom9 = a5;
                int n18 = a9;
                structureOceanMonumentPieces$DoubleYRoom9.fillWithBlocks(a, a3, n18, a4, 5, n18, a4 + 2, 5, field_175824_d, field_175824_d, false);
                int n19 = a9;
                structureOceanMonumentPieces$DoubleYRoom9.fillWithBlocks(a, a3, n19, a4 + 2, 3, n19, a4 + 2, 4, field_175824_d, field_175824_d, false);
            } else {
                int n20 = a9;
                structureOceanMonumentPieces$DoubleYRoom8.fillWithBlocks(a, a3, n20, a4, 0, n20, a4 + 2, 7, field_175824_d, field_175824_d, false);
                structureOceanMonumentPieces$RoomDefinition = a6;
                int n21 = a9;
                a5.fillWithBlocks(a, a3, n21, a4 + 1, 0, n21, a4 + 1, 7, field_175825_e, field_175825_e, false);
            }
            a7 = structureOceanMonumentPieces$RoomDefinition;
            n = a4 += 4;
        }
        return true;
    }
}

