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
import net.minecraft.world.biome.BiomeGenBase$1;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureMineshaftPieces;

public class StructureMineshaftPieces$Stairs
extends StructureComponent {
    @Override
    public void writeStructureToNBT(NBTTagCompound a) {
    }

    public StructureMineshaftPieces$Stairs() {
        StructureMineshaftPieces$Stairs a;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureMineshaftPieces$Stairs a5;
        if (a5.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        World world = a;
        a5.fillWithBlocks(world, a3, 0, 5, 0, 2, 7, 1, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        a5.fillWithBlocks(world, a3, 0, 0, 7, 2, 2, 8, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        int n = a4 = 0;
        while (true) {
            if (n >= 5) break;
            a5.fillWithBlocks(a, a3, 0, 5 - a4 - (a4 < 4 ? 1 : 0), 2 + a4, 2, 7 - ++a4, 2 + a4, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
            n = a4;
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureMineshaftPieces$Stairs a4;
        StructureMineshaftPieces$Stairs structureMineshaftPieces$Stairs = a4;
        int a5 = structureMineshaftPieces$Stairs.getComponentType();
        if (structureMineshaftPieces$Stairs.coordBaseMode == null) return;
        switch (BiomeGenBase$1.field_180275_a[a4.coordBaseMode.ordinal()]) {
            case 1: {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, a4.boundingBox.maxY, a4.boundingBox.maxZ, a4.boundingBox.minZ - 1, EnumFacing.WEST, a5);
                return;
            }
            case 2: {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, a4.boundingBox.maxY, a4.boundingBox.maxZ, a4.boundingBox.maxX + 1, EnumFacing.NORTH, a5);
                return;
            }
            case 3: {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, a4.boundingBox.maxY - 1, a4.boundingBox.maxZ, a4.boundingBox.minZ, EnumFacing.UP, a5);
                return;
            }
            case 4: {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, a4.boundingBox.minX + 1, a4.boundingBox.maxZ, a4.boundingBox.minZ, EnumFacing.EAST, a5);
                return;
            }
        }
    }

    @Override
    public void readStructureFromNBT(NBTTagCompound a) {
    }

    /*
     * WARNING - void declaration
     */
    public StructureMineshaftPieces$Stairs(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureMineshaftPieces$Stairs a3;
        StructureMineshaftPieces$Stairs structureMineshaftPieces$Stairs = a3;
        super((int)a2);
        structureMineshaftPieces$Stairs.coordBaseMode = a;
        structureMineshaftPieces$Stairs.boundingBox = structureBoundingBox;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static StructureBoundingBox func_175812_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6) {
        List list;
        int n = a3;
        StructureBoundingBox a7 = new StructureBoundingBox(n, a4 - 5, a5, n, a4 + 2, a5);
        switch (BiomeGenBase$1.field_180275_a[a6.ordinal()]) {
            case 1: {
                a7.minX = a3 + 2;
                a7.minZ = a5 - 8;
                list = a;
                break;
            }
            case 2: {
                a7.minX = a3 + 2;
                a7.maxX = a5 + 8;
                list = a;
                break;
            }
            case 3: {
                a7.maxY = a3 - 8;
                a7.maxX = a5 + 2;
                list = a;
                break;
            }
            case 4: {
                a7.minX = a3 + 8;
                a7.maxX = a5 + 2;
            }
            default: {
                list = a;
            }
        }
        if (StructureComponent.findIntersecting(list, a7) != null) {
            return null;
        }
        return a7;
    }
}

