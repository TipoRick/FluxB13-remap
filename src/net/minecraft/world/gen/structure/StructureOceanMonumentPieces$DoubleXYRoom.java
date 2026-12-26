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

public class StructureOceanMonumentPieces$DoubleXYRoom
extends StructureOceanMonumentPieces$Piece {
    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureOceanMonumentPieces$DoubleXYRoom a5;
        StructureOceanMonumentPieces$DoubleXYRoom structureOceanMonumentPieces$DoubleXYRoom = a5;
        StructureOceanMonumentPieces$RoomDefinition a6 = structureOceanMonumentPieces$DoubleXYRoom.field_175830_k.field_175965_b[EnumFacing.EAST.getFrontOffsetY()];
        StructureOceanMonumentPieces$RoomDefinition a7 = structureOceanMonumentPieces$DoubleXYRoom.field_175830_k;
        StructureOceanMonumentPieces$RoomDefinition a8 = a7.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()];
        StructureOceanMonumentPieces$RoomDefinition a9 = a6.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()];
        if (structureOceanMonumentPieces$DoubleXYRoom.field_175830_k.field_175967_a / 25 > 0) {
            StructureOceanMonumentPieces$DoubleXYRoom structureOceanMonumentPieces$DoubleXYRoom2 = a5;
            structureOceanMonumentPieces$DoubleXYRoom2.func_175821_a(a, a3, 8, 0, a6.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
            structureOceanMonumentPieces$DoubleXYRoom2.func_175821_a(a, a3, 0, 0, a7.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
        }
        if (a8.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a5.func_175819_a(a, a3, 1, 8, 1, 7, 8, 6, field_175825_e);
        }
        if (a9.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a5.func_175819_a(a, a3, 8, 8, 1, 14, 8, 6, field_175825_e);
        }
        int n = a4 = 1;
        while (true) {
            IBlockState a10;
            block20: {
                block19: {
                    if (n > 7) break;
                    a10 = field_175824_d;
                    if (a4 == 2) break block19;
                    if (a4 != 6) break block20;
                }
                a10 = field_175825_e;
            }
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            int n2 = a4;
            IBlockState iBlockState = a10;
            a5.fillWithBlocks(a, a3, 0, n2, 0, 0, n2, 7, iBlockState, iBlockState, false);
            int n3 = a4;
            IBlockState iBlockState2 = a10;
            a5.fillWithBlocks(a, structureBoundingBox, 15, n3, 0, 15, n3, 7, iBlockState2, iBlockState2, false);
            int n4 = a4;
            IBlockState iBlockState3 = a10;
            a5.fillWithBlocks(world, structureBoundingBox, 1, n4, 0, 15, n4, 0, iBlockState3, iBlockState3, false);
            int n5 = a4++;
            IBlockState iBlockState4 = a10;
            a5.fillWithBlocks(world, a3, 1, n5, 7, 14, n5, 7, iBlockState4, iBlockState4, false);
            n = a4;
        }
        StructureOceanMonumentPieces$DoubleXYRoom structureOceanMonumentPieces$DoubleXYRoom3 = a5;
        World world = a;
        StructureOceanMonumentPieces$DoubleXYRoom structureOceanMonumentPieces$DoubleXYRoom4 = a5;
        World world2 = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureOceanMonumentPieces$DoubleXYRoom structureOceanMonumentPieces$DoubleXYRoom5 = a5;
        World world3 = a;
        StructureOceanMonumentPieces$DoubleXYRoom structureOceanMonumentPieces$DoubleXYRoom6 = a5;
        World world4 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureOceanMonumentPieces$DoubleXYRoom structureOceanMonumentPieces$DoubleXYRoom7 = a5;
        World world5 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        StructureOceanMonumentPieces$DoubleXYRoom structureOceanMonumentPieces$DoubleXYRoom8 = a5;
        World world6 = a;
        StructureBoundingBox structureBoundingBox4 = a3;
        StructureOceanMonumentPieces$DoubleXYRoom structureOceanMonumentPieces$DoubleXYRoom9 = a5;
        structureOceanMonumentPieces$DoubleXYRoom9.fillWithBlocks(a, a3, 2, 1, 3, 2, 7, 4, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXYRoom9.fillWithBlocks(a, a3, 3, 1, 2, 4, 7, 2, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox4, 3, 1, 5, 4, 7, 5, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world6, structureBoundingBox4, 13, 1, 3, 13, 7, 4, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXYRoom8.fillWithBlocks(world6, a3, 11, 1, 2, 12, 7, 2, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXYRoom8.fillWithBlocks(a, a3, 11, 1, 5, 12, 7, 5, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox3, 5, 1, 3, 5, 3, 4, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world5, structureBoundingBox3, 10, 1, 3, 10, 3, 4, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXYRoom7.fillWithBlocks(world5, a3, 5, 7, 2, 10, 7, 5, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXYRoom7.fillWithBlocks(a, a3, 5, 5, 2, 5, 7, 2, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox2, 10, 5, 2, 10, 7, 2, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world4, structureBoundingBox2, 5, 5, 5, 5, 7, 5, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXYRoom6.fillWithBlocks(world4, a3, 10, 5, 5, 10, 7, 5, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXYRoom6.replaceAirAndLiquidDownwards(a, field_175824_d, 6, 6, 2, a3);
        a5.replaceAirAndLiquidDownwards(world3, field_175824_d, 9, 6, 2, a3);
        structureOceanMonumentPieces$DoubleXYRoom5.replaceAirAndLiquidDownwards(world3, field_175824_d, 6, 6, 5, a3);
        structureOceanMonumentPieces$DoubleXYRoom5.replaceAirAndLiquidDownwards(a, field_175824_d, 9, 6, 5, a3);
        a5.fillWithBlocks(a, structureBoundingBox, 5, 4, 3, 6, 4, 4, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world2, structureBoundingBox, 9, 4, 3, 10, 4, 4, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$DoubleXYRoom4.replaceAirAndLiquidDownwards(world2, field_175826_b, 5, 4, 2, a3);
        structureOceanMonumentPieces$DoubleXYRoom4.replaceAirAndLiquidDownwards(a, field_175826_b, 5, 4, 5, a3);
        structureOceanMonumentPieces$DoubleXYRoom3.replaceAirAndLiquidDownwards(world, field_175826_b, 10, 4, 2, a3);
        structureOceanMonumentPieces$DoubleXYRoom3.replaceAirAndLiquidDownwards(world, field_175826_b, 10, 4, 5, a3);
        if (a7.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 3, 1, 0, 4, 2, 0, false);
        }
        if (a7.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 3, 1, 7, 4, 2, 7, false);
        }
        if (a7.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 0, 1, 3, 0, 2, 4, false);
        }
        if (a6.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 11, 1, 0, 12, 2, 0, false);
        }
        if (a6.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 11, 1, 7, 12, 2, 7, false);
        }
        if (a6.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 15, 1, 3, 15, 2, 4, false);
        }
        if (a8.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 3, 5, 0, 4, 6, 0, false);
        }
        if (a8.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 3, 5, 7, 4, 6, 7, false);
        }
        if (a8.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 0, 5, 3, 0, 6, 4, false);
        }
        if (a9.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 11, 5, 0, 12, 6, 0, false);
        }
        if (a9.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 11, 5, 7, 12, 6, 7, false);
        }
        if (a9.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 15, 5, 3, 15, 6, 4, false);
        }
        return true;
    }

    public StructureOceanMonumentPieces$DoubleXYRoom() {
        StructureOceanMonumentPieces$DoubleXYRoom a;
    }

    public StructureOceanMonumentPieces$DoubleXYRoom(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        super(1, a, a2, 2, 2, 1);
        StructureOceanMonumentPieces$DoubleXYRoom a4;
    }
}

