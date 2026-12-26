/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import net.minecraft.world.gen.structure.StructureVillagePieces$Road;
import net.minecraft.world.gen.structure.StructureVillagePieces$Start;

public class MapGenVillage$Start
extends StructureStart {
    private boolean hasMoreThanTwoComponents;

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        MapGenVillage$Start a;
        void a2;
        void v0 = a2;
        super.writeToNBT((NBTTagCompound)v0);
        v0.setBoolean("Valid", a.hasMoreThanTwoComponents);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        MapGenVillage$Start a2;
        super.readFromNBT((NBTTagCompound)a);
        a2.hasMoreThanTwoComponents = nBTTagCompound.getBoolean("Valid");
    }

    /*
     * WARNING - void declaration
     */
    public MapGenVillage$Start(World world, Random random, int n, int n2, int n3) {
        Object object;
        int a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        MapGenVillage$Start a8;
        MapGenVillage$Start mapGenVillage$Start = a8;
        super((int)a7, (int)a6);
        List a9 = StructureVillagePieces.getStructureVillageWeightedPieceList(random, (int)a5);
        StructureVillagePieces$Start a10 = new StructureVillagePieces$Start(a4.getWorldChunkManager(), 0, (Random)a3, (int)((a7 << 4) + 2), (int)((a6 << 4) + 2), a9, (int)a5);
        mapGenVillage$Start.components.add(a10);
        StructureVillagePieces$Start structureVillagePieces$Start = a10;
        structureVillagePieces$Start.buildComponent(structureVillagePieces$Start, a8.components, (Random)a3);
        List a11 = structureVillagePieces$Start.field_74932_i;
        List list = structureVillagePieces$Start.structureVillageWeightedPieceList;
        List list2 = a11;
        while (!list2.isEmpty() || !a2.isEmpty()) {
            StructureComponent a12;
            if (a11.isEmpty()) {
                void v3 = a2;
                a = a3.nextInt(v3.size());
                object = (StructureComponent)v3.remove(a);
                list2 = a11;
                a12.buildComponent(a10, a8.components, (Random)a3);
                continue;
            }
            a = a3.nextInt(a11.size());
            a12 = (StructureComponent)a11.remove(a);
            list2 = a11;
            a12.buildComponent(a10, a8.components, (Random)a3);
        }
        a8();
        a = 0;
        object = a8.components.iterator();
        while (object.hasNext()) {
            if ((StructureComponent)object.next() instanceof StructureVillagePieces$Road) continue;
            ++a;
        }
        a8.hasMoreThanTwoComponents = a > 2;
    }

    @Override
    public boolean isSizeableStructure() {
        MapGenVillage$Start a;
        return a.hasMoreThanTwoComponents;
    }

    public MapGenVillage$Start() {
        MapGenVillage$Start a;
    }
}

