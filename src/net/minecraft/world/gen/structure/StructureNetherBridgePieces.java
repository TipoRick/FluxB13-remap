/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Corridor;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Corridor2;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Corridor3;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Corridor4;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Corridor5;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Crossing;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Crossing2;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Crossing3;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$End;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Entrance;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$NetherStalkRoom;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Piece;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$PieceWeight;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Stairs;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Start;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Straight;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Throne;

public class StructureNetherBridgePieces {
    private static final StructureNetherBridgePieces$PieceWeight[] primaryComponents;
    private static final StructureNetherBridgePieces$PieceWeight[] secondaryComponents;

    public void registerNetherFortressPieces() {
        StructureNetherBridgePieces a;
        a();
    }

    public static StructureNetherBridgePieces$PieceWeight[] access$100() {
        return primaryComponents;
    }

    public static StructureNetherBridgePieces$PieceWeight[] access$200() {
        return secondaryComponents;
    }

    public static StructureNetherBridgePieces$Piece func_175887_b(StructureNetherBridgePieces$PieceWeight a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        return StructureNetherBridgePieces.access$000(a, a2, a3, a4, a5, a6, a7, a8);
    }

    private static StructureNetherBridgePieces$Piece access$000(StructureNetherBridgePieces$PieceWeight a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        Class a9 = a.weightClass;
        StructureNetherBridgePieces$Piece a10 = null;
        if (a9 == StructureNetherBridgePieces$Straight.class) {
            a10 = StructureNetherBridgePieces$Straight.func_175882_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Crossing3.class) {
            a10 = StructureNetherBridgePieces$Crossing3.func_175885_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Crossing.class) {
            a10 = StructureNetherBridgePieces$Crossing.func_175873_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Stairs.class) {
            a10 = StructureNetherBridgePieces$Stairs.func_175872_a(a2, a3, a4, a5, a6, a8, a7);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Throne.class) {
            a10 = StructureNetherBridgePieces$Throne.func_175874_a(a2, a3, a4, a5, a6, a8, a7);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Entrance.class) {
            a10 = StructureNetherBridgePieces$Entrance.func_175881_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Corridor5.class) {
            a10 = StructureNetherBridgePieces$Corridor5.func_175877_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Corridor2.class) {
            a10 = StructureNetherBridgePieces$Corridor2.func_175876_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Corridor.class) {
            a10 = StructureNetherBridgePieces$Corridor.func_175879_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Corridor3.class) {
            a10 = StructureNetherBridgePieces$Corridor3.func_175883_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Corridor4.class) {
            a10 = StructureNetherBridgePieces$Corridor4.func_175880_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$Crossing2.class) {
            a10 = StructureNetherBridgePieces$Crossing2.func_175878_a(a2, a3, a4, a5, a6, a7, a8);
            return a10;
        }
        if (a9 == StructureNetherBridgePieces$NetherStalkRoom.class) {
            a10 = StructureNetherBridgePieces$NetherStalkRoom.func_175875_a(a2, a3, a4, a5, a6, a7, a8);
        }
        return a10;
    }

    static {
        StructureNetherBridgePieces$PieceWeight[] structureNetherBridgePieces$PieceWeightArray = new StructureNetherBridgePieces$PieceWeight[6];
        structureNetherBridgePieces$PieceWeightArray[0] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Straight.class, 30, 0, true);
        structureNetherBridgePieces$PieceWeightArray[1] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Crossing3.class, 10, 4);
        structureNetherBridgePieces$PieceWeightArray[2] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Crossing.class, 10, 4);
        structureNetherBridgePieces$PieceWeightArray[3] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Stairs.class, 10, 3);
        structureNetherBridgePieces$PieceWeightArray[4] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Throne.class, 5, 2);
        structureNetherBridgePieces$PieceWeightArray[5] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Entrance.class, 5, 1);
        secondaryComponents = structureNetherBridgePieces$PieceWeightArray;
        StructureNetherBridgePieces$PieceWeight[] structureNetherBridgePieces$PieceWeightArray2 = new StructureNetherBridgePieces$PieceWeight[7];
        structureNetherBridgePieces$PieceWeightArray2[0] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Corridor5.class, 25, 0, true);
        structureNetherBridgePieces$PieceWeightArray2[1] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Crossing2.class, 15, 5);
        structureNetherBridgePieces$PieceWeightArray2[2] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Corridor2.class, 5, 10);
        structureNetherBridgePieces$PieceWeightArray2[3] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Corridor.class, 5, 10);
        structureNetherBridgePieces$PieceWeightArray2[4] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Corridor3.class, 10, 3, true);
        structureNetherBridgePieces$PieceWeightArray2[5] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$Corridor4.class, 7, 2);
        structureNetherBridgePieces$PieceWeightArray2[6] = new StructureNetherBridgePieces$PieceWeight(StructureNetherBridgePieces$NetherStalkRoom.class, 5, 2);
        primaryComponents = structureNetherBridgePieces$PieceWeightArray2;
    }

    public static void method1804() {
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Crossing3.class, "NeBCr");
        MapGenStructureIO.registerStructure(End.class, "NeBEF");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Straight.class, "NeBS");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Corridor3.class, "NeCCS");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Corridor4.class, "NeCTB");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Entrance.class, "NeCE");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Crossing2.class, "NeSCSC");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Corridor.class, "NeSCLT");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Corridor5.class, "NeSC");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Corridor2.class, "NeSCRT");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$NetherStalkRoom.class, "NeCSR");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Throne.class, "NeMT");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Crossing.class, "NeRC");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Stairs.class, "NeSR");
        MapGenStructureIO.registerStructure(StructureNetherBridgePieces$Start.class, "NeStart");
    }
}

