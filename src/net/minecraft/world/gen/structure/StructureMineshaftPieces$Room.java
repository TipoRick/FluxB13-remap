/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureMineshaftPieces;

public class StructureMineshaftPieces$Room
extends StructureComponent {
    private List roomsLinkedToTheRoom;

    /*
     * WARNING - void declaration
     */
    public StructureMineshaftPieces$Room(int n, Random random, int n2, int n3) {
        super(n);
        void a;
        void a2;
        void a3;
        StructureMineshaftPieces$Room a4;
        this.roomsLinkedToTheRoom = Lists.newLinkedList();
        StructureMineshaftPieces$Room structureMineshaftPieces$Room = a4;
        void v1 = a3;
        structureMineshaftPieces$Room.boundingBox = new StructureBoundingBox((int)v1, 50, (int)a2, (int)(v1 + 7 + a.nextInt(6)), 54 + a.nextInt(6), (int)(a2 + 7 + a.nextInt(6)));
    }

    @Override
    public void func_181138_a(int a, int a2, int a3) {
        Iterator iterator;
        StructureMineshaftPieces$Room a4;
        StructureMineshaftPieces$Room structureMineshaftPieces$Room = a4;
        super.func_181138_a(a, a2, a3);
        Iterator iterator2 = iterator = structureMineshaftPieces$Room.roomsLinkedToTheRoom.iterator();
        while (iterator2.hasNext()) {
            ((StructureBoundingBox)iterator.next()).offset(a, a2, a3);
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        Iterator iterator;
        StructureMineshaftPieces$Room a4;
        if (a4.isLiquidInStructureBoundingBox(a, a3)) {
            return false;
        }
        StructureMineshaftPieces$Room structureMineshaftPieces$Room = a4;
        structureMineshaftPieces$Room.fillWithBlocks(a, a3, a4.boundingBox.maxY, a4.boundingBox.maxZ, a4.boundingBox.minZ, a4.boundingBox.minX, a4.boundingBox.maxZ, a4.boundingBox.maxX, Blocks.hardened_clay.getDefaultState(), Blocks.obsidian.getDefaultState(), true);
        structureMineshaftPieces$Room.fillWithBlocks(a, a3, a4.boundingBox.maxY, a4.boundingBox.maxZ + 1, a4.boundingBox.minZ, a4.boundingBox.minX, Math.min(a4.boundingBox.maxZ + 3, a4.boundingBox.minY), a4.boundingBox.maxX, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        Iterator iterator2 = iterator = a4.roomsLinkedToTheRoom.iterator();
        while (iterator2.hasNext()) {
            void a5;
            StructureBoundingBox structureBoundingBox = (StructureBoundingBox)iterator.next();
            iterator2 = iterator;
            void v2 = a5;
            void v3 = a5;
            void v4 = a5;
            a4.fillWithBlocks(a, a3, v2.maxY, v2.minY - 2, v3.minZ, v3.minX, v4.minY, v4.maxX, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        }
        a4.randomlyRareFillWithBlocks(a, a3, a4.boundingBox.maxY, a4.boundingBox.maxZ + 4, a4.boundingBox.minZ, a4.boundingBox.minX, a4.boundingBox.minY, a4.boundingBox.maxX, Blocks.obsidian.getDefaultState(), false);
        return true;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureBoundingBox a4;
        StructureComponent a5;
        int a6;
        StructureMineshaftPieces$Room a7;
        StructureMineshaftPieces$Room structureMineshaftPieces$Room = a7;
        int a8 = structureMineshaftPieces$Room.getComponentType();
        int a9 = structureMineshaftPieces$Room.boundingBox.getXSize() - 3 - 1;
        if (a9 <= 0) {
            a9 = 1;
        }
        int n = a6 = 0;
        while (n < a7.boundingBox.getZSize()) {
            if ((a6 += a3.nextInt(a7.boundingBox.getZSize())) + 3 > a7.boundingBox.getZSize()) break;
            Random random = a3;
            a5 = StructureMineshaftPieces.func_175890_b(a, a2, random, a7.boundingBox.maxY + a6, a7.boundingBox.maxZ + random.nextInt(a9) + 1, a7.boundingBox.minZ - 1, EnumFacing.WEST, a8);
            if (a5 != null) {
                StructureBoundingBox structureBoundingBox = a4 = a5.getBoundingBox();
                StructureBoundingBox structureBoundingBox2 = a4;
                a7.roomsLinkedToTheRoom.add(new StructureBoundingBox(structureBoundingBox.maxY, structureBoundingBox.maxZ, a7.boundingBox.minZ, structureBoundingBox2.minX, structureBoundingBox2.minY, a7.boundingBox.minZ + 1));
            }
            n = a6 = a6 + 4;
        }
        int n2 = a6 = 0;
        while (n2 < a7.boundingBox.getZSize()) {
            if ((a6 += a3.nextInt(a7.boundingBox.getZSize())) + 3 > a7.boundingBox.getZSize()) break;
            Random random = a3;
            a5 = StructureMineshaftPieces.func_175890_b(a, a2, random, a7.boundingBox.maxY + a6, a7.boundingBox.maxZ + random.nextInt(a9) + 1, a7.boundingBox.maxX + 1, EnumFacing.NORTH, a8);
            if (a5 != null) {
                StructureBoundingBox structureBoundingBox = a4 = a5.getBoundingBox();
                StructureBoundingBox structureBoundingBox3 = a4;
                a7.roomsLinkedToTheRoom.add(new StructureBoundingBox(structureBoundingBox.maxY, structureBoundingBox.maxZ, a7.boundingBox.maxX - 1, structureBoundingBox3.minX, structureBoundingBox3.minY, a7.boundingBox.maxX));
            }
            n2 = a6 = a6 + 4;
        }
        int n3 = a6 = 0;
        while (n3 < a7.boundingBox.getYSize()) {
            if ((a6 += a3.nextInt(a7.boundingBox.getYSize())) + 3 > a7.boundingBox.getYSize()) break;
            Random random = a3;
            a5 = StructureMineshaftPieces.func_175890_b(a, a2, random, a7.boundingBox.maxY - 1, a7.boundingBox.maxZ + random.nextInt(a9) + 1, a7.boundingBox.minZ + a6, EnumFacing.UP, a8);
            if (a5 != null) {
                StructureBoundingBox structureBoundingBox = a4 = a5.getBoundingBox();
                StructureBoundingBox structureBoundingBox4 = a4;
                a7.roomsLinkedToTheRoom.add(new StructureBoundingBox(a7.boundingBox.maxY, structureBoundingBox.maxZ, structureBoundingBox.minZ, a7.boundingBox.maxY + 1, structureBoundingBox4.minY, structureBoundingBox4.maxX));
            }
            n3 = a6 = a6 + 4;
        }
        int n4 = a6 = 0;
        while (n4 < a7.boundingBox.getYSize()) {
            if ((a6 += a3.nextInt(a7.boundingBox.getYSize())) + 3 > a7.boundingBox.getYSize()) {
                return;
            }
            Random random = a3;
            a5 = StructureMineshaftPieces.func_175890_b(a, a2, random, a7.boundingBox.minX + 1, a7.boundingBox.maxZ + random.nextInt(a9) + 1, a7.boundingBox.minZ + a6, EnumFacing.EAST, a8);
            if (a5 != null) {
                a4 = a5.getBoundingBox();
                StructureBoundingBox structureBoundingBox = a4;
                StructureBoundingBox structureBoundingBox5 = a4;
                a7.roomsLinkedToTheRoom.add(new StructureBoundingBox(a7.boundingBox.minX - 1, structureBoundingBox.maxZ, structureBoundingBox.minZ, a7.boundingBox.minX, structureBoundingBox5.minY, structureBoundingBox5.maxX));
            }
            n4 = a6 = a6 + 4;
        }
    }

    public StructureMineshaftPieces$Room() {
        StructureMineshaftPieces$Room a;
        a.roomsLinkedToTheRoom = Lists.newLinkedList();
    }

    @Override
    public void writeStructureToNBT(NBTTagCompound a) {
        int a2;
        NBTTagList a3 = a.getTagList("Entrances", 11);
        int n = a2 = 0;
        while (n < a3.getTagType()) {
            StructureMineshaftPieces$Room a4;
            a4.roomsLinkedToTheRoom.add(new StructureBoundingBox(a3.getIntArrayAt(a2++)));
            n = a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound a) {
        StructureMineshaftPieces$Room a2;
        Iterator iterator;
        NBTTagList a3 = new NBTTagList();
        Iterator iterator2 = iterator = a2.roomsLinkedToTheRoom.iterator();
        while (iterator2.hasNext()) {
            void a4;
            StructureBoundingBox structureBoundingBox = (StructureBoundingBox)iterator.next();
            iterator2 = iterator;
            a3.appendTag(a4.toNBTTagIntArray());
        }
        a.setTag("Entrances", a3);
    }
}

