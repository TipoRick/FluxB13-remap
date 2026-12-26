/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStrongholdPieces;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs2;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold$Door;

public class StructureStrongholdPieces$Crossing
extends StructureStrongholdPieces$Stronghold {
    private boolean field_74996_b;
    private boolean field_74997_c;
    private boolean field_74995_d;
    private boolean field_74999_h;

    public StructureStrongholdPieces$Crossing() {
        StructureStrongholdPieces$Crossing a;
    }

    /*
     * WARNING - void declaration
     */
    public StructureStrongholdPieces$Crossing(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        void a4;
        StructureStrongholdPieces$Crossing a5;
        StructureStrongholdPieces$Crossing structureStrongholdPieces$Crossing = a5;
        void v1 = a4;
        StructureStrongholdPieces$Crossing structureStrongholdPieces$Crossing2 = a5;
        super((int)a3);
        a5.field_74997_c = a2;
        a5.field_74999_h = a5.getRandomDoor((Random)a4);
        structureStrongholdPieces$Crossing2.field_74995_d = a;
        structureStrongholdPieces$Crossing2.field_74999_h = a4.nextBoolean();
        a5.field_74996_b = v1.nextBoolean();
        structureStrongholdPieces$Crossing.field_74997_c = v1.nextBoolean();
        structureStrongholdPieces$Crossing.field_74995_d = random.nextInt(3) > 0;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureStrongholdPieces$Crossing a2;
        StructureStrongholdPieces$Crossing structureStrongholdPieces$Crossing = a2;
        void v1 = a;
        super.writeStructureToNBT((NBTTagCompound)a);
        a2.field_74999_h = a.getBoolean("leftLow");
        a2.field_74996_b = v1.getBoolean("leftHigh");
        structureStrongholdPieces$Crossing.field_74997_c = v1.getBoolean("rightLow");
        structureStrongholdPieces$Crossing.field_74995_d = nBTTagCompound.getBoolean("rightHigh");
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureStrongholdPieces$Crossing a4;
        int a5 = 3;
        int a6 = 5;
        if (a4.field_74997_c == EnumFacing.UP || a4.field_74997_c == EnumFacing.WEST) {
            a5 = 8 - a5;
            a6 = 8 - a6;
        }
        a4.getNextComponentNormal((StructureStrongholdPieces$Stairs2)a, a2, a3, 5, 1);
        if (a4.field_74999_h) {
            a4.getNextComponentZ((StructureStrongholdPieces$Stairs2)a, a2, a3, a5, 1);
        }
        if (a4.field_74996_b) {
            a4.getNextComponentZ((StructureStrongholdPieces$Stairs2)a, a2, a3, a6, 7);
        }
        if (a4.field_74997_c) {
            a4.getNextComponentX((StructureStrongholdPieces$Stairs2)a, a2, a3, a5, 1);
        }
        if (a4.field_74995_d) {
            a4.getNextComponentX((StructureStrongholdPieces$Stairs2)a, a2, a3, a6, 7);
        }
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        StructureStrongholdPieces$Crossing a4;
        if (a4.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        StructureStrongholdPieces$Crossing structureStrongholdPieces$Crossing = a4;
        structureStrongholdPieces$Crossing.fillWithRandomizedBlocks(a, a3, 0, 0, 0, 9, 8, 10, true, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$Crossing.placeDoor(a, a2, a3, (StructureStrongholdPieces$Stronghold$Door)a4.field_74999_h, 4, 3, 0);
        if (a4.field_74999_h) {
            a4.fillWithBlocks(a, a3, 0, 3, 1, 0, 5, 3, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        if (a4.field_74997_c) {
            a4.fillWithBlocks(a, a3, 9, 3, 1, 9, 5, 3, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        if (a4.field_74996_b) {
            a4.fillWithBlocks(a, a3, 0, 5, 7, 0, 7, 9, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        if (a4.field_74995_d) {
            a4.fillWithBlocks(a, a3, 9, 5, 7, 9, 7, 9, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        StructureStrongholdPieces$Crossing structureStrongholdPieces$Crossing2 = a4;
        World world = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureStrongholdPieces$Crossing structureStrongholdPieces$Crossing3 = a4;
        World world2 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        StructureStrongholdPieces$Crossing structureStrongholdPieces$Crossing4 = a4;
        World world3 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        StructureStrongholdPieces$Crossing structureStrongholdPieces$Crossing5 = a4;
        World world4 = a;
        StructureBoundingBox structureBoundingBox4 = a3;
        a4.fillWithBlocks(a, structureBoundingBox4, 5, 1, 10, 7, 3, 10, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a4.fillWithRandomizedBlocks(world4, structureBoundingBox4, 1, 2, 1, 8, 2, 6, false, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$Crossing5.fillWithRandomizedBlocks(world4, a3, 4, 1, 5, 4, 4, 9, false, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$Crossing5.fillWithRandomizedBlocks(a, a3, 8, 1, 5, 8, 4, 9, false, a2, StructureStrongholdPieces.access$200());
        a4.fillWithRandomizedBlocks(a, structureBoundingBox3, 1, 4, 7, 3, 4, 9, false, a2, StructureStrongholdPieces.access$200());
        a4.fillWithRandomizedBlocks(world3, structureBoundingBox3, 1, 3, 5, 3, 3, 6, false, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$Crossing4.fillWithBlocks(world3, a3, 1, 3, 4, 3, 3, 4, Blocks.double_wooden_slab.getDefaultState(), Blocks.double_wooden_slab.getDefaultState(), false);
        structureStrongholdPieces$Crossing4.fillWithBlocks(a, a3, 1, 4, 6, 3, 4, 6, Blocks.double_wooden_slab.getDefaultState(), Blocks.double_wooden_slab.getDefaultState(), false);
        a4.fillWithRandomizedBlocks(a, structureBoundingBox2, 5, 1, 7, 7, 1, 8, false, a2, StructureStrongholdPieces.access$200());
        a4.fillWithBlocks(world2, structureBoundingBox2, 5, 1, 9, 7, 1, 9, Blocks.double_wooden_slab.getDefaultState(), Blocks.double_wooden_slab.getDefaultState(), false);
        structureStrongholdPieces$Crossing3.fillWithBlocks(world2, a3, 5, 2, 7, 7, 2, 7, Blocks.double_wooden_slab.getDefaultState(), Blocks.double_wooden_slab.getDefaultState(), false);
        structureStrongholdPieces$Crossing3.fillWithBlocks(a, a3, 4, 5, 7, 4, 5, 9, Blocks.double_wooden_slab.getDefaultState(), Blocks.double_wooden_slab.getDefaultState(), false);
        a4.fillWithBlocks(a, structureBoundingBox, 8, 5, 7, 8, 5, 9, Blocks.double_wooden_slab.getDefaultState(), Blocks.double_wooden_slab.getDefaultState(), false);
        structureStrongholdPieces$Crossing2.fillWithBlocks(world, structureBoundingBox, 5, 5, 7, 7, 5, 9, Blocks.double_stone_slab2.getDefaultState(), Blocks.double_stone_slab2.getDefaultState(), false);
        structureStrongholdPieces$Crossing2.replaceAirAndLiquidDownwards(world, Blocks.lit_furnace.getDefaultState(), 6, 5, 6, a3);
        return true;
    }

    @Override
    public void readStructureFromNBT(NBTTagCompound a) {
        StructureStrongholdPieces$Crossing a2;
        NBTTagCompound nBTTagCompound = a;
        super.readStructureFromNBT(nBTTagCompound);
        NBTTagCompound nBTTagCompound2 = a;
        nBTTagCompound2.setBoolean("leftLow", a2.field_74999_h);
        nBTTagCompound2.setBoolean("leftHigh", a2.field_74996_b);
        nBTTagCompound.setBoolean("rightLow", a2.field_74997_c);
        nBTTagCompound.setBoolean("rightHigh", a2.field_74995_d);
    }

    public static StructureStrongholdPieces$Crossing func_175866_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -4, -3, 0, 10, 9, 11, a6);
        if (StructureStrongholdPieces$Crossing.canStrongholdGoDeeper(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureStrongholdPieces$Crossing(a7, a2, a8, a6);
        }
        return null;
    }
}

