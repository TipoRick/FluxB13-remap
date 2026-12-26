/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase$1;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureMineshaftPieces;

public class StructureMineshaftPieces$Cross
extends StructureComponent {
    private EnumFacing corridorDirection;
    private boolean isMultipleFloors;

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureMineshaftPieces$Cross structureMineshaftPieces$Cross;
        StructureMineshaftPieces$Cross a4;
        int a5 = a4.getComponentType();
        switch (BiomeGenBase$1.field_180275_a[a4.corridorDirection.ordinal()]) {
            case 1: {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ - 1, EnumFacing.WEST, a5);
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY - 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ + 1, EnumFacing.UP, a5);
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).minX + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ + 1, EnumFacing.EAST, a5);
                structureMineshaftPieces$Cross = a4;
                break;
            }
            case 2: {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxX + 1, EnumFacing.NORTH, a5);
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY - 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ + 1, EnumFacing.UP, a5);
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).minX + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ + 1, EnumFacing.EAST, a5);
                structureMineshaftPieces$Cross = a4;
                break;
            }
            case 3: {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ - 1, EnumFacing.WEST, a5);
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxX + 1, EnumFacing.NORTH, a5);
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY - 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ + 1, EnumFacing.UP, a5);
                structureMineshaftPieces$Cross = a4;
                break;
            }
            case 4: {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ - 1, EnumFacing.WEST, a5);
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxX + 1, EnumFacing.NORTH, a5);
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).minX + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ + 1, EnumFacing.EAST, a5);
            }
            default: {
                structureMineshaftPieces$Cross = a4;
            }
        }
        if (structureMineshaftPieces$Cross.isMultipleFloors) {
            if (a3.nextBoolean()) {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ + 3 + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ - 1, EnumFacing.WEST, a5);
            }
            if (a3.nextBoolean()) {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY - 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ + 3 + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ + 1, EnumFacing.UP, a5);
            }
            if (a3.nextBoolean()) {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).minX + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ + 3 + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).minZ + 1, EnumFacing.EAST, a5);
            }
            if (a3.nextBoolean()) {
                StructureMineshaftPieces.func_175890_b(a, a2, a3, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxZ + 3 + 1, ((StructureBoundingBox)((Object)a4.corridorDirection)).maxX + 1, EnumFacing.NORTH, a5);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static StructureBoundingBox func_175813_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6) {
        List list;
        int n = a3;
        StructureBoundingBox a7 = new StructureBoundingBox(n, a4, a5, n, a4 + 2, a5);
        if (a2.nextInt(4) == 0) {
            a7.minY += 4;
        }
        switch (BiomeGenBase$1.field_180275_a[a6.ordinal()]) {
            case 1: {
                StructureBoundingBox structureBoundingBox = a7;
                structureBoundingBox.maxY = a3 - 1;
                structureBoundingBox.minX = a3 + 3;
                a7.minZ = a5 - 4;
                list = a;
                break;
            }
            case 2: {
                StructureBoundingBox structureBoundingBox = a7;
                structureBoundingBox.maxY = a3 - 1;
                structureBoundingBox.minX = a3 + 3;
                a7.maxX = a5 + 4;
                list = a;
                break;
            }
            case 3: {
                StructureBoundingBox structureBoundingBox = a7;
                int n2 = a5;
                a7.maxY = a3 - 4;
                structureBoundingBox.minZ = n2 - 1;
                structureBoundingBox.maxX = n2 + 3;
                list = a;
                break;
            }
            case 4: {
                StructureBoundingBox structureBoundingBox = a7;
                int n3 = a5;
                a7.minX = a3 + 4;
                structureBoundingBox.minZ = n3 - 1;
                structureBoundingBox.maxX = n3 + 3;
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

    /*
     * WARNING - void declaration
     */
    public StructureMineshaftPieces$Cross(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        StructureMineshaftPieces$Cross a4;
        StructureMineshaftPieces$Cross structureMineshaftPieces$Cross = a4;
        super((int)a3);
        a4.corridorDirection = a2;
        structureMineshaftPieces$Cross.corridorDirection = a;
        structureMineshaftPieces$Cross.isMultipleFloors = structureBoundingBox.getXSize() > 3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        StructureMineshaftPieces$Cross a;
        void a2;
        void v0 = a2;
        v0.setBoolean("tf", a.isMultipleFloors);
        v0.setInteger("D", a.corridorDirection.getIndex());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureMineshaftPieces$Cross a2;
        StructureMineshaftPieces$Cross structureMineshaftPieces$Cross = a2;
        structureMineshaftPieces$Cross.isMultipleFloors = a.getBoolean("tf");
        structureMineshaftPieces$Cross.corridorDirection = EnumFacing.getFront(nBTTagCompound.getInteger("D"));
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureMineshaftPieces$Cross structureMineshaftPieces$Cross;
        StructureMineshaftPieces$Cross a5;
        if (a5.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        if (a5.isMultipleFloors) {
            StructureMineshaftPieces$Cross structureMineshaftPieces$Cross2 = a5;
            structureMineshaftPieces$Cross = structureMineshaftPieces$Cross2;
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            StructureMineshaftPieces$Cross structureMineshaftPieces$Cross3 = a5;
            structureMineshaftPieces$Cross3.fillWithBlocks(a, a3, ((StructureBoundingBox)((Object)structureMineshaftPieces$Cross3.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ + 3 - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
            a5.fillWithBlocks(a, structureBoundingBox, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ + 3 - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX - 1, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
            a5.fillWithBlocks(world, structureBoundingBox, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY - 2, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
            structureMineshaftPieces$Cross2.fillWithBlocks(world, a3, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY - 2, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX - 1, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
            structureMineshaftPieces$Cross2.fillWithBlocks(a, a3, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ + 3, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ + 3, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX - 1, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        } else {
            structureMineshaftPieces$Cross = a5;
            StructureMineshaftPieces$Cross structureMineshaftPieces$Cross4 = a5;
            structureMineshaftPieces$Cross4.fillWithBlocks(a, a3, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
            structureMineshaftPieces$Cross4.fillWithBlocks(a, a3, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX - 1, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        structureMineshaftPieces$Cross.fillWithBlocks(a, a3, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ + 1, Blocks.dark_oak_fence.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        StructureMineshaftPieces$Cross structureMineshaftPieces$Cross5 = a5;
        World world = a;
        a5.fillWithBlocks(world, a3, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxY + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX - 1, Blocks.dark_oak_fence.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureMineshaftPieces$Cross5.fillWithBlocks(world, a3, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ + 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY, ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ + 1, Blocks.dark_oak_fence.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        structureMineshaftPieces$Cross5.fillWithBlocks(a, a3, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minX - 1, ((StructureBoundingBox)((Object)a5.corridorDirection)).minY, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX - 1, Blocks.dark_oak_fence.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        int n = a4 = ((StructureBoundingBox)((Object)structureMineshaftPieces$Cross5.corridorDirection)).maxY;
        while (n <= ((StructureBoundingBox)((Object)a5.corridorDirection)).minX) {
            int n2 = ((StructureBoundingBox)((Object)a5.corridorDirection)).minZ;
            while (n2 <= ((StructureBoundingBox)((Object)a5.corridorDirection)).maxX) {
                int a6;
                StructureMineshaftPieces$Cross structureMineshaftPieces$Cross6 = a5;
                if (structureMineshaftPieces$Cross6.getBlockStateFromPos(a, a4, ((StructureBoundingBox)((Object)structureMineshaftPieces$Cross6.corridorDirection)).maxZ - 1, a6, a3).getBlock().getMaterial() == Material.clay) {
                    a5.replaceAirAndLiquidDownwards(a, Blocks.dark_oak_fence.getDefaultState(), a4, ((StructureBoundingBox)((Object)a5.corridorDirection)).maxZ - 1, a6, a3);
                }
                n2 = ++a6;
            }
            n = ++a4;
        }
        return true;
    }

    public StructureMineshaftPieces$Cross() {
        StructureMineshaftPieces$Cross a;
    }
}

