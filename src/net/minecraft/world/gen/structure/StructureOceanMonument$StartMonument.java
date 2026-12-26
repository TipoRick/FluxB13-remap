/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentBuilding;
import net.minecraft.world.gen.structure.StructureStart;

public class StructureOceanMonument$StartMonument
extends StructureStart {
    private Set field_175791_c;
    private boolean field_175790_d;

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound a) {
        Iterator iterator;
        StructureOceanMonument$StartMonument a2;
        StructureOceanMonument$StartMonument structureOceanMonument$StartMonument = a2;
        super.writeToNBT(a);
        NBTTagList a3 = new NBTTagList();
        Iterator iterator2 = iterator = structureOceanMonument$StartMonument.field_175791_c.iterator();
        while (iterator2.hasNext()) {
            void a4;
            ChunkCoordIntPair a5 = (ChunkCoordIntPair)iterator.next();
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            iterator2 = iterator;
            void v2 = a4;
            v2.setInteger("X", a5.chunkXPos);
            v2.setInteger("Z", a5.chunkZPos);
            a3.appendTag((NBTBase)v2);
        }
        a.setTag("Processed", a3);
    }

    @Override
    public void generateStructure(World a, Random a2, StructureBoundingBox a3) {
        StructureOceanMonument$StartMonument a4;
        if (!a4.field_175790_d) {
            StructureOceanMonument$StartMonument structureOceanMonument$StartMonument = a4;
            structureOceanMonument$StartMonument.components.clear();
            structureOceanMonument$StartMonument(a, a2, a4.getChunkPosX(), a4.getChunkPosZ());
        }
        super.generateStructure(a, a2, a3);
    }

    @Override
    public void func_175787_b(ChunkCoordIntPair a) {
        StructureOceanMonument$StartMonument a2;
        StructureOceanMonument$StartMonument structureOceanMonument$StartMonument = a2;
        super.func_175787_b(a);
        structureOceanMonument$StartMonument.field_175791_c.add(a);
    }

    private StructureOceanMonument$StartMonument(World a, Random a2, int a3, int a4) {
        StructureOceanMonument$StartMonument a5;
        Random random = a2;
        random.setSeed(a.getSeed());
        long a6 = random.nextLong();
        long a7 = random.nextLong();
        long a8 = (long)a3 * a6;
        long a9 = (long)a4 * a7;
        random.setSeed(a8 ^ a9 ^ a.getSeed());
        int a10 = a3 * 16 + 8 - 29;
        int a11 = a4 * 16 + 8 - 29;
        EnumFacing a12 = EnumFacing$Plane.VERTICAL.random(a2);
        a5.components.add(new StructureOceanMonumentPieces$MonumentBuilding(a2, a10, a11, a12));
        a5();
        a5.field_175790_d = true;
    }

    public StructureOceanMonument$StartMonument() {
        StructureOceanMonument$StartMonument a;
        a.field_175791_c = Sets.newHashSet();
    }

    /*
     * WARNING - void declaration
     */
    public void func_175789_b(World world, Random random, int n, int n2) {
        void a;
        void a2;
        void a3;
        StructureOceanMonument$StartMonument a4;
        a4((int)a3, (int)a2);
        a4.field_175791_c = Sets.newHashSet();
        a4(world, (Random)a, (int)a3, (int)a2);
    }

    @Override
    public boolean func_175788_a(ChunkCoordIntPair a) {
        StructureOceanMonument$StartMonument a2;
        if (a2.field_175791_c.contains(a)) {
            return false;
        }
        return super.func_175788_a(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        StructureOceanMonument$StartMonument a;
        void a2;
        void v0 = a2;
        super.readFromNBT((NBTTagCompound)v0);
        if (v0.hasKey("Processed", 9)) {
            int a3;
            NBTTagList a4 = a2.getTagList("Processed", 10);
            int n = a3 = 0;
            while (n < a4.getTagType()) {
                NBTTagCompound a5 = a4.getCompoundTagAt(a3);
                a.field_175791_c.add(new ChunkCoordIntPair(a5.getInteger("X"), a5.getInteger("Z")));
                n = ++a3;
            }
        }
    }
}

