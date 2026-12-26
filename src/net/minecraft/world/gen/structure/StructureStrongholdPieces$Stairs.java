/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStrongholdPieces;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Crossing;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs2;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold$Door;

public class StructureStrongholdPieces$Stairs
extends StructureStrongholdPieces$Stronghold {
    private boolean field_75024_a;

    /*
     * Enabled aggressive block sorting
     */
    public StructureStrongholdPieces$Stairs(int a, Random a2, int a3, int a4) {
        StructureStrongholdPieces$Stairs a5;
        StructureStrongholdPieces$Stairs structureStrongholdPieces$Stairs = a5;
        super(a);
        structureStrongholdPieces$Stairs.field_75024_a = true;
        a5.coordBaseMode = EnumFacing$Plane.VERTICAL.random(a2);
        structureStrongholdPieces$Stairs.field_75024_a = StructureStrongholdPieces$Stronghold$Door.GRATES;
        switch (a5.coordBaseMode) {
            case NORTH: 
            case WEST: {
                int n = a3;
                a5.boundingBox = new StructureBoundingBox(n, 64, a4, n + 5 - 1, 74, a4 + 5 - 1);
                return;
            }
        }
        int n = a3;
        a5.boundingBox = new StructureBoundingBox(n, 64, a4, n + 5 - 1, 74, a4 + 5 - 1);
    }

    /*
     * WARNING - void declaration
     */
    public StructureStrongholdPieces$Stairs(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        StructureStrongholdPieces$Stairs a4;
        StructureStrongholdPieces$Stairs structureStrongholdPieces$Stairs = a4;
        super((int)a3);
        structureStrongholdPieces$Stairs.field_75024_a = false;
        structureStrongholdPieces$Stairs.coordBaseMode = a2;
        a4.field_75024_a = a4.getRandomDoor((Random)a);
        a4.boundingBox = structureBoundingBox;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureStrongholdPieces$Stairs a2;
        super.writeStructureToNBT((NBTTagCompound)a);
        a2.field_75024_a = nBTTagCompound.getBoolean("Source");
    }

    public static StructureStrongholdPieces$Stairs func_175863_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -7, 0, 5, 11, 5, a6);
        if (StructureStrongholdPieces$Stairs.canStrongholdGoDeeper(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureStrongholdPieces$Stairs(a7, a2, a8, a6);
        }
        return null;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        StructureStrongholdPieces$Stairs a4;
        if (a4.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        StructureStrongholdPieces$Stairs structureStrongholdPieces$Stairs = a4;
        World world = a;
        StructureStrongholdPieces$Stairs structureStrongholdPieces$Stairs2 = a4;
        World world2 = a;
        StructureStrongholdPieces$Stairs structureStrongholdPieces$Stairs3 = a4;
        World world3 = a;
        StructureStrongholdPieces$Stairs structureStrongholdPieces$Stairs4 = a4;
        World world4 = a;
        StructureStrongholdPieces$Stairs structureStrongholdPieces$Stairs5 = a4;
        World world5 = a;
        StructureStrongholdPieces$Stairs structureStrongholdPieces$Stairs6 = a4;
        World world6 = a;
        StructureStrongholdPieces$Stairs structureStrongholdPieces$Stairs7 = a4;
        World world7 = a;
        a4.fillWithRandomizedBlocks(world7, a3, 0, 0, 0, 4, 10, 4, true, a2, StructureStrongholdPieces.access$200());
        structureStrongholdPieces$Stairs7.placeDoor(world7, a2, a3, (StructureStrongholdPieces$Stronghold$Door)a4.field_75024_a, 1, 7, 0);
        structureStrongholdPieces$Stairs7.placeDoor(a, a2, a3, StructureStrongholdPieces$Stronghold$Door.GRATES, 1, 1, 4);
        a4.replaceAirAndLiquidDownwards(world6, Blocks.lit_redstone_lamp.getDefaultState(), 2, 6, 1, a3);
        structureStrongholdPieces$Stairs6.replaceAirAndLiquidDownwards(world6, Blocks.lit_redstone_lamp.getDefaultState(), 1, 5, 1, a3);
        structureStrongholdPieces$Stairs6.replaceAirAndLiquidDownwards(a, Blocks.double_wooden_slab.getStateById(BlockStoneSlab$EnumType.SAND.getMetadata()), 1, 6, 1, a3);
        a4.replaceAirAndLiquidDownwards(world5, Blocks.lit_redstone_lamp.getDefaultState(), 1, 5, 2, a3);
        structureStrongholdPieces$Stairs5.replaceAirAndLiquidDownwards(world5, Blocks.lit_redstone_lamp.getDefaultState(), 1, 4, 3, a3);
        structureStrongholdPieces$Stairs5.replaceAirAndLiquidDownwards(a, Blocks.double_wooden_slab.getStateById(BlockStoneSlab$EnumType.SAND.getMetadata()), 1, 5, 3, a3);
        a4.replaceAirAndLiquidDownwards(world4, Blocks.lit_redstone_lamp.getDefaultState(), 2, 4, 3, a3);
        structureStrongholdPieces$Stairs4.replaceAirAndLiquidDownwards(world4, Blocks.lit_redstone_lamp.getDefaultState(), 3, 3, 3, a3);
        structureStrongholdPieces$Stairs4.replaceAirAndLiquidDownwards(a, Blocks.double_wooden_slab.getStateById(BlockStoneSlab$EnumType.SAND.getMetadata()), 3, 4, 3, a3);
        a4.replaceAirAndLiquidDownwards(world3, Blocks.lit_redstone_lamp.getDefaultState(), 3, 3, 2, a3);
        structureStrongholdPieces$Stairs3.replaceAirAndLiquidDownwards(world3, Blocks.lit_redstone_lamp.getDefaultState(), 3, 2, 1, a3);
        structureStrongholdPieces$Stairs3.replaceAirAndLiquidDownwards(a, Blocks.double_wooden_slab.getStateById(BlockStoneSlab$EnumType.SAND.getMetadata()), 3, 3, 1, a3);
        a4.replaceAirAndLiquidDownwards(world2, Blocks.lit_redstone_lamp.getDefaultState(), 2, 2, 1, a3);
        structureStrongholdPieces$Stairs2.replaceAirAndLiquidDownwards(world2, Blocks.lit_redstone_lamp.getDefaultState(), 1, 1, 1, a3);
        structureStrongholdPieces$Stairs2.replaceAirAndLiquidDownwards(a, Blocks.double_wooden_slab.getStateById(BlockStoneSlab$EnumType.SAND.getMetadata()), 1, 2, 1, a3);
        structureStrongholdPieces$Stairs.replaceAirAndLiquidDownwards(world, Blocks.lit_redstone_lamp.getDefaultState(), 1, 1, 2, a3);
        structureStrongholdPieces$Stairs.replaceAirAndLiquidDownwards(world, Blocks.double_wooden_slab.getStateById(BlockStoneSlab$EnumType.SAND.getMetadata()), 1, 1, 3, a3);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        StructureStrongholdPieces$Stairs a;
        void a2;
        void v0 = a2;
        super.readStructureFromNBT((NBTTagCompound)v0);
        v0.setBoolean("Source", a.field_75024_a);
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureStrongholdPieces$Stairs a4;
        if (a4.field_75024_a) {
            StructureStrongholdPieces.access$102(StructureStrongholdPieces.Crossing.class);
        }
        a4.getNextComponentNormal((StructureStrongholdPieces$Stairs2)a, a2, a3, 1, 1);
    }

    public StructureStrongholdPieces$Stairs() {
        StructureStrongholdPieces$Stairs a;
    }
}

