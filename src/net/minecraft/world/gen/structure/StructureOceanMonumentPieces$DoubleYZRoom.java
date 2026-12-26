/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public class StructureOceanMonumentPieces$DoubleYZRoom
extends StructureOceanMonumentPieces$Piece {
    public StructureOceanMonumentPieces$DoubleYZRoom(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        super(1, a, a2, 1, 2, 2);
        StructureOceanMonumentPieces$DoubleYZRoom a4;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        IBlockState a4;
        int a5;
        StructureOceanMonumentPieces$DoubleYZRoom a6;
        StructureOceanMonumentPieces$DoubleYZRoom structureOceanMonumentPieces$DoubleYZRoom = a6;
        StructureOceanMonumentPieces$RoomDefinition a7 = structureOceanMonumentPieces$DoubleYZRoom.field_175830_k.field_175965_b[EnumFacing.WEST.getFrontOffsetY()];
        StructureOceanMonumentPieces$RoomDefinition a8 = structureOceanMonumentPieces$DoubleYZRoom.field_175830_k;
        StructureOceanMonumentPieces$RoomDefinition a9 = a7.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()];
        StructureOceanMonumentPieces$RoomDefinition a10 = a8.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()];
        if (structureOceanMonumentPieces$DoubleYZRoom.field_175830_k.field_175967_a / 25 > 0) {
            StructureOceanMonumentPieces$DoubleYZRoom structureOceanMonumentPieces$DoubleYZRoom2 = a6;
            structureOceanMonumentPieces$DoubleYZRoom2.func_175821_a(a, a3, 0, 8, a7.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
            structureOceanMonumentPieces$DoubleYZRoom2.func_175821_a(a, a3, 0, 0, a8.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
        }
        if (a10.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a6.func_175819_a(a, a3, 1, 8, 1, 6, 8, 7, field_175825_e);
        }
        if (a9.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a6.func_175819_a(a, a3, 1, 8, 8, 6, 8, 14, field_175825_e);
        }
        int n = a5 = 1;
        while (true) {
            block24: {
                block23: {
                    if (n > 7) break;
                    a4 = field_175824_d;
                    if (a5 == 2) break block23;
                    if (a5 != 6) break block24;
                }
                a4 = field_175825_e;
            }
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            int n2 = a5;
            IBlockState iBlockState = a4;
            a6.fillWithBlocks(a, a3, 0, n2, 0, 0, n2, 15, iBlockState, iBlockState, false);
            int n3 = a5;
            IBlockState iBlockState2 = a4;
            a6.fillWithBlocks(a, structureBoundingBox, 7, n3, 0, 7, n3, 15, iBlockState2, iBlockState2, false);
            int n4 = a5;
            IBlockState iBlockState3 = a4;
            a6.fillWithBlocks(world, structureBoundingBox, 1, n4, 0, 6, n4, 0, iBlockState3, iBlockState3, false);
            int n5 = a5++;
            IBlockState iBlockState4 = a4;
            a6.fillWithBlocks(world, a3, 1, n5, 15, 6, n5, 15, iBlockState4, iBlockState4, false);
            n = a5;
        }
        int n6 = a5 = 1;
        while (true) {
            block26: {
                block25: {
                    if (n6 > 7) break;
                    a4 = field_175827_c;
                    if (a5 == 2) break block25;
                    if (a5 != 6) break block26;
                }
                a4 = field_175826_b;
            }
            int n7 = a5++;
            IBlockState iBlockState = a4;
            a6.fillWithBlocks(a, a3, 3, n7, 7, 4, n7, 8, iBlockState, iBlockState, false);
            n6 = a5;
        }
        if (a8.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a6.func_181655_a(a, a3, 3, 1, 0, 4, 2, 0, false);
        }
        if (a8.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            a6.func_181655_a(a, a3, 7, 1, 3, 7, 2, 4, false);
        }
        if (a8.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            a6.func_181655_a(a, a3, 0, 1, 3, 0, 2, 4, false);
        }
        if (a7.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a6.func_181655_a(a, a3, 3, 1, 15, 4, 2, 15, false);
        }
        if (a7.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            a6.func_181655_a(a, a3, 0, 1, 11, 0, 2, 12, false);
        }
        if (a7.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            a6.func_181655_a(a, a3, 7, 1, 11, 7, 2, 12, false);
        }
        if (a10.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a6.func_181655_a(a, a3, 3, 5, 0, 4, 6, 0, false);
        }
        if (a10.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            StructureOceanMonumentPieces$DoubleYZRoom structureOceanMonumentPieces$DoubleYZRoom3 = a6;
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            a6.func_181655_a(a, structureBoundingBox, 7, 5, 3, 7, 6, 4, false);
            a6.fillWithBlocks(world, structureBoundingBox, 5, 4, 2, 6, 4, 5, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$DoubleYZRoom3.fillWithBlocks(world, a3, 6, 1, 2, 6, 3, 2, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$DoubleYZRoom3.fillWithBlocks(a, a3, 6, 1, 5, 6, 3, 5, field_175824_d, field_175824_d, false);
        }
        if (a10.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            StructureOceanMonumentPieces$DoubleYZRoom structureOceanMonumentPieces$DoubleYZRoom4 = a6;
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            a6.func_181655_a(a, structureBoundingBox, 0, 5, 3, 0, 6, 4, false);
            a6.fillWithBlocks(world, structureBoundingBox, 1, 4, 2, 2, 4, 5, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$DoubleYZRoom4.fillWithBlocks(world, a3, 1, 1, 2, 1, 3, 2, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$DoubleYZRoom4.fillWithBlocks(a, a3, 1, 1, 5, 1, 3, 5, field_175824_d, field_175824_d, false);
        }
        if (a9.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a6.func_181655_a(a, a3, 3, 5, 15, 4, 6, 15, false);
        }
        if (a9.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            StructureOceanMonumentPieces$DoubleYZRoom structureOceanMonumentPieces$DoubleYZRoom5 = a6;
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            a6.func_181655_a(a, structureBoundingBox, 0, 5, 11, 0, 6, 12, false);
            a6.fillWithBlocks(world, structureBoundingBox, 1, 4, 10, 2, 4, 13, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$DoubleYZRoom5.fillWithBlocks(world, a3, 1, 1, 10, 1, 3, 10, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$DoubleYZRoom5.fillWithBlocks(a, a3, 1, 1, 13, 1, 3, 13, field_175824_d, field_175824_d, false);
        }
        if (a9.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            StructureOceanMonumentPieces$DoubleYZRoom structureOceanMonumentPieces$DoubleYZRoom6 = a6;
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            a6.func_181655_a(a, structureBoundingBox, 7, 5, 11, 7, 6, 12, false);
            a6.fillWithBlocks(world, structureBoundingBox, 5, 4, 10, 6, 4, 13, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$DoubleYZRoom6.fillWithBlocks(world, a3, 6, 1, 10, 6, 3, 10, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$DoubleYZRoom6.fillWithBlocks(a, a3, 6, 1, 13, 6, 3, 13, field_175824_d, field_175824_d, false);
        }
        return true;
    }

    public StructureOceanMonumentPieces$DoubleYZRoom() {
        StructureOceanMonumentPieces$DoubleYZRoom a;
    }
}

