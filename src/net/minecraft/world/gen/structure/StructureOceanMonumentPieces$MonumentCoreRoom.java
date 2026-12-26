/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public class StructureOceanMonumentPieces$MonumentCoreRoom
extends StructureOceanMonumentPieces$Piece {
    public StructureOceanMonumentPieces$MonumentCoreRoom(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        super(1, a, a2, 2, 2, 2);
        StructureOceanMonumentPieces$MonumentCoreRoom a4;
    }

    public StructureOceanMonumentPieces$MonumentCoreRoom() {
        StructureOceanMonumentPieces$MonumentCoreRoom a;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureOceanMonumentPieces$MonumentCoreRoom a5;
        StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom = a5;
        StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom2 = a5;
        structureOceanMonumentPieces$MonumentCoreRoom2.func_175819_a(a, a3, 1, 8, 0, 14, 8, 14, field_175825_e);
        int a6 = 7;
        IBlockState a7 = field_175824_d;
        int n = a6;
        IBlockState iBlockState = a7;
        structureOceanMonumentPieces$MonumentCoreRoom.fillWithBlocks(a, a3, 0, n, 0, 0, n, 15, iBlockState, iBlockState, false);
        int n2 = a6;
        IBlockState iBlockState2 = a7;
        structureOceanMonumentPieces$MonumentCoreRoom2.fillWithBlocks(a, a3, 15, n2, 0, 15, n2, 15, iBlockState2, iBlockState2, false);
        int n3 = a6;
        IBlockState iBlockState3 = a7;
        structureOceanMonumentPieces$MonumentCoreRoom.fillWithBlocks(a, a3, 1, n3, 0, 15, n3, 0, iBlockState3, iBlockState3, false);
        int n4 = a6;
        IBlockState iBlockState4 = a7;
        structureOceanMonumentPieces$MonumentCoreRoom.fillWithBlocks(a, a3, 1, n4, 15, 14, n4, 15, iBlockState4, iBlockState4, false);
        int n5 = a6 = 1;
        while (true) {
            block7: {
                block6: {
                    if (n5 > 6) break;
                    a7 = field_175824_d;
                    if (a6 == 2) break block6;
                    if (a6 != 6) break block7;
                }
                a7 = field_175825_e;
            }
            int n6 = a4 = 0;
            while (true) {
                if (n6 > 15) break;
                StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom3 = a5;
                World world = a;
                int n7 = a4;
                IBlockState iBlockState5 = a7;
                a5.fillWithBlocks(world, a3, n7, a6, 0, n7, a6, 1, iBlockState5, iBlockState5, false);
                int n8 = a4;
                IBlockState iBlockState6 = a7;
                structureOceanMonumentPieces$MonumentCoreRoom3.fillWithBlocks(world, a3, n8, a6, 6, n8, a6, 9, iBlockState6, iBlockState6, false);
                int n9 = a4;
                IBlockState iBlockState7 = a7;
                structureOceanMonumentPieces$MonumentCoreRoom3.fillWithBlocks(a, a3, n9, a6, 14, n9, a6, 15, iBlockState7, iBlockState7, false);
                n6 = a4 += 15;
            }
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            int n10 = a6;
            IBlockState iBlockState8 = a7;
            a5.fillWithBlocks(a, a3, 1, n10, 0, 1, n10, 0, iBlockState8, iBlockState8, false);
            int n11 = a6;
            IBlockState iBlockState9 = a7;
            a5.fillWithBlocks(a, structureBoundingBox, 6, n11, 0, 9, n11, 0, iBlockState9, iBlockState9, false);
            int n12 = a6;
            IBlockState iBlockState10 = a7;
            a5.fillWithBlocks(world, structureBoundingBox, 14, n12, 0, 14, n12, 0, iBlockState10, iBlockState10, false);
            int n13 = a6++;
            IBlockState iBlockState11 = a7;
            a5.fillWithBlocks(world, a3, 1, n13, 15, 14, n13, 15, iBlockState11, iBlockState11, false);
            n5 = a6;
        }
        World world = a;
        a5.fillWithBlocks(world, a3, 6, 3, 6, 9, 6, 9, field_175827_c, field_175827_c, false);
        a5.fillWithBlocks(world, a3, 7, 4, 7, 8, 5, 8, Blocks.brick_block.getDefaultState(), Blocks.brick_block.getDefaultState(), false);
        int n14 = a6 = 3;
        while (true) {
            if (n14 > 6) break;
            int n15 = a4 = 6;
            while (true) {
                if (n15 > 9) break;
                StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom4 = a5;
                structureOceanMonumentPieces$MonumentCoreRoom4.replaceAirAndLiquidDownwards(a, field_175826_b, a4, a6, 6, a3);
                int n16 = a4;
                structureOceanMonumentPieces$MonumentCoreRoom4.replaceAirAndLiquidDownwards(a, field_175826_b, n16, a6, 9, a3);
                n15 = a4 += 3;
            }
            n14 = a6 += 3;
        }
        World world2 = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom5 = a5;
        World world3 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom6 = a5;
        World world4 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom7 = a5;
        World world5 = a;
        StructureBoundingBox structureBoundingBox4 = a3;
        StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom8 = a5;
        World world6 = a;
        StructureBoundingBox structureBoundingBox5 = a3;
        StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom9 = a5;
        World world7 = a;
        StructureBoundingBox structureBoundingBox6 = a3;
        a5.fillWithBlocks(a, structureBoundingBox6, 5, 1, 6, 5, 2, 6, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world7, structureBoundingBox6, 5, 1, 9, 5, 2, 9, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom9.fillWithBlocks(world7, a3, 10, 1, 6, 10, 2, 6, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom9.fillWithBlocks(a, a3, 10, 1, 9, 10, 2, 9, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox5, 6, 1, 5, 6, 2, 5, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world6, structureBoundingBox5, 9, 1, 5, 9, 2, 5, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom8.fillWithBlocks(world6, a3, 6, 1, 10, 6, 2, 10, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom8.fillWithBlocks(a, a3, 9, 1, 10, 9, 2, 10, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox4, 5, 2, 5, 5, 6, 5, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world5, structureBoundingBox4, 5, 2, 10, 5, 6, 10, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom7.fillWithBlocks(world5, a3, 10, 2, 5, 10, 6, 5, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom7.fillWithBlocks(a, a3, 10, 2, 10, 10, 6, 10, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox3, 5, 7, 1, 5, 7, 6, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world4, structureBoundingBox3, 10, 7, 1, 10, 7, 6, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom6.fillWithBlocks(world4, a3, 5, 7, 9, 5, 7, 14, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom6.fillWithBlocks(a, a3, 10, 7, 9, 10, 7, 14, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox2, 1, 7, 5, 6, 7, 5, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world3, structureBoundingBox2, 1, 7, 10, 6, 7, 10, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom5.fillWithBlocks(world3, a3, 9, 7, 5, 14, 7, 5, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom5.fillWithBlocks(a, a3, 9, 7, 10, 14, 7, 10, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox, 2, 1, 2, 2, 1, 3, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world2, structureBoundingBox, 3, 1, 2, 3, 1, 2, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world2, a3, 13, 1, 2, 13, 1, 3, field_175824_d, field_175824_d, false);
        StructureOceanMonumentPieces$MonumentCoreRoom structureOceanMonumentPieces$MonumentCoreRoom10 = a5;
        World world8 = a;
        StructureBoundingBox structureBoundingBox7 = a3;
        a5.fillWithBlocks(a, a3, 12, 1, 2, 12, 1, 2, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(a, structureBoundingBox7, 2, 1, 12, 2, 1, 13, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks(world8, structureBoundingBox7, 3, 1, 13, 3, 1, 13, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom10.fillWithBlocks(world8, a3, 13, 1, 12, 13, 1, 13, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$MonumentCoreRoom10.fillWithBlocks(a, a3, 12, 1, 13, 12, 1, 13, field_175824_d, field_175824_d, false);
        return true;
    }
}

