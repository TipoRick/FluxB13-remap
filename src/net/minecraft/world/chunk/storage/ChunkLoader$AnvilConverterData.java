/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk.storage;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.chunk.storage.NibbleArrayReader;

public class ChunkLoader$AnvilConverterData {
    public long lastUpdated;
    public final int x;
    public byte[] heightmap;
    public NBTTagList entities;
    public NibbleArrayReader blockLight;
    public final int z;
    public NibbleArrayReader skyLight;
    public NibbleArrayReader data;
    public byte[] blocks;
    public boolean terrainPopulated;
    public NBTTagList tileEntities;
    public NBTTagList tileTicks;

    /*
     * WARNING - void declaration
     */
    public ChunkLoader$AnvilConverterData(int n, int n2) {
        void a;
        ChunkLoader$AnvilConverterData a2;
        ChunkLoader$AnvilConverterData chunkLoader$AnvilConverterData = a2;
        chunkLoader$AnvilConverterData.x = a;
        chunkLoader$AnvilConverterData.z = n2;
    }
}

