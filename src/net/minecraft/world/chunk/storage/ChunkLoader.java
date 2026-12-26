/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk.storage;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.storage.ChunkLoader$AnvilConverterData;
import net.minecraft.world.chunk.storage.NibbleArrayReader;

public class ChunkLoader {
    /*
     * WARNING - void declaration
     */
    public static ChunkLoader$AnvilConverterData load(NBTTagCompound a) {
        void a2;
        NBTTagCompound nBTTagCompound = a;
        int a3 = nBTTagCompound.getInteger("xPos");
        int a4 = nBTTagCompound.getInteger("zPos");
        ChunkLoader$AnvilConverterData chunkLoader$AnvilConverterData = new ChunkLoader$AnvilConverterData(a3, a4);
        void v1 = a2;
        NBTTagCompound nBTTagCompound2 = a;
        void v3 = a2;
        void v4 = a2;
        v4.heightmap = a.getByteArray("Blocks");
        void v5 = a2;
        v4.skyLight = new NibbleArrayReader(a.getByteArray("Data"), 7);
        void v6 = a2;
        v5.data = new NibbleArrayReader(a.getByteArray("SkyLight"), 7);
        void v7 = a2;
        v4.blockLight = new NibbleArrayReader(a.getByteArray("BlockLight"), 7);
        v3.blocks = a.getByteArray("HeightMap");
        v3.terrainPopulated = a.getBoolean("TerrainPopulated");
        a2.tileEntities = nBTTagCompound2.getTagList("Entities", 10);
        v1.tileTicks = nBTTagCompound2.getTagList("TileEntities", 10);
        v1.entities = a.getTagList("TileTicks", 10);
        try {
            a2.lastUpdated = a.getLong("LastUpdate");
            return a2;
        }
        catch (ClassCastException a5) {
            a2.lastUpdated = a.getInteger("LastUpdate");
            return a2;
        }
    }

    public ChunkLoader() {
        ChunkLoader a;
    }

    public static String method3089(String string) {
        String a;
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3 ^ 4;
        int n4 = n2;
        int n5 = 1 << 3 ^ (2 ^ 5);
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

    /*
     * WARNING - void declaration
     */
    public static void convertToAnvilFormat(ChunkLoader$AnvilConverterData chunkLoader$AnvilConverterData, NBTTagCompound nBTTagCompound, WorldChunkManager worldChunkManager) {
        int a;
        int a2;
        int a3;
        ChunkLoader$AnvilConverterData a4;
        void a5;
        void v0 = a5;
        v0.setInteger("xPos", a4.x);
        v0.setInteger("zPos", a4.z);
        ChunkLoader$AnvilConverterData chunkLoader$AnvilConverterData2 = a4;
        v0.setLong("LastUpdate", chunkLoader$AnvilConverterData2.lastUpdated);
        int[] a6 = new int[chunkLoader$AnvilConverterData2.blocks.length];
        int n = a3 = 0;
        while (n < a4.blocks.length) {
            int n2 = a3++;
            a6[n2] = a4.blocks[n2];
            n = a3;
        }
        a5.setIntArray("HeightMap", a6);
        a5.setBoolean("TerrainPopulated", a4.terrainPopulated);
        NBTTagList a22 = new NBTTagList();
        int n3 = a2 = 0;
        while (true) {
            int a7;
            if (n3 >= 8) break;
            boolean a8 = true;
            int n4 = a = 0;
            while (true) {
                int a9;
                if (n4 >= 16 || !a8) break;
                int n5 = a9 = 0;
                while (true) {
                    int a10;
                    if (n5 >= 16 || !a8) break;
                    int n6 = a10 = 0;
                    while (true) {
                        if (n6 >= 16) break;
                        int a11 = a << 11 | a10 << 7 | a9 + (a2 << 4);
                        a7 = a4.heightmap[a11];
                        if (a7 != 0) {
                            a8 = false;
                            break;
                        }
                        n6 = ++a10;
                    }
                    n5 = ++a9;
                }
                n4 = ++a;
            }
            if (!a8) {
                byte[] a12 = new byte[4096];
                NibbleArray a13 = new NibbleArray();
                NibbleArray a14 = new NibbleArray();
                NibbleArray a15 = new NibbleArray();
                int n7 = a7 = 0;
                while (true) {
                    int a16;
                    if (n7 >= 16) break;
                    int n8 = a16 = 0;
                    while (true) {
                        int a17;
                        if (n8 >= 16) break;
                        int n9 = a17 = 0;
                        while (true) {
                            void a18;
                            if (n9 >= 16) break;
                            int n10 = a7 << 11 | a17 << 7 | a16 + (a2 << 4);
                            byte a19 = a4.heightmap[a18];
                            a12[a16 << 8 | a17 << 4 | a7] = (byte)(a19 & 0xFF);
                            a13.set(a7, a16, a17, a4.skyLight.get(a7, a16 + (a2 << 4), a17));
                            a14.set(a7, a16, a17, a4.data.get(a7, a16 + (a2 << 4), a17));
                            a15.set(a7, a16, a17, a4.blockLight.get(a7, a16 + (a2 << 4), a17++));
                            n9 = a17;
                        }
                        n8 = ++a16;
                    }
                    n7 = ++a7;
                }
                NBTTagCompound nBTTagCompound2 = a7 = new NBTTagCompound();
                NBTTagCompound nBTTagCompound3 = a7;
                a7.setByte("Y", (byte)(a2 & 0xFF));
                nBTTagCompound3.setByteArray("Blocks", a12);
                nBTTagCompound3.setByteArray("Data", a13.getData());
                nBTTagCompound2.setByteArray("SkyLight", a14.getData());
                nBTTagCompound2.setByteArray("BlockLight", a15.getData());
                a22.appendTag(nBTTagCompound2);
            }
            n3 = ++a2;
        }
        a5.setTag("Sections", a22);
        byte[] a32 = new byte[256];
        BlockPos$MutableBlockPos a20 = new BlockPos$MutableBlockPos();
        int n11 = a = 0;
        while (true) {
            int a21;
            if (n11 >= 16) break;
            int n12 = a21 = 0;
            while (true) {
                void a23;
                if (n12 >= 16) break;
                a20.set(a4.x << 4 | a, 0, a4.z << 4 | a21);
                int n13 = a21 << 4 | a;
                a32[n13] = (byte)(a23.getBiomeGenerator((BlockPos)a20, (BiomeGenBase)BiomeGenBase.extremeHills).fillerBlockMetadata & 0xFF);
                n12 = ++a21;
            }
            n11 = ++a;
        }
        void v16 = a5;
        v16.setByteArray("Biomes", a32);
        v16.setTag("Entities", a4.tileEntities);
        a5.setTag("TileEntities", a4.tileTicks);
        if (a4.entities != null) {
            a5.setTag("TileTicks", a4.entities);
        }
    }
}

