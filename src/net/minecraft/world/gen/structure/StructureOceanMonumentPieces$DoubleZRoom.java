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

public class StructureOceanMonumentPieces$DoubleZRoom
extends StructureOceanMonumentPieces$Piece {
    public StructureOceanMonumentPieces$DoubleZRoom(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        super(1, a, a2, 1, 1, 2);
        StructureOceanMonumentPieces$DoubleZRoom a4;
    }

    public StructureOceanMonumentPieces$DoubleZRoom() {
        StructureOceanMonumentPieces$DoubleZRoom a;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        StructureOceanMonumentPieces$DoubleZRoom a4;
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom = a4;
        StructureOceanMonumentPieces$RoomDefinition a5 = structureOceanMonumentPieces$DoubleZRoom.field_175830_k.field_175965_b[EnumFacing.WEST.getFrontOffsetY()];
        StructureOceanMonumentPieces$RoomDefinition a6 = structureOceanMonumentPieces$DoubleZRoom.field_175830_k;
        if (structureOceanMonumentPieces$DoubleZRoom.field_175830_k.field_175967_a / 25 > 0) {
            StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom2 = a4;
            structureOceanMonumentPieces$DoubleZRoom2.func_175821_a(a, a3, 0, 8, a5.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
            structureOceanMonumentPieces$DoubleZRoom2.func_175821_a(a, a3, 0, 0, a6.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
        }
        if (a6.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a4.func_175819_a(a, a3, 1, 4, 1, 6, 4, 7, field_175825_e);
        }
        if (a5.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a4.func_175819_a(a, a3, 1, 4, 8, 6, 4, 14, field_175825_e);
        }
        World world = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom3 = a4;
        World world2 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom4 = a4;
        World world3 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom5 = a4;
        World world4 = a;
        StructureBoundingBox structureBoundingBox4 = a3;
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom6 = a4;
        World world5 = a;
        StructureBoundingBox structureBoundingBox5 = a3;
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom7 = a4;
        World world6 = a;
        StructureBoundingBox structureBoundingBox6 = a3;
        a4.fillWithBlocks(a, structureBoundingBox6, 0, 3, 0, 0, 3, 15, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(world6, structureBoundingBox6, 7, 3, 0, 7, 3, 15, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom7.fillWithBlocks(world6, a3, 1, 3, 0, 7, 3, 0, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom7.fillWithBlocks(a, a3, 1, 3, 15, 6, 3, 15, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(a, structureBoundingBox5, 0, 2, 0, 0, 2, 15, field_175825_e, field_175825_e, false);
        a4.fillWithBlocks(world5, structureBoundingBox5, 7, 2, 0, 7, 2, 15, field_175825_e, field_175825_e, false);
        structureOceanMonumentPieces$DoubleZRoom6.fillWithBlocks(world5, a3, 1, 2, 0, 7, 2, 0, field_175825_e, field_175825_e, false);
        structureOceanMonumentPieces$DoubleZRoom6.fillWithBlocks(a, a3, 1, 2, 15, 6, 2, 15, field_175825_e, field_175825_e, false);
        a4.fillWithBlocks(a, structureBoundingBox4, 0, 1, 0, 0, 1, 15, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(world4, structureBoundingBox4, 7, 1, 0, 7, 1, 15, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom5.fillWithBlocks(world4, a3, 1, 1, 0, 7, 1, 0, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom5.fillWithBlocks(a, a3, 1, 1, 15, 6, 1, 15, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(a, structureBoundingBox3, 1, 1, 1, 1, 1, 2, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(world3, structureBoundingBox3, 6, 1, 1, 6, 1, 2, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom4.fillWithBlocks(world3, a3, 1, 3, 1, 1, 3, 2, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom4.fillWithBlocks(a, a3, 6, 3, 1, 6, 3, 2, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(a, structureBoundingBox2, 1, 1, 13, 1, 1, 14, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(world2, structureBoundingBox2, 6, 1, 13, 6, 1, 14, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom3.fillWithBlocks(world2, a3, 1, 3, 13, 1, 3, 14, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom3.fillWithBlocks(a, a3, 6, 3, 13, 6, 3, 14, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(a, structureBoundingBox, 2, 1, 6, 2, 3, 6, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(world, structureBoundingBox, 5, 1, 6, 5, 3, 6, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(world, a3, 2, 1, 9, 2, 3, 9, field_175824_d, field_175824_d, false);
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom8 = a4;
        World world7 = a;
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom9 = a4;
        World world8 = a;
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom10 = a4;
        World world9 = a;
        StructureBoundingBox structureBoundingBox7 = a3;
        StructureOceanMonumentPieces$DoubleZRoom structureOceanMonumentPieces$DoubleZRoom11 = a4;
        World world10 = a;
        a4.fillWithBlocks(world10, a3, 5, 1, 9, 5, 3, 9, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom11.fillWithBlocks(world10, a3, 3, 2, 6, 4, 2, 6, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom11.fillWithBlocks(a, a3, 3, 2, 9, 4, 2, 9, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(a, structureBoundingBox7, 2, 2, 7, 2, 2, 8, field_175824_d, field_175824_d, false);
        a4.fillWithBlocks(world9, structureBoundingBox7, 5, 2, 7, 5, 2, 8, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleZRoom10.replaceAirAndLiquidDownwards(world9, field_175826_b, 2, 2, 5, a3);
        structureOceanMonumentPieces$DoubleZRoom10.replaceAirAndLiquidDownwards(a, field_175826_b, 5, 2, 5, a3);
        a4.replaceAirAndLiquidDownwards(world8, field_175826_b, 2, 2, 10, a3);
        structureOceanMonumentPieces$DoubleZRoom9.replaceAirAndLiquidDownwards(world8, field_175826_b, 5, 2, 10, a3);
        structureOceanMonumentPieces$DoubleZRoom9.replaceAirAndLiquidDownwards(a, field_175824_d, 2, 3, 5, a3);
        a4.replaceAirAndLiquidDownwards(world7, field_175824_d, 5, 3, 5, a3);
        structureOceanMonumentPieces$DoubleZRoom8.replaceAirAndLiquidDownwards(world7, field_175824_d, 2, 3, 10, a3);
        structureOceanMonumentPieces$DoubleZRoom8.replaceAirAndLiquidDownwards(a, field_175824_d, 5, 3, 10, a3);
        if (a6.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 3, 1, 0, 4, 2, 0, false);
        }
        if (a6.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 7, 1, 3, 7, 2, 4, false);
        }
        if (a6.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 0, 1, 3, 0, 2, 4, false);
        }
        if (a5.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 3, 1, 15, 4, 2, 15, false);
        }
        if (a5.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 0, 1, 11, 0, 2, 12, false);
        }
        if (a5.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            a4.func_181655_a(a, a3, 7, 1, 11, 7, 2, 12, false);
        }
        return true;
    }
}

