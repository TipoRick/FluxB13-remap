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

public class StructureStrongholdPieces$Prison
extends StructureStrongholdPieces$Stronghold {
    public StructureStrongholdPieces$Prison() {
        StructureStrongholdPieces$Prison a;
    }

    public static StructureStrongholdPieces$Prison func_175860_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -1, 0, 9, 5, 11, a6);
        if (StructureStrongholdPieces$Prison.canStrongholdGoDeeper(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureStrongholdPieces$Prison(a7, a2, a8, a6);
        }
        return null;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureStrongholdPieces$Prison a4;
        a4.getNextComponentNormal((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 1);
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        StructureStrongholdPieces$Prison a4;
        if (a4.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        StructureStrongholdPieces$Prison structureStrongholdPieces$Prison = a4;
        World world = a;
        World world2 = a;
        StructureStrongholdPieces$Prison structureStrongholdPieces$Prison2 = a4;
        World world3 = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureStrongholdPieces$Prison structureStrongholdPieces$Prison3 = a4;
        World world4 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureStrongholdPieces$Prison structureStrongholdPieces$Prison4 = a4;
        World world5 = a;
        a4.fillWithRandomizedBlocks(world5, a3, 0, 0, 0, 8, 4, 10, true, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$Prison4.placeDoor(world5, a2, a3, a4.field_143013_d, 1, 1, 0);
        structureStrongholdPieces$Prison4.fillWithBlocks(a, a3, 1, 1, 10, 3, 3, 10, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a4.fillWithRandomizedBlocks(a, structureBoundingBox2, 4, 1, 1, 4, 3, 1, false, a2, StructureStrongholdPieces.access$200());
        a4.fillWithRandomizedBlocks(world4, structureBoundingBox2, 4, 1, 3, 4, 3, 3, false, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$Prison3.fillWithRandomizedBlocks(world4, a3, 4, 1, 7, 4, 3, 7, false, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$Prison3.fillWithRandomizedBlocks(a, a3, 4, 1, 9, 4, 3, 9, false, a2, StructureStrongholdPieces.access$200());
        a4.fillWithBlocks(a, structureBoundingBox, 4, 1, 4, 4, 3, 6, Blocks.standing_banner.getDefaultState(), Blocks.standing_banner.getDefaultState(), false);
        a4.fillWithBlocks(world3, structureBoundingBox, 5, 1, 5, 7, 3, 5, Blocks.standing_banner.getDefaultState(), Blocks.standing_banner.getDefaultState(), false);
        structureStrongholdPieces$Prison2.replaceAirAndLiquidDownwards(world3, Blocks.standing_banner.getDefaultState(), 4, 3, 2, a3);
        structureStrongholdPieces$Prison2.replaceAirAndLiquidDownwards(world2, Blocks.standing_banner.getDefaultState(), 4, 3, 8, a3);
        StructureStrongholdPieces$Prison structureStrongholdPieces$Prison5 = a4;
        structureStrongholdPieces$Prison5.replaceAirAndLiquidDownwards(world2, Blocks.potatoes.getStateById(structureStrongholdPieces$Prison5.getMetadataWithOffset(Blocks.potatoes, 3)), 4, 1, 2, a3);
        StructureStrongholdPieces$Prison structureStrongholdPieces$Prison6 = a4;
        structureStrongholdPieces$Prison6.replaceAirAndLiquidDownwards(world2, Blocks.potatoes.getStateById(structureStrongholdPieces$Prison6.getMetadataWithOffset(Blocks.potatoes, 3) + 8), 4, 2, 2, a3);
        structureStrongholdPieces$Prison.replaceAirAndLiquidDownwards(world, Blocks.potatoes.getStateById(a4.getMetadataWithOffset(Blocks.potatoes, 3)), 4, 1, 8, a3);
        structureStrongholdPieces$Prison.replaceAirAndLiquidDownwards(world, Blocks.potatoes.getStateById(a4.getMetadataWithOffset(Blocks.potatoes, 3) + 8), 4, 2, 8, a3);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public StructureStrongholdPieces$Prison(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        super((int)a3);
        void a;
        void a2;
        void a3;
        StructureStrongholdPieces$Prison a4;
        a4.coordBaseMode = a2;
        a4.field_143013_d = a4.getRandomDoor((Random)a);
        a4.boundingBox = structureBoundingBox;
    }
}

