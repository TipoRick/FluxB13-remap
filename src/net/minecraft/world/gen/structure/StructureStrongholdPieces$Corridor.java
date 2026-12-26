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
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold;

public class StructureStrongholdPieces$Corridor
extends StructureStrongholdPieces$Stronghold {
    private int field_74993_a;

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureStrongholdPieces$Corridor a2;
        super.writeStructureToNBT((NBTTagCompound)a);
        a2.field_74993_a = nBTTagCompound.getInteger("Steps");
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureStrongholdPieces$Corridor a5;
        if (a5.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        int n = a4 = 0;
        while (n < a5.field_74993_a) {
            int a6;
            StructureStrongholdPieces$Corridor structureStrongholdPieces$Corridor = a5;
            World world = a;
            StructureStrongholdPieces$Corridor structureStrongholdPieces$Corridor2 = a5;
            structureStrongholdPieces$Corridor2.replaceAirAndLiquidDownwards(a, Blocks.lit_redstone_lamp.getDefaultState(), 0, 0, a4, a3);
            structureStrongholdPieces$Corridor2.replaceAirAndLiquidDownwards(a, Blocks.lit_redstone_lamp.getDefaultState(), 1, 0, a4, a3);
            a5.replaceAirAndLiquidDownwards(world, Blocks.lit_redstone_lamp.getDefaultState(), 2, 0, a4, a3);
            structureStrongholdPieces$Corridor.replaceAirAndLiquidDownwards(world, Blocks.lit_redstone_lamp.getDefaultState(), 3, 0, a4, a3);
            structureStrongholdPieces$Corridor.replaceAirAndLiquidDownwards(a, Blocks.lit_redstone_lamp.getDefaultState(), 4, 0, a4, a3);
            int n2 = a6 = 1;
            while (true) {
                if (n2 > 3) break;
                StructureStrongholdPieces$Corridor structureStrongholdPieces$Corridor3 = a5;
                World world2 = a;
                StructureStrongholdPieces$Corridor structureStrongholdPieces$Corridor4 = a5;
                structureStrongholdPieces$Corridor4.replaceAirAndLiquidDownwards(a, Blocks.lit_redstone_lamp.getDefaultState(), 0, a6, a4, a3);
                structureStrongholdPieces$Corridor4.replaceAirAndLiquidDownwards(a, Blocks.obsidian.getDefaultState(), 1, a6, a4, a3);
                a5.replaceAirAndLiquidDownwards(world2, Blocks.obsidian.getDefaultState(), 2, a6, a4, a3);
                structureStrongholdPieces$Corridor3.replaceAirAndLiquidDownwards(world2, Blocks.obsidian.getDefaultState(), 3, a6, a4, a3);
                structureStrongholdPieces$Corridor3.replaceAirAndLiquidDownwards(a, Blocks.lit_redstone_lamp.getDefaultState(), 4, a6++, a4, a3);
                n2 = a6;
            }
            StructureStrongholdPieces$Corridor structureStrongholdPieces$Corridor5 = a5;
            World world3 = a;
            StructureStrongholdPieces$Corridor structureStrongholdPieces$Corridor6 = a5;
            World world4 = a;
            a5.replaceAirAndLiquidDownwards(world4, Blocks.lit_redstone_lamp.getDefaultState(), 0, 4, a4, a3);
            structureStrongholdPieces$Corridor6.replaceAirAndLiquidDownwards(world4, Blocks.lit_redstone_lamp.getDefaultState(), 1, 4, a4, a3);
            structureStrongholdPieces$Corridor6.replaceAirAndLiquidDownwards(a, Blocks.lit_redstone_lamp.getDefaultState(), 2, 4, a4, a3);
            structureStrongholdPieces$Corridor5.replaceAirAndLiquidDownwards(world3, Blocks.lit_redstone_lamp.getDefaultState(), 3, 4, a4, a3);
            structureStrongholdPieces$Corridor5.replaceAirAndLiquidDownwards(world3, Blocks.lit_redstone_lamp.getDefaultState(), 4, 4, a4++, a3);
            n = a4;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        StructureStrongholdPieces$Corridor a;
        void a2;
        void v0 = a2;
        super.readStructureFromNBT((NBTTagCompound)v0);
        v0.setInteger("Steps", a.field_74993_a);
    }

    public static StructureBoundingBox func_175869_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6) {
        int a7 = 3;
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -1, 0, 5, 5, 4, a6);
        StructureComponent a9 = StructureComponent.findIntersecting(a, a8);
        if (a9 == null) {
            return null;
        }
        if (a9.getBoundingBox().maxZ == a8.maxZ) {
            int a10;
            int n = a10 = 3;
            while (true) {
                if (n < 1) break;
                a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -1, 0, 5, 5, a10 - 1, a6);
                if (!a9.getBoundingBox().intersectsWith(a8)) {
                    return StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -1, -1, 0, 5, 5, a10, a6);
                }
                n = --a10;
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public StructureStrongholdPieces$Corridor(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        StructureStrongholdPieces$Corridor a4;
        StructureStrongholdPieces$Corridor structureStrongholdPieces$Corridor = a4;
        super((int)a3);
        a4.coordBaseMode = a2;
        structureStrongholdPieces$Corridor.field_74993_a = a;
        structureStrongholdPieces$Corridor.field_74993_a = enumFacing != EnumFacing.WEST && a2 != EnumFacing.NORTH ? a.getZSize() : a.getYSize();
    }

    public StructureStrongholdPieces$Corridor() {
        StructureStrongholdPieces$Corridor a;
    }
}

