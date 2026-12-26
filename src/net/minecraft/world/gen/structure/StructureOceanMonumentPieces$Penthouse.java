/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;

public class StructureOceanMonumentPieces$Penthouse
extends StructureOceanMonumentPieces$Piece {
    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBoundingBox) {
        int a;
        int a2;
        void a3;
        void a4;
        StructureOceanMonumentPieces$Penthouse a5;
        StructureOceanMonumentPieces$Penthouse structureOceanMonumentPieces$Penthouse = a5;
        void v1 = a4;
        void v2 = a3;
        StructureOceanMonumentPieces$Penthouse structureOceanMonumentPieces$Penthouse2 = a5;
        void v4 = a4;
        void v5 = a3;
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 2, -1, 2, 11, -1, 11, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v5, 0, -1, 0, 1, -1, 11, field_175825_e, field_175825_e, false);
        a5.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 12, -1, 0, 13, -1, 11, field_175825_e, field_175825_e, false);
        structureOceanMonumentPieces$Penthouse2.fillWithBlocks((World)v4, (StructureBoundingBox)a3, 2, -1, 0, 11, -1, 1, field_175825_e, field_175825_e, false);
        structureOceanMonumentPieces$Penthouse2.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 2, -1, 12, 11, -1, 13, field_175825_e, field_175825_e, false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v2, 0, 0, 0, 0, 0, 13, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 13, 0, 0, 13, 0, 13, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$Penthouse.fillWithBlocks((World)v1, (StructureBoundingBox)a3, 1, 0, 0, 12, 0, 0, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$Penthouse.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 1, 0, 13, 12, 0, 13, field_175824_d, field_175824_d, false);
        int n = a2 = 2;
        while (true) {
            if (n > 11) break;
            StructureOceanMonumentPieces$Penthouse structureOceanMonumentPieces$Penthouse3 = a5;
            void v8 = a4;
            a5.replaceAirAndLiquidDownwards((World)v8, field_175826_b, 0, 0, a2, (StructureBoundingBox)a3);
            structureOceanMonumentPieces$Penthouse3.replaceAirAndLiquidDownwards((World)v8, field_175826_b, 13, 0, a2, (StructureBoundingBox)a3);
            int n2 = a2;
            structureOceanMonumentPieces$Penthouse3.replaceAirAndLiquidDownwards((World)a4, field_175826_b, n2, 0, 0, (StructureBoundingBox)a3);
            n = a2 += 3;
        }
        void v10 = a4;
        void v11 = a3;
        StructureOceanMonumentPieces$Penthouse structureOceanMonumentPieces$Penthouse4 = a5;
        void v13 = a4;
        StructureOceanMonumentPieces$Penthouse structureOceanMonumentPieces$Penthouse5 = a5;
        void v15 = a4;
        void v16 = a3;
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v16, 2, 0, 3, 4, 0, 9, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks((World)v15, (StructureBoundingBox)v16, 9, 0, 3, 11, 0, 9, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$Penthouse5.fillWithBlocks((World)v15, (StructureBoundingBox)a3, 4, 0, 9, 9, 0, 11, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$Penthouse5.replaceAirAndLiquidDownwards((World)a4, field_175824_d, 5, 0, 8, (StructureBoundingBox)a3);
        a5.replaceAirAndLiquidDownwards((World)v13, field_175824_d, 8, 0, 8, (StructureBoundingBox)a3);
        structureOceanMonumentPieces$Penthouse4.replaceAirAndLiquidDownwards((World)v13, field_175824_d, 10, 0, 10, (StructureBoundingBox)a3);
        structureOceanMonumentPieces$Penthouse4.replaceAirAndLiquidDownwards((World)a4, field_175824_d, 3, 0, 10, (StructureBoundingBox)a3);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v11, 3, 0, 3, 3, 0, 7, field_175827_c, field_175827_c, false);
        a5.fillWithBlocks((World)v10, (StructureBoundingBox)v11, 10, 0, 3, 10, 0, 7, field_175827_c, field_175827_c, false);
        a5.fillWithBlocks((World)v10, (StructureBoundingBox)a3, 6, 0, 10, 7, 0, 10, field_175827_c, field_175827_c, false);
        a2 = 3;
        int n3 = a = 0;
        while (true) {
            int a6;
            if (n3 >= 2) break;
            int n4 = a6 = 2;
            while (true) {
                if (n4 > 8) break;
                int n5 = a2;
                a5.fillWithBlocks((World)a4, (StructureBoundingBox)a3, n5, 0, a6 += 3, n5, 2, a6, field_175824_d, field_175824_d, false);
                n4 = a6;
            }
            a2 = 10;
            n3 = ++a;
        }
        void v20 = a4;
        void v21 = a3;
        StructureOceanMonumentPieces$Penthouse structureOceanMonumentPieces$Penthouse6 = a5;
        structureOceanMonumentPieces$Penthouse6.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 5, 0, 10, 5, 2, 10, field_175824_d, field_175824_d, false);
        structureOceanMonumentPieces$Penthouse6.fillWithBlocks((World)a4, (StructureBoundingBox)a3, 8, 0, 10, 8, 2, 10, field_175824_d, field_175824_d, false);
        a5.fillWithBlocks((World)a4, (StructureBoundingBox)v21, 6, -1, 7, 7, -1, 8, field_175827_c, field_175827_c, false);
        a5.func_181655_a((World)v20, (StructureBoundingBox)v21, 6, -1, 3, 7, -1, 4, false);
        a5.func_175817_a((World)v20, (StructureBoundingBox)a3, 6, 1, 6);
        return true;
    }

    public StructureOceanMonumentPieces$Penthouse() {
        StructureOceanMonumentPieces$Penthouse a;
    }

    public StructureOceanMonumentPieces$Penthouse(EnumFacing a, StructureBoundingBox a2) {
        super(a, a2);
        StructureOceanMonumentPieces$Penthouse a3;
    }
}

