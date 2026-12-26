/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world.chunk.storage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.NextTickListEntry;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.chunk.storage.RegionFileCache;
import net.minecraft.world.storage.IThreadedFileIO;
import net.minecraft.world.storage.ThreadedFileIOBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AnvilChunkLoader
implements IChunkLoader,
IThreadedFileIO {
    private Set pendingAnvilChunksCoordinates;
    private Map chunksToRemove;
    private boolean field_183014_e;
    private final File chunkSaveLocation;
    private static final Logger logger;

    /*
     * WARNING - void declaration
     */
    @Override
    public void saveChunk(World a, Chunk a2) throws AnvilConverterException, IOException {
        a.checkSessionLock();
        try {
            AnvilChunkLoader a3;
            void a4;
            NBTTagCompound a5 = new NBTTagCompound();
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            a5.setTag("Level", (NBTBase)a4);
            AnvilChunkLoader anvilChunkLoader = a3;
            anvilChunkLoader.writeChunkToNBT(a2, a, (NBTTagCompound)a4);
            anvilChunkLoader.func_183013_b(a2.getChunkCoordIntPair(), a5);
            return;
        }
        catch (Exception a6) {
            logger.error("Failed to save chunk", (Throwable)a6);
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void writeChunkToNBT(Chunk chunk, World world, NBTTagCompound nBTTagCompound) {
        Iterator iterator;
        int a;
        Object a2;
        Object a3;
        NBTTagCompound a4;
        Object a52;
        int n;
        void a6;
        void a7;
        void a8;
        void v0 = a8;
        void v1 = a8;
        void v2 = a8;
        a8.setByte("V", (byte)1);
        v2.setInteger("xPos", a7.zPosition);
        v2.setInteger("zPos", a7.queuedLightChecks);
        v1.setLong("LastUpdate", a6.getTotalWorldTime());
        v1.setIntArray("HeightMap", a7.getHeightMap());
        v0.setBoolean("TerrainPopulated", a7.isTerrainPopulated());
        v0.setBoolean("LightPopulated", a7.isPopulated());
        void v3 = a7;
        v0.setLong("InhabitedTime", v3.getInhabitedTime());
        ExtendedBlockStorage[] a9 = v3.getBlockStorageArray();
        NBTTagList a10 = new NBTTagList();
        boolean a11 = !a6.provider.doesWaterVaporize();
        ExtendedBlockStorage[] extendedBlockStorageArray = a9;
        int n2 = a9.length;
        int n3 = n = 0;
        while (n3 < n2) {
            a52 = extendedBlockStorageArray[n];
            if (a52 != null) {
                NBTTagList nBTTagList;
                int a12;
                a4 = new NBTTagCompound();
                ExtendedBlockStorage extendedBlockStorage = a52;
                a4.setByte("Y", (byte)(extendedBlockStorage.getYLocation() >> 4 & 0xFF));
                a3 = new byte[extendedBlockStorage.getData().length];
                NibbleArray a13 = new NibbleArray();
                a2 = null;
                int n4 = a12 = 0;
                while (n4 < ((ExtendedBlockStorage)a52).getData().length) {
                    char a14 = ((ExtendedBlockStorage)a52).getData()[a12];
                    int a15 = a12 & 0xF;
                    int a16 = a12 >> 8 & 0xF;
                    int a17 = a12 >> 4 & 0xF;
                    if (a14 >> 12 != 0) {
                        if (a2 == null) {
                            a2 = new NibbleArray();
                        }
                        ((NibbleArray)a2).set(a15, a16, a17, a14 >> 12);
                    }
                    a3[a12] = (byte)(a14 >> 4 & 0xFF);
                    a13.set(a15, a16, a17, a14 & 0xF);
                    n4 = ++a12;
                }
                a4.setByteArray("Blocks", (byte[])a3);
                a4.setByteArray("Data", a13.getData());
                if (a2 != null) {
                    a4.setByteArray("Add", ((NibbleArray)a2).getData());
                }
                a4.setByteArray("BlockLight", ((ExtendedBlockStorage)a52).getSkylightArray().getData());
                NBTTagCompound nBTTagCompound2 = a4;
                if (a11) {
                    nBTTagCompound2.setByteArray("SkyLight", ((ExtendedBlockStorage)a52).getBlocklightArray().getData());
                    nBTTagList = a10;
                } else {
                    nBTTagCompound2.setByteArray("SkyLight", new byte[((ExtendedBlockStorage)a52).getSkylightArray().getData().length]);
                    nBTTagList = a10;
                }
                nBTTagList.appendTag(a4);
            }
            n3 = ++n;
        }
        a8.setTag("Sections", a10);
        a8.setByteArray("Biomes", a7.getBiomeArray());
        a7.setModified(false);
        NBTTagList a18 = new NBTTagList();
        int n5 = a = 0;
        while (n5 < a7.getEntityLists().length) {
            for (Object a52 : a7.getEntityLists()[a]) {
                if (!((Entity)a52).writeMountToNBT(a4 = new NBTTagCompound())) continue;
                a7.setModified(true);
                a18.appendTag(a4);
            }
            n5 = ++a;
        }
        a8.setTag("Entities", a18);
        NBTTagList a22 = new NBTTagList();
        Iterator iterator2 = iterator = a7.getTileEntityMap().values().iterator();
        while (iterator2.hasNext()) {
            a52 = (TileEntity)iterator.next();
            a4 = new NBTTagCompound();
            iterator2 = iterator;
            NBTTagCompound nBTTagCompound3 = a4;
            ((TileEntity)a52).readFromNBT(nBTTagCompound3);
            a22.appendTag(nBTTagCompound3);
        }
        a8.setTag("TileEntities", a22);
        List a19 = a6.getPendingBlockUpdates((Chunk)a7, false);
        if (a19 != null) {
            Iterator iterator3;
            long a20 = a6.getTotalWorldTime();
            a3 = new NBTTagList();
            Iterator iterator4 = iterator3 = a19.iterator();
            while (iterator4.hasNext()) {
                a2 = (NextTickListEntry)iterator3.next();
                NBTTagCompound a21 = new NBTTagCompound();
                ResourceLocation a23 = (ResourceLocation)Block.blockRegistry.getNameForObject(((NextTickListEntry)a2).getBlock());
                a21.setString("i", a23 == null ? "" : a23.getResourcePath());
                iterator4 = iterator3;
                NBTTagCompound nBTTagCompound4 = a21;
                NBTTagCompound nBTTagCompound5 = a21;
                a21.setInteger("x", ((NextTickListEntry)a2).position.getY());
                nBTTagCompound5.setInteger("y", ((NextTickListEntry)a2).position.getX());
                nBTTagCompound5.setInteger("Y", ((NextTickListEntry)a2).position.getZ());
                nBTTagCompound4.setInteger("Y", (int)(((NextTickListEntry)a2).scheduledTime - a20));
                nBTTagCompound4.setInteger("p", ((NextTickListEntry)a2).priority);
                ((NBTTagList)a3).appendTag(nBTTagCompound4);
            }
            a8.setTag("TileTicks", (NBTBase)a3);
        }
    }

    public static void chunkTick() {
        logger = LogManager.getLogger();
    }

    @Override
    public void saveExtraChunkData(World a, Chunk a2) throws IOException {
    }

    private void addChunkToPending(ChunkCoordIntPair a, NBTTagCompound a2) throws IOException {
        AnvilChunkLoader a3;
        DataOutputStream a4;
        ChunkCoordIntPair chunkCoordIntPair = a;
        DataOutputStream dataOutputStream = a4 = RegionFileCache.getChunkOutputStream(a3.chunkSaveLocation, chunkCoordIntPair.chunkXPos, chunkCoordIntPair.chunkZPos);
        CompressedStreamTools.write(a2, dataOutputStream);
        dataOutputStream.close();
    }

    /*
     * WARNING - void declaration
     */
    private Chunk readChunkFromNBT(World world, NBTTagCompound nBTTagCompound) {
        NBTTagList a;
        Object a2;
        Object a3;
        Object a4;
        Object a5;
        int a6;
        void a7;
        void a8;
        void a9;
        NBTTagCompound nBTTagCompound2 = nBTTagCompound;
        int a10 = nBTTagCompound2.getInteger("xPos");
        int a11 = nBTTagCompound2.getInteger("zPos");
        Chunk chunk = new Chunk(world, a10, a11);
        void v1 = a9;
        void v2 = a8;
        void v3 = a9;
        a8.setHeightMap(v3.getIntArray("HeightMap"));
        v2.setChunkLoaded(v3.getBoolean("TerrainPopulated"));
        v2.setLightPopulated(a9.getBoolean("LightPopulated"));
        a8.setLastSaveTime(v1.getLong("InhabitedTime"));
        NBTTagList a12 = v1.getTagList("Sections", 10);
        ExtendedBlockStorage[] a13 = new ExtendedBlockStorage[16];
        boolean a14 = !a7.provider.doesWaterVaporize();
        int n = a6 = 0;
        while (n < a12.getTagType()) {
            int a15;
            void a16;
            NBTTagCompound nBTTagCompound3 = a12.getCompoundTagAt(a6);
            byte a17 = nBTTagCompound3.getByte("Y");
            a5 = new ExtendedBlockStorage(a17 << 4, a14);
            a4 = nBTTagCompound3.getByteArray("Blocks");
            void v5 = a16;
            a3 = new NibbleArray(v5.getByteArray("Data"));
            a2 = v5.hasKey("Add", 7) ? new NibbleArray(a16.getByteArray("Add")) : null;
            char[] a18 = new char[((byte[])a4).length];
            int n2 = a15 = 0;
            while (n2 < a18.length) {
                int a19 = a15 & 0xF;
                int a20 = a15 >> 8 & 0xF;
                int a21 = a15 >> 4 & 0xF;
                int a22 = a2 != null ? ((NibbleArray)a2).get(a19, a20, a21) : 0;
                int n3 = a15++;
                a18[n3] = (char)(a22 << 12 | (a4[n3] & 0xFF) << 4 | ((NibbleArray)a3).get(a19, a20, a21));
                n2 = a15;
            }
            Object object = a5;
            ((ExtendedBlockStorage)object).setData(a18);
            Object object2 = a5;
            ((ExtendedBlockStorage)object).setSkylightArray(new NibbleArray(a16.getByteArray("BlockLight")));
            if (a14) {
                ((ExtendedBlockStorage)a5).setBlocklightArray(new NibbleArray(a16.getByteArray("SkyLight")));
            }
            ((ExtendedBlockStorage)a5).removeInvalidBlocks();
            a13[a17] = a5;
            n = ++a6;
        }
        a8.setStorageArrays(a13);
        if (a9.hasKey("Biomes", 7)) {
            a8.setBiomeArray(a9.getByteArray("Biomes"));
        }
        if ((a = a9.getTagList("Entities", 10)) != null) {
            int a23;
            int n4 = a23 = 0;
            while (n4 < a.getTagType()) {
                NBTTagCompound a24 = a.getCompoundTagAt(a23);
                a5 = EntityList.createEntityFromNBT(a24, (World)a7);
                a8.setModified(true);
                if (a5 != null) {
                    Object object = a5;
                    a8.addEntity((Entity)object);
                    a4 = object;
                    NBTTagCompound nBTTagCompound4 = a24;
                    while (true) {
                        if (!nBTTagCompound4.hasKey("Riding", 10)) break;
                        a2 = EntityList.createEntityFromNBT(((NBTTagCompound)a3).getCompoundTag("Riding"), (World)a7);
                        if (a2 != null) {
                            Object object3 = a2;
                            a8.addEntity((Entity)object3);
                            ((Entity)a4).copyLocationAndAnglesFrom((Entity)object3);
                        }
                        a4 = a2;
                        nBTTagCompound4 = ((NBTTagCompound)a3).getCompoundTag("Riding");
                    }
                }
                n4 = ++a23;
            }
        }
        if ((a = a9.getTagList("TileEntities", 10)) != null) {
            int a25;
            int n5 = a25 = 0;
            while (n5 < a.getTagType()) {
                a5 = a.getCompoundTagAt(a25);
                TileEntity tileEntity = TileEntity.createAndLoadEntity((NBTTagCompound)a5);
                a4 = tileEntity;
                if (tileEntity != null) {
                    a8.addTileEntity((TileEntity)a4);
                }
                n5 = ++a25;
            }
        }
        if (a9.hasKey("TileTicks", 9)) {
            NBTTagList a26 = a9.getTagList("TileTicks", 10);
            if (a26 != null) {
                int a27;
                int n6 = a27 = 0;
                while (n6 < a26.getTagType()) {
                    void v19;
                    NBTTagCompound nBTTagCompound5 = a26.getCompoundTagAt(a27);
                    a4 = nBTTagCompound5;
                    Object object = a4;
                    if (nBTTagCompound5.hasKey("i", 8)) {
                        a3 = Block.getBlockFromName(((NBTTagCompound)object).getString("i"));
                        v19 = a7;
                    } else {
                        a3 = Block.getBlockById(((NBTTagCompound)object).getInteger("i"));
                        v19 = a7;
                    }
                    v19.scheduleBlockUpdate(new BlockPos(((NBTTagCompound)a4).getInteger("x"), ((NBTTagCompound)a4).getInteger("y"), ((NBTTagCompound)a4).getInteger("z")), (Block)a3, ((NBTTagCompound)a4).getInteger("t"), ((NBTTagCompound)a4).getInteger("p"));
                    n6 = ++a27;
                }
            }
        }
        return a8;
    }

    @Override
    public Chunk loadChunk(World a, int a2, int a3) throws IOException {
        AnvilChunkLoader a4;
        ChunkCoordIntPair a5 = new ChunkCoordIntPair(a2, a3);
        NBTTagCompound a6 = (NBTTagCompound)a4.chunksToRemove.get(a5);
        if (a6 == null) {
            DataInputStream a7 = RegionFileCache.getChunkInputStream(a4.chunkSaveLocation, a2, a3);
            if (a7 == null) {
                return null;
            }
            a6 = CompressedStreamTools.read(a7);
        }
        return a4.checkedReadChunkFromNBT(a, a2, a3, a6);
    }

    @Override
    public void saveExtraData() {
    }

    public Chunk checkedReadChunkFromNBT(World a, int a2, int a3, NBTTagCompound a4) {
        AnvilChunkLoader a5;
        if (!a4.hasKey("Level", 10)) {
            logger.error(new StringBuilder().insert(0, "Chunk file at ").append(a2).append(",").append(a3).append(" is missing level data, skipping").toString());
            return null;
        }
        NBTTagCompound a6 = a4.getCompoundTag("Level");
        if (!a6.hasKey("Sections", 9)) {
            logger.error(new StringBuilder().insert(0, "Chunk file at ").append(a2).append(",").append(a3).append(" is missing block data, skipping").toString());
            return null;
        }
        Chunk a7 = a5.readChunkFromNBT(a, a6);
        if (!a7.getAreLevelsEmpty(a2, a3)) {
            logger.error(new StringBuilder().insert(0, "Chunk file at ").append(a2).append(",").append(a3).append(" is in the wrong location; relocating. (Expected ").append(a2).append(", ").append(a3).append(", got ").append(a7.zPosition).append(", ").append(a7.queuedLightChecks).append(")").toString());
            NBTTagCompound nBTTagCompound = a6;
            nBTTagCompound.setInteger("xPos", a2);
            nBTTagCompound.setInteger("zPos", a3);
            a7 = a5.readChunkFromNBT(a, a6);
        }
        return a7;
    }

    public AnvilChunkLoader(File file) {
        AnvilChunkLoader a;
        AnvilChunkLoader anvilChunkLoader = a;
        AnvilChunkLoader anvilChunkLoader2 = a;
        a.chunksToRemove = new ConcurrentHashMap();
        AnvilChunkLoader anvilChunkLoader3 = a;
        anvilChunkLoader2.pendingAnvilChunksCoordinates = Collections.newSetFromMap(new ConcurrentHashMap());
        anvilChunkLoader.field_183014_e = false;
        anvilChunkLoader.chunkSaveLocation = file;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean writeNextIO() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void func_183013_b(ChunkCoordIntPair a, NBTTagCompound a2) {
        AnvilChunkLoader a3;
        if (!a3.pendingAnvilChunksCoordinates.contains(a)) {
            a3.chunksToRemove.put(a, a2);
        }
        ThreadedFileIOBase.getThreadedIOInstance().queueIO(a3);
    }
}

