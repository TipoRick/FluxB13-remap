/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.WorldSavedData;

public class MapGenStructureData
extends WorldSavedData {
    private NBTTagCompound tagCompound;

    @Override
    public void readFromNBT(NBTTagCompound a) {
        MapGenStructureData a2;
        a.setTag("Features", a2.tagCompound);
    }

    public void writeInstance(NBTTagCompound a, int a2, int a3) {
        MapGenStructureData a4;
        a4.tagCompound.setTag(MapGenStructureData.formatChunkCoords(a2, a3), a);
    }

    public NBTTagCompound getTagCompound() {
        MapGenStructureData a;
        return a.tagCompound;
    }

    @Override
    public void writeToNBT(NBTTagCompound a) {
        a.tagCompound = a.getCompoundTag("Features");
    }

    public MapGenStructureData(String string) {
        super(string);
        MapGenStructureData a;
        MapGenStructureData mapGenStructureData = a;
        mapGenStructureData.tagCompound = new NBTTagCompound();
    }

    public static String formatChunkCoords(int a, int a2) {
        return new StringBuilder().insert(0, "[").append(a).append(",").append(a2).append("]").toString();
    }
}

