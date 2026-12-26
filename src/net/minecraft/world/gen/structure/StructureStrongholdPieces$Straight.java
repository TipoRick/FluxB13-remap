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

public class StructureStrongholdPieces$Straight
extends StructureStrongholdPieces$Stronghold {
    private boolean expandsX;
    private boolean expandsZ;

    @Override
    public void writeStructureToNBT(NBTTagCompound a) {
        StructureStrongholdPieces$Straight a2;
        NBTTagCompound nBTTagCompound = a;
        super.readStructureFromNBT(nBTTagCompound);
        nBTTagCompound.setBoolean("Left", a2.expandsZ);
        nBTTagCompound.setBoolean("Right", a2.expandsX);
    }

    /*
     * WARNING - void declaration
     */
    public StructureStrongholdPieces$Straight(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        void a4;
        StructureStrongholdPieces$Straight a5;
        StructureStrongholdPieces$Straight structureStrongholdPieces$Straight = a5;
        super((int)a4);
        a5.coordBaseMode = a3;
        a5.expandsZ = a5.getRandomDoor((Random)a2);
        structureStrongholdPieces$Straight.expandsX = a;
        structureStrongholdPieces$Straight.expandsZ = random.nextInt(2) == 0;
        a5.expandsX = a2.nextInt(2) == 0;
    }

    public static StructureStrongholdPieces$Straight func_175862_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -1, 0, 5, 5, 7, a6);
        if (StructureStrongholdPieces$Straight.canStrongholdGoDeeper(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureStrongholdPieces$Straight(a7, a2, a8, a6);
        }
        return null;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        StructureStrongholdPieces$Straight a4;
        if (a4.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        StructureStrongholdPieces$Straight structureStrongholdPieces$Straight = a4;
        World world = a;
        StructureBoundingBox structureBoundingBox = a3;
        StructureStrongholdPieces$Straight structureStrongholdPieces$Straight2 = a4;
        World world2 = a;
        a4.fillWithRandomizedBlocks(world2, a3, 0, 0, 0, 4, 4, 6, true, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$Straight2.placeDoor(world2, a2, a3, (StructureStrongholdPieces$Stronghold$Door)a4.expandsZ, 1, 1, 0);
        structureStrongholdPieces$Straight2.placeDoor(a, a2, a3, StructureStrongholdPieces$Stronghold$Door.GRATES, 1, 1, 6);
        a4.randomlyPlaceBlock(a, structureBoundingBox, a2, 0.1f, 1, 2, 1, Blocks.lit_furnace.getDefaultState());
        a4.randomlyPlaceBlock(world, structureBoundingBox, a2, 0.1f, 3, 2, 1, Blocks.lit_furnace.getDefaultState());
        structureStrongholdPieces$Straight.randomlyPlaceBlock(world, a3, a2, 0.1f, 1, 2, 5, Blocks.lit_furnace.getDefaultState());
        structureStrongholdPieces$Straight.randomlyPlaceBlock(a, a3, a2, 0.1f, 3, 2, 5, Blocks.lit_furnace.getDefaultState());
        if (a4.expandsZ) {
            a4.fillWithBlocks(a, a3, 0, 1, 2, 0, 3, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        if (a4.expandsX) {
            a4.fillWithBlocks(a, a3, 4, 1, 2, 4, 3, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        return true;
    }

    public StructureStrongholdPieces$Straight() {
        StructureStrongholdPieces$Straight a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureStrongholdPieces$Straight a2;
        StructureStrongholdPieces$Straight structureStrongholdPieces$Straight = a2;
        void v1 = a;
        super.writeStructureToNBT((NBTTagCompound)v1);
        structureStrongholdPieces$Straight.expandsZ = v1.getBoolean("Left");
        structureStrongholdPieces$Straight.expandsX = nBTTagCompound.getBoolean("Right");
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureStrongholdPieces$Straight a4;
        a4.getNextComponentNormal((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 1);
        if (a4.expandsZ) {
            a4.getNextComponentZ((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 2);
        }
        if (a4.expandsX) {
            a4.getNextComponentX((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 2);
        }
    }
}

