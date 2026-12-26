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

public class StructureOceanMonumentPieces$DoubleXRoom
extends StructureOceanMonumentPieces$Piece {
    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        StructureOceanMonumentPieces$DoubleXRoom a4;
        StructureOceanMonumentPieces$DoubleXRoom structureOceanMonumentPieces$DoubleXRoom = a4;
        StructureOceanMonumentPieces$RoomDefinition a5 = structureOceanMonumentPieces$DoubleXRoom.field_175830_k.field_175965_b[EnumFacing.EAST.getFrontOffsetY()];
        StructureOceanMonumentPieces$RoomDefinition a6 = structureOceanMonumentPieces$DoubleXRoom.field_175830_k;
        if (structureOceanMonumentPieces$DoubleXRoom.field_175830_k.field_175967_a / 25 > 0) {
            StructureOceanMonumentPieces$DoubleXRoom structureOceanMonumentPieces$DoubleXRoom2 = a4;
            structureOceanMonumentPieces$DoubleXRoom2.func_175821_a(a, a3, 8, 0, a5.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
            structureOceanMonumentPieces$DoubleXRoom2.func_175821_a(a, a3, 0, 0, a6.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
        }
        if (a6.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a4.func_175819_a(a, a3, 1, 4, 1, 7, 4, 6, field_175825_e);
        }
        if (a5.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a4.func_175819_a(a, a3, 8, 4, 1, 14, 4, 6, field_175825_e);
        }
        StructureOceanMonumentPieces$DoubleXRoom structureOceanMonumentPieces$DoubleXRoom3 = a4;
        World world = a;
        StructureOceanMonumentPieces$DoubleXRoom structureOceanMonumentPieces$DoubleXRoom4 = a4;
        World world2 = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureOceanMonumentPieces$DoubleXRoom structureOceanMonumentPieces$DoubleXRoom5 = a4;
        World world3 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureOceanMonumentPieces$DoubleXRoom structureOceanMonumentPieces$DoubleXRoom6 = a4;
        World world4 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        StructureOceanMonumentPieces$DoubleXRoom structureOceanMonumentPieces$DoubleXRoom7 = a4;
        World world5 = a;
        a4.fillWithBlocks(world5, a3, 0, 3, 0, 0, 3, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXRoom7.fillWithBlocks(world5, a3, 15, 3, 0, 15, 3, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXRoom7.fillWithBlocks(a, a3, 1, 3, 0, 15, 3, 0, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(a, structureBoundingBox3, 1, 3, 7, 14, 3, 7, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(world4, structureBoundingBox3, 0, 2, 0, 0, 2, 7, field_175825_e, field_175825_e, false);
        structureOceanMonumentPieces$DoubleXRoom6.fillWithBlocks(world4, a3, 15, 2, 0, 15, 2, 7, field_175825_e, field_175825_e, false);
        structureOceanMonumentPieces$DoubleXRoom6.fillWithBlocks(a, a3, 1, 2, 0, 15, 2, 0, field_175825_e, field_175825_e, false);
        a4.fillWithBlocks(a, structureBoundingBox2, 1, 2, 7, 14, 2, 7, field_175825_e, field_175825_e, false);
        a4.fillWithBlocks(world3, structureBoundingBox2, 0, 1, 0, 0, 1, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXRoom5.fillWithBlocks(world3, a3, 15, 1, 0, 15, 1, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXRoom5.fillWithBlocks(a, a3, 1, 1, 0, 15, 1, 0, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(a, structureBoundingBox, 1, 1, 7, 14, 1, 7, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(world2, structureBoundingBox, 5, 1, 0, 10, 1, 4, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXRoom4.fillWithBlocks(world2, a3, 6, 2, 0, 9, 2, 3, field_175825_e, field_175825_e, false);
        structureOceanMonumentPieces$DoubleXRoom4.fillWithBlocks(a, a3, 5, 3, 0, 10, 3, 4, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXRoom3.replaceAirAndLiquidDownwards(world, field_175826_b, 6, 2, 3, a3);
        structureOceanMonumentPieces$DoubleXRoom3.replaceAirAndLiquidDownwards(world, field_175826_b, 9, 2, 3, a3);
        if (a6.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 3, 1, 0, 4, 2, 0, false);
        }
        if (a6.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 3, 1, 7, 4, 2, 7, false);
        }
        if (a6.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 0, 1, 3, 0, 2, 4, false);
        }
        if (a5.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 11, 1, 0, 12, 2, 0, false);
        }
        if (a5.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 11, 1, 7, 12, 2, 7, false);
        }
        if (a5.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 15, 1, 3, 15, 2, 4, false);
        }
        return true;
    }

    public StructureOceanMonumentPieces$DoubleXRoom() {
        StructureOceanMonumentPieces$DoubleXRoom a;
    }

    public StructureOceanMonumentPieces$DoubleXRoom(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        super(1, a, a2, 2, 1, 1);
        StructureOceanMonumentPieces$DoubleXRoom a4;
    }
}

