/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListenableFutureTask
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.VertexBufferUploader;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher$1;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher$2;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher$3;
import net.minecraft.client.renderer.chunk.ChunkRenderWorker;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.ListedRenderChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.util.EnumWorldBlockLayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class ChunkRenderDispatcher {
    private final BlockingQueue queueChunkUpdates;
    private static final Logger logger;
    private final WorldVertexBufferUploader worldVertexUploader;
    private final List listThreadedWorkers;
    private final VertexBufferUploader vertexUploader;
    private final ChunkRenderWorker renderWorker;
    private static final ThreadFactory threadFactory;
    private final BlockingQueue queueFreeRenderBuilders;
    private final Queue queueChunkUploads;

    public ChunkRenderDispatcher() {
        ChunkRenderDispatcher a;
        while (!a.queueFreeRenderBuilders.isEmpty()) {
            ChunkCompileTaskGenerator a2 = (ChunkCompileTaskGenerator)a.queueFreeRenderBuilders.poll();
            if (a2 == null) continue;
            a2.finish();
        }
    }

    public ChunkCompileTaskGenerator getNextChunkUpdate() throws InterruptedException {
        ChunkRenderDispatcher a;
        return (ChunkCompileTaskGenerator)a.queueFreeRenderBuilders.take();
    }

    /*
     * Exception decompiling
     */
    public boolean updateChunkLater(RenderChunk a) {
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

    private void uploadVertexBuffer(WorldRenderer a, VertexBuffer a2) {
        ChunkRenderDispatcher a3;
        ChunkRenderDispatcher chunkRenderDispatcher = a3;
        chunkRenderDispatcher.vertexUploader.setVertexBuffer(a2);
        chunkRenderDispatcher.vertexUploader.draw(a);
    }

    private void uploadDisplayList(WorldRenderer a, int a2, RenderChunk a3) {
        ChunkRenderDispatcher a4;
        GL11.glNewList((int)a2, (int)4864);
        GlStateManager.disableRescaleNormal();
        a3.stopCompileTask();
        a4.worldVertexUploader.draw(a);
        GlStateManager.pushMatrix();
        GL11.glEndList();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean runChunkUploads(long a) {
        boolean a2;
        block5: {
            long a3;
            a2 = false;
            do {
                ChunkRenderDispatcher a4;
                boolean a5 = false;
                Queue queue = a4.queueChunkUploads;
                synchronized (queue) {
                    if (!a4.queueChunkUploads.isEmpty()) {
                        ((ListenableFutureTask)a4.queueChunkUploads.poll()).run();
                        a5 = true;
                        a2 = true;
                    }
                }
                if (a == 0L) break block5;
                if (a5) continue;
                return a2;
            } while ((a3 = a - System.nanoTime()) >= 0L);
            return a2;
        }
        return a2;
    }

    public static void stopChunkUpdates() {
        logger = LogManager.getLogger();
        threadFactory = new ThreadFactoryBuilder().setNameFormat("Chunk Batcher %d").setDaemon(true).build();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean updateChunkNow(RenderChunk a) {
        a.getLockCompileTask().lock();
        try {
            ChunkRenderDispatcher a2;
            ChunkCompileTaskGenerator a3 = a.makeCompileTaskChunk();
            if (a3 == null) {
                boolean a4 = true;
                boolean bl = true;
                return bl;
            }
            a3.addFinishRunnable(new ChunkRenderDispatcher$1(a2, a3));
            boolean a5 = a2.queueFreeRenderBuilders.offer(a3);
            return a5;
        }
        finally {
            a.getLockCompileTask().unlock();
        }
    }

    public void freeRenderBuilder(RegionRenderCacheBuilder a) {
        ChunkRenderDispatcher a2;
        a2.queueChunkUpdates.add(a);
    }

    public static BlockingQueue access$000(ChunkRenderDispatcher a) {
        return a.queueFreeRenderBuilders;
    }

    public String getDebugInfo() {
        ChunkRenderDispatcher a;
        Object[] objectArray = new Object[3];
        objectArray[0] = a.queueFreeRenderBuilders.size();
        objectArray[1] = a.queueChunkUploads.size();
        objectArray[2] = a.queueChunkUpdates.size();
        return String.format("pC: %03d, pU: %1d, aB: %1d", objectArray);
    }

    public RegionRenderCacheBuilder allocateRenderBuilder() throws InterruptedException {
        ChunkRenderDispatcher a;
        return (RegionRenderCacheBuilder)a.queueChunkUpdates.take();
    }

    public void clearChunkUpdates() {
        ArrayList a;
        ChunkRenderDispatcher a2;
        ChunkRenderDispatcher chunkRenderDispatcher = a2;
        ChunkRenderDispatcher chunkRenderDispatcher2 = chunkRenderDispatcher;
        chunkRenderDispatcher();
        while (chunkRenderDispatcher2.runChunkUploads(0L)) {
            chunkRenderDispatcher2 = a2;
        }
        ArrayList arrayList = a = Lists.newArrayList();
        while (true) {
            if (arrayList.size() == 5) break;
            try {
                a.add(a2.allocateRenderBuilder());
                arrayList = a;
            }
            catch (InterruptedException interruptedException) {
                arrayList = a;
            }
        }
        a2.queueChunkUpdates.addAll(a);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public boolean updateTransparencyLater(RenderChunk a) {
        a.getLockCompileTask().lock();
        try {
            ChunkRenderDispatcher a2;
            void a3;
            ChunkCompileTaskGenerator chunkCompileTaskGenerator = a.makeCompileTaskTransparency();
            a3.addFinishRunnable(new ChunkRenderDispatcher$2(a2, (ChunkCompileTaskGenerator)a3));
            boolean a4 = a2.queueFreeRenderBuilders.offer(a3);
            if (!a4) {
                a3.finish();
            }
            boolean a5 = a4;
            return a5;
        }
        finally {
            a.getLockCompileTask().unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ListenableFuture uploadChunk(EnumWorldBlockLayer a, WorldRenderer a2, RenderChunk a3, CompiledChunk a4) {
        ChunkRenderDispatcher a5;
        if (Minecraft.getMinecraft().isGuiEnabled()) {
            WorldRenderer worldRenderer;
            if (OpenGlHelper.areShadersSupported()) {
                WorldRenderer worldRenderer2 = a2;
                worldRenderer = worldRenderer2;
                a5.uploadVertexBuffer(worldRenderer2, a3.getVertexBufferByLayer(a.ordinal()));
            } else {
                a5.uploadDisplayList(a2, ((ListedRenderChunk)a3).getDisplayList(a, a4), a3);
                worldRenderer = a2;
            }
            worldRenderer.putPosition(0.0, 0.0, 0.0);
            return Futures.immediateFuture(null);
        }
        ListenableFutureTask a6 = ListenableFutureTask.create((Runnable)new ChunkRenderDispatcher$3(a5, a, a2, a3, a4), null);
        Queue queue = a5.queueChunkUploads;
        synchronized (queue) {
            a5.queueChunkUploads.add(a6);
            return a6;
        }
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
}

