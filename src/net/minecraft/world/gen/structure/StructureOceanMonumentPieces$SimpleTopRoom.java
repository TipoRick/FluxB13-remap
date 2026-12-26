/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public class StructureOceanMonumentPieces$SimpleTopRoom
extends StructureOceanMonumentPieces$Piece {
    public StructureOceanMonumentPieces$SimpleTopRoom(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        super(1, a, a2, 1, 1, 1);
        StructureOceanMonumentPieces$SimpleTopRoom a4;
    }

    public StructureOceanMonumentPieces$SimpleTopRoom() {
        StructureOceanMonumentPieces$SimpleTopRoom a;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureOceanMonumentPieces$SimpleTopRoom a5;
        if (a5.field_175830_k.field_175967_a / 25 > 0) {
            a5.func_175821_a(a, a3, 0, 0, a5.field_175830_k.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
        }
        if (a5.field_175830_k.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
            a5.func_175819_a(a, a3, 1, 4, 1, 6, 4, 6, field_175825_e);
        }
        int n = a4 = 1;
        while (true) {
            int a6;
            if (n > 6) break;
            int n2 = a6 = 1;
            while (true) {
                if (n2 > 6) break;
                if (a2.nextInt(3) != 0) {
                    int a7 = 2 + (a2.nextInt(4) == 0 ? 0 : 1);
                    int n3 = a4;
                    a5.fillWithBlocks(a, a3, n3, a7, a6, n3, 3, a6, Blocks.red_mushroom_block.getStateById(1), Blocks.red_mushroom_block.getStateById(1), false);
                }
                n2 = ++a6;
            }
            n = ++a4;
        }
        StructureOceanMonumentPieces$SimpleTopRoom structureOceanMonumentPieces$SimpleTopRoom = a5;
        World world = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureOceanMonumentPieces$SimpleTopRoom structureOceanMonumentPieces$SimpleTopRoom2 = a5;
        World world2 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureOceanMonumentPieces$SimpleTopRoom structureOceanMonumentPieces$SimpleTopRoom3 = a5;
        World world3 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        StructureOceanMonumentPieces$SimpleTopRoom structureOceanMonumentPieces$SimpleTopRoom4 = a5;
        World world4 = a;
        StructureBoundingBox structureBoundingBox4 = a3;
        a5.fillWithBlocks(a, structureBoundingBox4, 0, 1, 0, 0, 1, 7, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world4, structureBoundingBox4, 7, 1, 0, 7, 1, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$SimpleTopRoom4.fillWithBlocks(world4, a3, 1, 1, 0, 6, 1, 0, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$SimpleTopRoom4.fillWithBlocks(a, a3, 1, 1, 7, 6, 1, 7, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox3, 0, 2, 0, 0, 2, 7, field_175827_c, field_175827_c, false);
        a5.fillWithBlocks(world3, structureBoundingBox3, 7, 2, 0, 7, 2, 7, field_175827_c, field_175827_c, false);
        structureOceanMonumentPieces$SimpleTopRoom3.fillWithBlocks(world3, a3, 1, 2, 0, 6, 2, 0, field_175827_c, field_175827_c, false);
        structureOceanMonumentPieces$SimpleTopRoom3.fillWithBlocks(a, a3, 1, 2, 7, 6, 2, 7, field_175827_c, field_175827_c, false);
        a5.fillWithBlocks(a, structureBoundingBox2, 0, 3, 0, 0, 3, 7, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world2, structureBoundingBox2, 7, 3, 0, 7, 3, 7, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$SimpleTopRoom2.fillWithBlocks(world2, a3, 1, 3, 0, 6, 3, 0, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$SimpleTopRoom2.fillWithBlocks(a, a3, 1, 3, 7, 6, 3, 7, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox, 0, 1, 3, 0, 2, 4, field_175827_c, field_175827_c, false);
        a5.fillWithBlocks(world, structureBoundingBox, 7, 1, 3, 7, 2, 4, field_175827_c, field_175827_c, false);
        structureOceanMonumentPieces$SimpleTopRoom.fillWithBlocks(world, a3, 3, 1, 0, 4, 2, 0, field_175827_c, field_175827_c, false);
        structureOceanMonumentPieces$SimpleTopRoom.fillWithBlocks(a, a3, 3, 1, 7, 4, 2, 7, field_175827_c, field_175827_c, false);
        if (a5.field_175830_k.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
            a5.func_181655_a(a, a3, 3, 1, 0, 4, 2, 0, false);
        }
        return true;
    }
}

