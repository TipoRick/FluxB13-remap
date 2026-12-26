/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;

public abstract class StructureStart {
    private int chunkPosX;
    public LinkedList components;
    public StructureBoundingBox boundingBox;
    private int chunkPosZ;

    public void func_175787_b(ChunkCoordIntPair a) {
    }

    public boolean func_175788_a(ChunkCoordIntPair a) {
        return true;
    }

    public void writeToNBT(NBTTagCompound a) {
    }

    public void generateStructure(World a, Random a2, StructureBoundingBox a3) {
        StructureStart a4;
        Iterator a5 = a4.components.iterator();
        while (a5.hasNext()) {
            StructureComponent a6 = (StructureComponent)a5.next();
            if (!a6.getBoundingBox().intersectsWith(a3) || a6.addComponentParts(a, a2, a3)) continue;
            a5.remove();
        }
    }

    public StructureStart() {
        StructureStart a;
        Iterator iterator;
        a.boundingBox = StructureBoundingBox.getNewBoundingBox();
        Iterator iterator2 = iterator = a.components.iterator();
        while (iterator2.hasNext()) {
            StructureComponent a2 = (StructureComponent)iterator.next();
            iterator2 = iterator;
            a.boundingBox.expandTo(a2.getBoundingBox());
        }
    }

    /*
     * WARNING - void declaration
     */
    public void markAvailableHeight(World world, Random random, int n) {
        Iterator iterator;
        StructureStart a;
        void a2;
        void a3;
        int a4 = a3.getSkylightSubtracted() - a2;
        int a5 = this.boundingBox.getXSize() + 1;
        if (a5 < a4) {
            void a6;
            int n2 = a5;
            a5 = n2 + a6.nextInt(a4 - n2);
        }
        int a7 = a5 - a.boundingBox.minY;
        StructureStart structureStart = a;
        structureStart.boundingBox.offset(0, a7, 0);
        Iterator iterator2 = iterator = structureStart.components.iterator();
        while (iterator2.hasNext()) {
            ((StructureComponent)iterator.next()).func_181138_a(0, a7, 0);
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    public StructureStart(int n, int n2) {
        void a;
        StructureStart a2;
        StructureStart structureStart = a2;
        StructureStart structureStart2 = a2;
        structureStart2.components = new LinkedList();
        structureStart.chunkPosX = a;
        structureStart.chunkPosZ = n2;
    }

    public int getChunkPosX() {
        StructureStart a;
        return a.chunkPosX;
    }

    public void readFromNBT(NBTTagCompound a) {
    }

    public StructureBoundingBox getBoundingBox() {
        StructureStart a;
        return a.boundingBox;
    }

    public int getChunkPosZ() {
        StructureStart a;
        return a.chunkPosZ;
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagCompound writeStructureComponentsToNBT(int a, int a2) {
        Iterator iterator;
        StructureStart a3;
        void a4;
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        void v0 = a4;
        void v1 = a4;
        v1.setString("id", MapGenStructureIO.getStructureStartName(a3));
        v1.setInteger("ChunkX", a);
        v0.setInteger("ChunkZ", a2);
        v0.setTag("BB", a3.boundingBox.toNBTTagIntArray());
        NBTTagList a5 = new NBTTagList();
        Iterator iterator2 = iterator = a3.components.iterator();
        while (iterator2.hasNext()) {
            void a6;
            StructureComponent structureComponent = (StructureComponent)iterator.next();
            iterator2 = iterator;
            a5.appendTag(a6.createStructureBaseNBT());
        }
        void v3 = a4;
        v3.setTag("Children", a5);
        a3.writeToNBT((NBTTagCompound)v3);
        return a4;
    }

    public boolean isSizeableStructure() {
        return true;
    }

    public void setRandomHeight(World a, Random a2, int a3, int a4) {
        Iterator iterator;
        StructureStart a5;
        int a6 = a4 - a3 + 1 - a5.boundingBox.getXSize();
        int a7 = 1;
        int a8 = (a6 > 1 ? (a7 = a3 + a2.nextInt(a6)) : (a7 = a3)) - a5.boundingBox.maxZ;
        StructureStart structureStart = a5;
        structureStart.boundingBox.offset(0, a8, 0);
        Iterator iterator2 = iterator = structureStart.components.iterator();
        while (iterator2.hasNext()) {
            ((StructureComponent)iterator.next()).func_181138_a(0, a8, 0);
            iterator2 = iterator;
        }
    }

    public void updateBoundingBox() {
        StructureStart a;
        ((Object)this)();
        StructureStart structureStart = a;
        structureStart.components = new LinkedList();
    }

    public static String method2117(String string) {
        String a;
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ 4;
        int cfr_ignored_0 = 5 << 3 ^ 3;
        int n4 = n2;
        int n5 = 3;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public LinkedList getComponents() {
        StructureStart a;
        return a.components;
    }

    /*
     * WARNING - void declaration
     */
    public void readStructureComponentsFromNBT(World world, NBTTagCompound nBTTagCompound) {
        int a;
        StructureStart a2;
        void a3;
        void v0 = a3;
        a2.chunkPosX = a3.getInteger("ChunkX");
        a2.chunkPosZ = v0.getInteger("ChunkZ");
        if (v0.hasKey("BB")) {
            StructureStart structureStart = a2;
            structureStart.boundingBox = new StructureBoundingBox(a3.getIntArray("BB"));
        }
        NBTTagList a4 = a3.getTagList("Children", 10);
        int n = a = 0;
        while (n < a4.getTagType()) {
            void a5;
            NBTTagCompound nBTTagCompound2 = a4.getCompoundTagAt(a);
            a2.components.add(MapGenStructureIO.getStructureComponent(nBTTagCompound2, (World)a5));
            n = ++a;
        }
        a2.readFromNBT((NBTTagCompound)a3);
    }
}

