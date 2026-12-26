/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world.gen;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.ReportedException;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.EmptyChunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.storage.IChunkLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ChunkProviderServer
implements IChunkProvider {
    public boolean chunkLoadOverride;
    private WorldServer worldObj;
    private List loadedChunks;
    private static final Logger logger = LogManager.getLogger();
    private Chunk dummyChunk;
    private LongHashMap id2ChunkMap;
    private Set droppedChunksSet;
    private IChunkProvider serverChunkGenerator;
    private IChunkLoader chunkLoader;

    @Override
    public void populate(IChunkProvider a, int a2, int a3) {
        ChunkProviderServer a4;
        Chunk a5 = a4.loadChunk(a2, a3);
        if (!a5.isTerrainPopulated()) {
            a5.func_177441_y();
            if (a4.serverChunkGenerator != null) {
                a4.serverChunkGenerator.populate(a, a2, a3);
                a5.enqueueRelightChecks();
            }
        }
    }

    @Override
    public boolean saveChunks(boolean a, IProgressUpdate a2) {
        int a3;
        ChunkProviderServer a4;
        int a5 = 0;
        ArrayList a6 = Lists.newArrayList((Iterable)a4.loadedChunks);
        int n = a3 = 0;
        while (n < a6.size()) {
            Chunk a7 = (Chunk)a6.get(a3);
            if (a) {
                a4.saveChunkData(a7);
            }
            if (a7.needsSaving(a)) {
                Chunk chunk = a7;
                a4.saveChunkExtraData(chunk);
                ++a5;
                chunk.func_150804_b(false);
                if (a5 == 24 && !a) {
                    return false;
                }
            }
            n = ++a3;
        }
        return true;
    }

    public void dropChunk(int a, int a2) {
        ChunkProviderServer a3;
        if (a3.worldObj.provider.isSkyColored()) {
            if (!a3.worldObj.isSpawnChunk(a, a2)) {
                a3.droppedChunksSet.add(ChunkCoordIntPair.chunkXZ2Int(a, a2));
                return;
            }
        } else {
            a3.droppedChunksSet.add(ChunkCoordIntPair.chunkXZ2Int(a, a2));
        }
    }

    private void saveChunkExtraData(Chunk a) {
        ChunkProviderServer a2;
        if (a2.chunkLoader != null) {
            try {
                a.setInhabitedTime(a2.worldObj.getTotalWorldTime());
                ChunkProviderServer chunkProviderServer = a2;
                chunkProviderServer.chunkLoader.saveExtraChunkData(chunkProviderServer.worldObj, a);
                return;
            }
            catch (IOException a3) {
                logger.error("Couldn't save chunk", (Throwable)a3);
                return;
            }
            catch (AnvilConverterException a4) {
                logger.error("Couldn't save chunk; already in use by another instance of Minecraft?", (Throwable)a4);
            }
        }
    }

    public void unloadAllChunks() {
        ChunkProviderServer a;
        Iterator iterator;
        Iterator iterator2 = iterator = a.loadedChunks.iterator();
        while (iterator2.hasNext()) {
            Chunk a2 = (Chunk)iterator.next();
            iterator2 = iterator;
            Chunk chunk = a2;
            a.dropChunk(chunk.zPosition, chunk.queuedLightChecks);
        }
    }

    @Override
    public List getPossibleCreatures(EnumCreatureType a, BlockPos a2) {
        ChunkProviderServer a3;
        return a3.serverChunkGenerator.getPossibleCreatures(a, a2);
    }

    public Chunk loadChunk(int a, int a2) {
        ChunkProviderServer a3;
        Chunk a4 = (Chunk)a3.id2ChunkMap.remove(ChunkCoordIntPair.chunkXZ2Int(a, a2));
        if (a4 == null) {
            if (!a3.worldObj.isProcessingLoadedTiles() && !a3.chunkLoadOverride) {
                return a3.dummyChunk;
            }
            return a3.provideChunk(a, a2);
        }
        return a4;
    }

    @Override
    public Chunk provideChunk(int a, int a2) {
        ChunkProviderServer a3;
        long a4 = ChunkCoordIntPair.chunkXZ2Int(a, a2);
        ChunkProviderServer chunkProviderServer = a3;
        chunkProviderServer.droppedChunksSet.remove(a4);
        Chunk a5 = (Chunk)chunkProviderServer.id2ChunkMap.remove(a4);
        if (a5 == null) {
            ChunkProviderServer chunkProviderServer2;
            a5 = a3.loadChunkFromFile(a, a2);
            if (a5 == null) {
                if (a3.serverChunkGenerator == null) {
                    ChunkProviderServer chunkProviderServer3 = a3;
                    chunkProviderServer2 = chunkProviderServer3;
                    a5 = chunkProviderServer3.dummyChunk;
                } else {
                    try {
                        a5 = a3.serverChunkGenerator.provideChunk(a, a2);
                        chunkProviderServer2 = a3;
                    }
                    catch (Throwable a6) {
                        CrashReport a7 = CrashReport.makeCrashReport(a6, "Exception generating new chunk");
                        CrashReportCategory a8 = a7.makeCategory("Chunk to be generated");
                        Object[] objectArray = new Object[2];
                        objectArray[0] = a;
                        objectArray[1] = a2;
                        a8.addCrashSection("Location", String.format("%d,%d", objectArray));
                        CrashReportCategory crashReportCategory = a8;
                        crashReportCategory.addCrashSection("Position hash", a4);
                        crashReportCategory.addCrashSection("Generator", a3.serverChunkGenerator.makeString());
                        throw new ReportedException(a7);
                    }
                }
            } else {
                chunkProviderServer2 = a3;
            }
            chunkProviderServer2.id2ChunkMap.add(a4, a5);
            a3.loadedChunks.add(a5);
            ChunkProviderServer chunkProviderServer4 = a3;
            Chunk chunk = a5;
            chunk.onChunkLoad();
            chunk.populateChunk(chunkProviderServer4, chunkProviderServer4, a, a2);
        }
        return a5;
    }

    /*
     * WARNING - void declaration
     */
    public ChunkProviderServer(WorldServer worldServer, IChunkLoader iChunkLoader, IChunkProvider iChunkProvider) {
        void a;
        void a2;
        ChunkProviderServer a3;
        ChunkProviderServer chunkProviderServer = a3;
        ChunkProviderServer chunkProviderServer2 = a3;
        ChunkProviderServer chunkProviderServer3 = a3;
        ChunkProviderServer chunkProviderServer4 = a3;
        chunkProviderServer3.droppedChunksSet = Collections.newSetFromMap(new ConcurrentHashMap());
        chunkProviderServer3.chunkLoadOverride = true;
        ChunkProviderServer chunkProviderServer5 = a3;
        chunkProviderServer3.id2ChunkMap = new LongHashMap();
        chunkProviderServer2.loadedChunks = Lists.newArrayList();
        ChunkProviderServer chunkProviderServer6 = a3;
        chunkProviderServer2.dummyChunk = new EmptyChunk((World)a2, 0, 0);
        chunkProviderServer2.worldObj = a2;
        chunkProviderServer.chunkLoader = a;
        chunkProviderServer.serverChunkGenerator = iChunkProvider;
    }

    public List func_152380_a() {
        ChunkProviderServer a;
        return a.loadedChunks;
    }

    @Override
    public Chunk provideChunk(BlockPos a) {
        ChunkProviderServer a2;
        return a2.loadChunk(a.getY() >> 4, a.getZ() >> 4);
    }

    @Override
    public String makeString() {
        ChunkProviderServer a;
        return new StringBuilder().insert(0, "ServerChunkCache: ").append(a.id2ChunkMap.getNumHashElements()).append(" Drop: ").append(a.droppedChunksSet.size()).toString();
    }

    @Override
    public void recreateStructures(Chunk a, int a2, int a3) {
    }

    @Override
    public BlockPos getStrongholdGen(World a, String a2, BlockPos a3) {
        ChunkProviderServer a4;
        return a4.serverChunkGenerator.getStrongholdGen(a, a2, a3);
    }

    @Override
    public void saveExtraData() {
        ChunkProviderServer a;
        if (a.chunkLoader != null) {
            a.chunkLoader.saveExtraData();
        }
    }

    @Override
    public boolean chunkExists(int a, int a2) {
        ChunkProviderServer a3;
        return a3.id2ChunkMap.containsItem(ChunkCoordIntPair.chunkXZ2Int(a, a2));
    }

    @Override
    public boolean unloadQueuedChunks() {
        ChunkProviderServer a;
        if (!a.worldObj.allPlayersSleeping) {
            int a2;
            int n = a2 = 0;
            while (true) {
                if (n >= 100) break;
                if (!a.droppedChunksSet.isEmpty()) {
                    Long a3 = (Long)a.droppedChunksSet.iterator().next();
                    Chunk a4 = (Chunk)a.id2ChunkMap.remove(a3);
                    if (a4 != null) {
                        a4.func_150809_p();
                        ChunkProviderServer chunkProviderServer = a;
                        chunkProviderServer.saveChunkExtraData(a4);
                        chunkProviderServer.saveChunkData(a4);
                        chunkProviderServer.id2ChunkMap.getValueByKey(a3);
                        a.loadedChunks.remove(a4);
                    }
                    a.droppedChunksSet.remove(a3);
                }
                n = ++a2;
            }
            if (a.chunkLoader != null) {
                a.chunkLoader.chunkTick();
            }
        }
        return a.serverChunkGenerator.canSave();
    }

    private void saveChunkData(Chunk a) {
        ChunkProviderServer a2;
        if (a2.chunkLoader != null) {
            try {
                ChunkProviderServer chunkProviderServer = a2;
                chunkProviderServer.chunkLoader.saveChunk(chunkProviderServer.worldObj, a);
                return;
            }
            catch (Exception a3) {
                logger.error("Couldn't save entities", (Throwable)a3);
            }
        }
    }

    @Override
    public boolean func_177460_a(IChunkProvider a, Chunk a2, int a3, int a4) {
        ChunkProviderServer a5;
        if (a5.serverChunkGenerator != null && a5.serverChunkGenerator.func_177460_a(a, a2, a3, a4)) {
            a5.loadChunk(a3, a4).enqueueRelightChecks();
            return true;
        }
        return false;
    }

    @Override
    public boolean canSave() {
        ChunkProviderServer a;
        if (!a.worldObj.allPlayersSleeping) {
            return true;
        }
        return false;
    }

    private Chunk loadChunkFromFile(int a, int a2) {
        ChunkProviderServer a3;
        if (a3.chunkLoader == null) {
            return null;
        }
        try {
            ChunkProviderServer chunkProviderServer = a3;
            Chunk a4 = chunkProviderServer.chunkLoader.loadChunk(chunkProviderServer.worldObj, a, a2);
            if (a4 != null) {
                ChunkProviderServer chunkProviderServer2 = a3;
                a4.setInhabitedTime(chunkProviderServer2.worldObj.getTotalWorldTime());
                if (chunkProviderServer2.serverChunkGenerator != null) {
                    a3.serverChunkGenerator.recreateStructures(a4, a, a2);
                }
            }
            return a4;
        }
        catch (Exception a5) {
            logger.error("Couldn't load chunk", (Throwable)a5);
            return null;
        }
    }

    @Override
    public int getLoadedChunkCount() {
        ChunkProviderServer a;
        return a.id2ChunkMap.getNumHashElements();
    }
}

