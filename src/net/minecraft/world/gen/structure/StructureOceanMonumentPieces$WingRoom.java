/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;

public class StructureOceanMonumentPieces$WingRoom
extends StructureOceanMonumentPieces$Piece {
    private int field_175834_o;

    public StructureOceanMonumentPieces$WingRoom() {
        StructureOceanMonumentPieces$WingRoom a;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        StructureOceanMonumentPieces$WingRoom a4;
        if (a4.field_175834_o == 0) {
            int a5;
            int n = a5 = 0;
            while (true) {
                if (n >= 4) break;
                int n2 = 10 - a5;
                int n3 = 3 - a5;
                int n4 = 20 - a5;
                int n5 = 12 + a5;
                int n6 = 3 - a5;
                a4.fillWithBlocks(a, a3, n2, n3, n4, n5, n6, 20, field_175824_d, field_175824_d, false);
                n = ++a5;
            }
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom = a4;
            World world2 = a;
            StructureBoundingBox structureBoundingBox2 = a3;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom2 = a4;
            World world3 = a;
            StructureBoundingBox structureBoundingBox3 = a3;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom3 = a4;
            structureOceanMonumentPieces$WingRoom3.fillWithBlocks(a, a3, 7, 0, 6, 15, 0, 16, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$WingRoom3.fillWithBlocks(a, a3, 6, 0, 6, 6, 3, 20, field_175824_d, field_175824_d, false);
            a4.fillWithBlocks(a, structureBoundingBox3, 16, 0, 6, 16, 3, 20, field_175824_d, field_175824_d, false);
            a4.fillWithBlocks(world3, structureBoundingBox3, 7, 1, 7, 7, 1, 20, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$WingRoom2.fillWithBlocks(world3, a3, 15, 1, 7, 15, 1, 20, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$WingRoom2.fillWithBlocks(a, a3, 7, 1, 6, 9, 3, 6, field_175824_d, field_175824_d, false);
            a4.fillWithBlocks(a, structureBoundingBox2, 13, 1, 6, 15, 3, 6, field_175824_d, field_175824_d, false);
            a4.fillWithBlocks(world2, structureBoundingBox2, 8, 1, 7, 9, 1, 7, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$WingRoom.fillWithBlocks(world2, a3, 13, 1, 7, 14, 1, 7, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$WingRoom.fillWithBlocks(a, a3, 9, 0, 5, 13, 0, 5, field_175824_d, field_175824_d, false);
            a4.fillWithBlocks(a, structureBoundingBox, 10, 0, 7, 12, 0, 7, field_175827_c, field_175827_c, false);
            a4.fillWithBlocks(world, structureBoundingBox, 8, 0, 10, 8, 0, 12, field_175827_c, field_175827_c, false);
            a4.fillWithBlocks(world, a3, 14, 0, 10, 14, 0, 12, field_175827_c, field_175827_c, false);
            int n7 = a5 = 18;
            while (true) {
                if (n7 < 7) break;
                StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom4 = a4;
                structureOceanMonumentPieces$WingRoom4.replaceAirAndLiquidDownwards(a, field_175826_b, 6, 3, a5, a3);
                int n8 = a5;
                structureOceanMonumentPieces$WingRoom4.replaceAirAndLiquidDownwards(a, field_175826_b, 16, 3, n8, a3);
                n7 = a5 -= 3;
            }
            World world4 = a;
            StructureBoundingBox structureBoundingBox4 = a3;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom5 = a4;
            World world5 = a;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom6 = a4;
            World world6 = a;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom7 = a4;
            World world7 = a;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom8 = a4;
            World world8 = a;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom9 = a4;
            World world9 = a;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom10 = a4;
            World world10 = a;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom11 = a4;
            structureOceanMonumentPieces$WingRoom11.replaceAirAndLiquidDownwards(a, field_175826_b, 10, 0, 10, a3);
            structureOceanMonumentPieces$WingRoom11.replaceAirAndLiquidDownwards(a, field_175826_b, 12, 0, 10, a3);
            a4.replaceAirAndLiquidDownwards(world10, field_175826_b, 10, 0, 12, a3);
            structureOceanMonumentPieces$WingRoom10.replaceAirAndLiquidDownwards(world10, field_175826_b, 12, 0, 12, a3);
            structureOceanMonumentPieces$WingRoom10.replaceAirAndLiquidDownwards(a, field_175826_b, 8, 3, 6, a3);
            a4.replaceAirAndLiquidDownwards(world9, field_175826_b, 14, 3, 6, a3);
            structureOceanMonumentPieces$WingRoom9.replaceAirAndLiquidDownwards(world9, field_175824_d, 4, 2, 4, a3);
            structureOceanMonumentPieces$WingRoom9.replaceAirAndLiquidDownwards(a, field_175826_b, 4, 1, 4, a3);
            a4.replaceAirAndLiquidDownwards(world8, field_175824_d, 4, 0, 4, a3);
            structureOceanMonumentPieces$WingRoom8.replaceAirAndLiquidDownwards(world8, field_175824_d, 18, 2, 4, a3);
            structureOceanMonumentPieces$WingRoom8.replaceAirAndLiquidDownwards(a, field_175826_b, 18, 1, 4, a3);
            a4.replaceAirAndLiquidDownwards(world7, field_175824_d, 18, 0, 4, a3);
            structureOceanMonumentPieces$WingRoom7.replaceAirAndLiquidDownwards(world7, field_175824_d, 4, 2, 18, a3);
            structureOceanMonumentPieces$WingRoom7.replaceAirAndLiquidDownwards(a, field_175826_b, 4, 1, 18, a3);
            a4.replaceAirAndLiquidDownwards(world6, field_175824_d, 4, 0, 18, a3);
            structureOceanMonumentPieces$WingRoom6.replaceAirAndLiquidDownwards(world6, field_175824_d, 18, 2, 18, a3);
            structureOceanMonumentPieces$WingRoom6.replaceAirAndLiquidDownwards(a, field_175826_b, 18, 1, 18, a3);
            a4.replaceAirAndLiquidDownwards(world5, field_175824_d, 18, 0, 18, a3);
            structureOceanMonumentPieces$WingRoom5.replaceAirAndLiquidDownwards(world5, field_175824_d, 9, 7, 20, a3);
            structureOceanMonumentPieces$WingRoom5.replaceAirAndLiquidDownwards(a, field_175824_d, 13, 7, 20, a3);
            a4.fillWithBlocks(a, structureBoundingBox4, 6, 0, 21, 7, 4, 21, field_175824_d, field_175824_d, false);
            a4.fillWithBlocks(world4, structureBoundingBox4, 15, 0, 21, 16, 4, 21, field_175824_d, field_175824_d, false);
            a4.func_175817_a(world4, a3, 11, 2, 16);
        } else if (a4.field_175834_o == 1) {
            int a6;
            StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom = a4;
            World world = a;
            a4.fillWithBlocks(world, a3, 9, 3, 18, 13, 3, 20, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$WingRoom.fillWithBlocks(world, a3, 9, 0, 18, 9, 2, 18, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$WingRoom.fillWithBlocks(a, a3, 13, 0, 18, 13, 2, 18, field_175824_d, field_175824_d, false);
            int a7 = 9;
            int a8 = 20;
            int a9 = 5;
            int n = a6 = 0;
            while (true) {
                if (n >= 2) break;
                StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom12 = a4;
                World world11 = a;
                a4.replaceAirAndLiquidDownwards(world11, field_175824_d, a7, a9 + 1, a8, a3);
                structureOceanMonumentPieces$WingRoom12.replaceAirAndLiquidDownwards(world11, field_175826_b, a7, a9, a8, a3);
                structureOceanMonumentPieces$WingRoom12.replaceAirAndLiquidDownwards(a, field_175824_d, a7, a9 - 1, a8, a3);
                a7 = 13;
                n = ++a6;
            }
            a4.fillWithBlocks(a, a3, 7, 3, 7, 15, 3, 14, field_175824_d, field_175824_d, false);
            a7 = 10;
            int n9 = a6 = 0;
            while (true) {
                if (n9 >= 2) break;
                StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom13 = a4;
                World world12 = a;
                StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom14 = a4;
                World world13 = a;
                int n10 = a7;
                a4.fillWithBlocks(world13, a3, n10, 0, 10, n10, 6, 10, field_175824_d, field_175824_d, false);
                int n11 = a7;
                structureOceanMonumentPieces$WingRoom14.fillWithBlocks(world13, a3, n11, 0, 12, n11, 6, 12, field_175824_d, field_175824_d, false);
                structureOceanMonumentPieces$WingRoom14.replaceAirAndLiquidDownwards(a, field_175826_b, a7, 0, 10, a3);
                a4.replaceAirAndLiquidDownwards(world12, field_175826_b, a7, 0, 12, a3);
                structureOceanMonumentPieces$WingRoom13.replaceAirAndLiquidDownwards(world12, field_175826_b, a7, 4, 10, a3);
                structureOceanMonumentPieces$WingRoom13.replaceAirAndLiquidDownwards(a, field_175826_b, a7, 4, 12, a3);
                a7 = 12;
                n9 = ++a6;
            }
            a7 = 8;
            int n12 = a6 = 0;
            while (true) {
                if (n12 >= 2) break;
                StructureOceanMonumentPieces$WingRoom structureOceanMonumentPieces$WingRoom15 = a4;
                int n13 = a7;
                structureOceanMonumentPieces$WingRoom15.fillWithBlocks(a, a3, n13, 0, 7, n13, 2, 7, field_175824_d, field_175824_d, false);
                int n14 = a7;
                structureOceanMonumentPieces$WingRoom15.fillWithBlocks(a, a3, n14, 0, 14, n14, 2, 14, field_175824_d, field_175824_d, false);
                a7 = 14;
                n12 = ++a6;
            }
            World world14 = a;
            StructureBoundingBox structureBoundingBox = a3;
            a4.fillWithBlocks(a, structureBoundingBox, 8, 3, 8, 8, 3, 13, field_175827_c, field_175827_c, false);
            a4.fillWithBlocks(world14, structureBoundingBox, 14, 3, 8, 14, 3, 13, field_175827_c, field_175827_c, false);
            a4.func_175817_a(world14, a3, 11, 5, 13);
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public StructureOceanMonumentPieces$WingRoom(EnumFacing enumFacing, StructureBoundingBox structureBoundingBox, int n) {
        super((EnumFacing)a2, (StructureBoundingBox)a);
        void a;
        void a2;
        StructureOceanMonumentPieces$WingRoom a3;
        a3.field_175834_o = n & 1;
    }
}

