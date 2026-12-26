/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator$Status;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator$Type;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.ChunkRenderWorker$1;
import net.minecraft.client.renderer.chunk.ChunkRenderWorker$2;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumWorldBlockLayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ChunkRenderWorker
implements Runnable {
    private static final Logger LOGGER = LogManager.getLogger();
    private final RegionRenderCacheBuilder regionRenderCacheBuilder;
    private final ChunkRenderDispatcher chunkRenderDispatcher;

    private RegionRenderCacheBuilder getRegionRenderCacheBuilder() throws InterruptedException {
        ChunkRenderWorker a;
        if (a.regionRenderCacheBuilder != null) {
            return a.regionRenderCacheBuilder;
        }
        return a.chunkRenderDispatcher.allocateRenderBuilder();
    }

    public ChunkRenderWorker(ChunkRenderDispatcher a) {
        a2(a, null);
        ChunkRenderWorker a2;
    }

    /*
     * WARNING - void declaration
     */
    public ChunkRenderWorker(ChunkRenderDispatcher chunkRenderDispatcher, RegionRenderCacheBuilder regionRenderCacheBuilder) {
        void a;
        ChunkRenderWorker a2;
        ChunkRenderWorker chunkRenderWorker = a2;
        chunkRenderWorker.chunkRenderDispatcher = a;
        chunkRenderWorker.regionRenderCacheBuilder = regionRenderCacheBuilder;
    }

    @Override
    public void run() {
        try {
            ChunkRenderWorker a;
            ChunkRenderWorker chunkRenderWorker = a;
            while (true) {
                chunkRenderWorker.freeRenderBuilder(a.chunkRenderDispatcher.getNextChunkUpdate());
                chunkRenderWorker = a;
            }
        }
        catch (InterruptedException a) {
            LOGGER.debug("Stopping due to interrupt");
            return;
        }
        catch (Throwable a) {
            CrashReport a2 = CrashReport.makeCrashReport(a, "Batching chunks");
            Minecraft.getMinecraft().crashed(Minecraft.getMinecraft().addGraphicsAndWorldToCrashReport(a2));
            return;
        }
    }

    private void processTask(ChunkCompileTaskGenerator a) {
        ChunkRenderWorker a2;
        if (a2.regionRenderCacheBuilder == null) {
            a2.chunkRenderDispatcher.freeRenderBuilder(a.getRegionRenderCacheBuilder());
        }
    }

    public static Logger access$100() {
        return LOGGER;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public void freeRenderBuilder(ChunkCompileTaskGenerator a) throws InterruptedException {
        void a2;
        ListenableFuture listenableFuture;
        ChunkCompileTaskGenerator$Type a3;
        ChunkRenderWorker a4;
        block20: {
            ChunkCompileTaskGenerator chunkCompileTaskGenerator;
            a.getLock().lock();
            try {
                if (a.getStatus() != ChunkCompileTaskGenerator$Status.UPLOADING) {
                    if (!a.isFinished()) {
                        LOGGER.warn(new StringBuilder().insert(0, "Chunk render task was ").append((Object)a.getStatus()).append(" when I expected it to be pending; ignoring task").toString());
                    }
                    return;
                }
                a.setStatus(ChunkCompileTaskGenerator$Status.COMPILING);
            }
            finally {
                a.getLock().unlock();
            }
            Entity a5 = Minecraft.getMinecraft().getRenderViewEntity();
            ChunkCompileTaskGenerator chunkCompileTaskGenerator2 = a;
            if (a5 == null) {
                chunkCompileTaskGenerator2.finish();
                return;
            }
            chunkCompileTaskGenerator2.setRegionRenderCacheBuilder(a4.getRegionRenderCacheBuilder());
            Entity entity = a5;
            float a6 = (float)entity.lastTickPosX;
            Entity entity2 = a5;
            float a7 = (float)entity.motionY + entity2.getEyeHeight();
            float a8 = (float)entity2.posZ;
            a3 = a.getType();
            if (a3 == ChunkCompileTaskGenerator$Type.RESORT_TRANSPARENCY) {
                ChunkCompileTaskGenerator chunkCompileTaskGenerator3 = a;
                chunkCompileTaskGenerator = chunkCompileTaskGenerator3;
                chunkCompileTaskGenerator3.getRenderChunk().resortTransparency(a6, a7, a8, a);
            } else {
                if (a3 == ChunkCompileTaskGenerator$Type.REBUILD_CHUNK) {
                    a.getRenderChunk().rebuildChunk(a6, a7, a8, a);
                }
                chunkCompileTaskGenerator = a;
            }
            chunkCompileTaskGenerator.getLock().lock();
            try {
                if (a.getStatus() == ChunkCompileTaskGenerator$Status.COMPILING) break block20;
                if (!a.isFinished()) {
                    LOGGER.warn(new StringBuilder().insert(0, "Chunk render task was ").append((Object)a.getStatus()).append(" when I expected it to be compiling; aborting task").toString());
                }
                a4.processTask(a);
                a.getLock().unlock();
                return;
            }
            catch (Throwable throwable) {
                a.getLock().unlock();
                throw throwable;
            }
        }
        a.setStatus(ChunkCompileTaskGenerator$Status.DONE);
        ChunkCompileTaskGenerator chunkCompileTaskGenerator = a;
        chunkCompileTaskGenerator.getLock().unlock();
        CompiledChunk a9 = chunkCompileTaskGenerator.getCompiledChunk();
        ArrayList a10 = Lists.newArrayList();
        if (a3 == ChunkCompileTaskGenerator$Type.RESORT_TRANSPARENCY) {
            int n;
            listenableFuture = EnumWorldBlockLayer.values();
            int n2 = ((EnumWorldBlockLayer[])listenableFuture).length;
            int n3 = n = 0;
            while (n3 < n2) {
                ListenableFuture a11 = listenableFuture[n];
                if (a9.isLayerStarted((EnumWorldBlockLayer)a11)) {
                    ListenableFuture listenableFuture2 = a11;
                    a10.add(a4.chunkRenderDispatcher.uploadChunk((EnumWorldBlockLayer)listenableFuture2, a.getRegionRenderCacheBuilder().getWorldRendererByLayer((EnumWorldBlockLayer)listenableFuture2), a.getRenderChunk(), a9));
                }
                n3 = ++n;
            }
        } else if (a3 == ChunkCompileTaskGenerator$Type.REBUILD_CHUNK) {
            a10.add(a4.chunkRenderDispatcher.uploadChunk(EnumWorldBlockLayer.TRANSLUCENT, a.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT), a.getRenderChunk(), a9));
        }
        listenableFuture = Futures.allAsList((Iterable)a10);
        a.addFinishRunnable(new ChunkRenderWorker$1(a4, (ListenableFuture)a2));
        Futures.addCallback((ListenableFuture)a2, (FutureCallback)new ChunkRenderWorker$2(a4, a, a9));
    }

    public static void access$000(ChunkRenderWorker a, ChunkCompileTaskGenerator a2) {
        a.processTask(a2);
    }
}

