/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStrongholdPieces;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs2;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold$Door;

public class StructureStrongholdPieces$StairsStraight
extends StructureStrongholdPieces$Stronghold {
    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureStrongholdPieces$StairsStraight a5;
        if (a5.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        StructureStrongholdPieces$StairsStraight structureStrongholdPieces$StairsStraight = a5;
        World world = a;
        a5.fillWithRandomizedBlocks(world, a3, 0, 0, 0, 4, 10, 7, true, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$StairsStraight.placeDoor(world, a2, a3, a5.field_143013_d, 1, 7, 0);
        structureStrongholdPieces$StairsStraight.placeDoor(a, a2, a3, StructureStrongholdPieces$Stronghold$Door.GRATES, 1, 1, 7);
        int a6 = a5.getMetadataWithOffset(Blocks.end_stone, 2);
        int n = a4 = 0;
        while (true) {
            if (n >= 6) break;
            StructureStrongholdPieces$StairsStraight structureStrongholdPieces$StairsStraight2 = a5;
            World world2 = a;
            a5.replaceAirAndLiquidDownwards(world2, Blocks.end_stone.getStateById(a6), 1, 6 - a4, 1 + a4, a3);
            structureStrongholdPieces$StairsStraight2.replaceAirAndLiquidDownwards(world2, Blocks.end_stone.getStateById(a6), 2, 6 - a4, 1 + a4, a3);
            structureStrongholdPieces$StairsStraight2.replaceAirAndLiquidDownwards(a, Blocks.end_stone.getStateById(a6), 3, 6 - a4, 1 + a4, a3);
            if (a4 < 5) {
                StructureStrongholdPieces$StairsStraight structureStrongholdPieces$StairsStraight3 = a5;
                World world3 = a;
                a5.replaceAirAndLiquidDownwards(world3, Blocks.lit_redstone_lamp.getDefaultState(), 1, 5 - a4, 1 + a4, a3);
                structureStrongholdPieces$StairsStraight3.replaceAirAndLiquidDownwards(world3, Blocks.lit_redstone_lamp.getDefaultState(), 2, 5 - a4, 1 + a4, a3);
                structureStrongholdPieces$StairsStraight3.replaceAirAndLiquidDownwards(a, Blocks.lit_redstone_lamp.getDefaultState(), 3, 5 - a4, 1 + a4, a3);
            }
            n = ++a4;
        }
        return true;
    }

    public static StructureStrongholdPieces$StairsStraight func_175861_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -7, 0, 5, 11, 8, a6);
        if (StructureStrongholdPieces$StairsStraight.canStrongholdGoDeeper(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureStrongholdPieces$StairsStraight(a7, a2, a8, a6);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public StructureStrongholdPieces$StairsStraight(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        super((int)a3);
        void a;
        void a2;
        void a3;
        StructureStrongholdPieces$StairsStraight a4;
        a4.coordBaseMode = a2;
        a4.field_143013_d = a4.getRandomDoor((Random)a);
        a4.boundingBox = structureBoundingBox;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureStrongholdPieces$StairsStraight a4;
        a4.getNextComponentNormal((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 1);
    }

    public StructureStrongholdPieces$StairsStraight() {
        StructureStrongholdPieces$StairsStraight a;
    }
}

