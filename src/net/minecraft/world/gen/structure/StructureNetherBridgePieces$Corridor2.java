/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Piece;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Start;

public class StructureNetherBridgePieces$Corridor2
extends StructureNetherBridgePieces$Piece {
    private boolean field_111020_b;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureNetherBridgePieces$Corridor2 a2;
        super.readStructureFromNBT((NBTTagCompound)a);
        a2.field_111020_b = nBTTagCompound.getBoolean("Chest");
    }

    public StructureNetherBridgePieces$Corridor2() {
        StructureNetherBridgePieces$Corridor2 a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBoundingBox) {
        int a;
        void a2;
        void a3;
        StructureNetherBridgePieces$Corridor2 a4;
        StructureNetherBridgePieces$Corridor2 structureNetherBridgePieces$Corridor2 = a4;
        void v1 = a3;
        void v2 = a2;
        StructureNetherBridgePieces$Corridor2 structureNetherBridgePieces$Corridor22 = a4;
        void v4 = a3;
        void v5 = a2;
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 0, 0, 4, 1, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v5, 0, 2, 0, 4, 5, 4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a4.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 0, 2, 0, 0, 5, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Corridor22.fillWithBlocks((World)v4, (StructureBoundingBox)a2, 0, 3, 1, 0, 4, 1, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        structureNetherBridgePieces$Corridor22.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 3, 3, 0, 4, 3, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)v2, 4, 2, 0, 4, 5, 0, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a4.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 1, 2, 4, 4, 5, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Corridor2.fillWithBlocks((World)v1, (StructureBoundingBox)a2, 1, 3, 4, 1, 4, 4, Blocks.vine.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        structureNetherBridgePieces$Corridor2.fillWithBlocks(world, (StructureBoundingBox)a2, 3, 3, 4, 3, 4, 4, Blocks.vine.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        if (structureNetherBridgePieces$Corridor2.field_111020_b) {
            if (a2.isVecInside(new BlockPos(a4.getXWithOffset(1, 3), a4.getYWithOffset(2), a4.getZWithOffset(1, 3)))) {
                void a5;
                a4.field_111020_b = false;
                a4.generateChestContents((World)a3, (StructureBoundingBox)a2, (Random)a5, 1, 2, 3, (List)field_111020_b, 2 + a5.nextInt(4));
            }
        }
        a4.fillWithBlocks((World)a3, (StructureBoundingBox)a2, 0, 6, 0, 4, 6, 4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        int n = a = 0;
        while (true) {
            int a6;
            if (n > 4) break;
            int n2 = a6 = 0;
            while (true) {
                if (n2 > 4) break;
                a4.setBlockState((World)a3, Blocks.light_weighted_pressure_plate.getDefaultState(), a, -1, a6++, (StructureBoundingBox)a2);
                n2 = a6;
            }
            n = ++a;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        StructureNetherBridgePieces$Corridor2 a;
        void a2;
        void v0 = a2;
        super.writeStructureToNBT((NBTTagCompound)v0);
        v0.setBoolean("Chest", a.field_111020_b);
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$Corridor2(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        StructureNetherBridgePieces$Corridor2 a4;
        StructureNetherBridgePieces$Corridor2 structureNetherBridgePieces$Corridor2 = a4;
        super((int)a3);
        a4.coordBaseMode = a2;
        structureNetherBridgePieces$Corridor2.boundingBox = a;
        structureNetherBridgePieces$Corridor2.field_111020_b = random.nextInt(3) == 0;
    }

    public static StructureNetherBridgePieces$Corridor2 func_175876_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, 0, 0, 5, 7, 5, a6);
        if (StructureNetherBridgePieces$Corridor2.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$Corridor2(a7, a2, a8, a6);
        }
        return null;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$Corridor2 a4;
        a4.getNextComponentNormal((StructureNetherBridgePieces$Start)a, a2, a3, 0, 1, true);
    }
}

