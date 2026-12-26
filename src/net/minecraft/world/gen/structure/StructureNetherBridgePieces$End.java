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
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Piece;

public class StructureNetherBridgePieces$End
extends StructureNetherBridgePieces$Piece {
    private int fillSeed;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        StructureNetherBridgePieces$End a;
        void a2;
        void v0 = a2;
        super.writeStructureToNBT((NBTTagCompound)v0);
        v0.setInteger("Seed", a.fillSeed);
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        int a5;
        int a6;
        StructureNetherBridgePieces$End a7;
        Random a8 = new Random(a7.fillSeed);
        int n = a6 = 0;
        while (true) {
            if (n > 4) break;
            int n2 = a5 = 3;
            while (true) {
                if (n2 > 4) break;
                a4 = a8.nextInt(8);
                int n3 = a6;
                int n4 = a5++;
                a7.fillWithBlocks(a, a3, n3, a5, 0, n3, n4, a4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
                n2 = a5;
            }
            n = ++a6;
        }
        a6 = a8.nextInt(8);
        a7.fillWithBlocks(a, a3, 0, 5, 0, 0, 5, a6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a6 = a8.nextInt(8);
        a7.fillWithBlocks(a, a3, 4, 5, 0, 4, 5, a6, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        int n5 = a6 = 0;
        while (true) {
            if (n5 > 4) break;
            a5 = a8.nextInt(5);
            int n6 = a6++;
            a7.fillWithBlocks(a, a3, n6, 2, 0, n6, 2, a5, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
            n5 = a6;
        }
        int n7 = a6 = 0;
        while (true) {
            if (n7 > 4) break;
            int n8 = a5 = 0;
            while (true) {
                if (n8 > 1) break;
                a4 = a8.nextInt(3);
                int n9 = a6;
                int n10 = a5++;
                a7.fillWithBlocks(a, a3, n9, a5, 0, n9, n10, a4, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
                n8 = a5;
            }
            n7 = ++a6;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureNetherBridgePieces$End a2;
        super.readStructureFromNBT((NBTTagCompound)a);
        a2.fillSeed = nBTTagCompound.getInteger("Seed");
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$End(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        StructureNetherBridgePieces$End a4;
        StructureNetherBridgePieces$End structureNetherBridgePieces$End = a4;
        super((int)a3);
        a4.coordBaseMode = a2;
        structureNetherBridgePieces$End.fillSeed = a;
        structureNetherBridgePieces$End.fillSeed = random.nextInt();
    }

    public StructureNetherBridgePieces$End() {
        StructureNetherBridgePieces$End a;
    }

    public static StructureNetherBridgePieces$End func_175884_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -3, 0, 5, 10, 8, a6);
        if (StructureNetherBridgePieces$End.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$End(a7, a2, a8, a6);
        }
        return null;
    }
}

