/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator$Status;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator$Type;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;

public class ChunkCompileTaskGenerator {
    private final ChunkCompileTaskGenerator$Type type;
    private boolean finished;
    private final RenderChunk renderChunk;
    private RegionRenderCacheBuilder regionRenderCacheBuilder;
    private ChunkCompileTaskGenerator$Status status;
    private final ReentrantLock lock;
    private final List listFinishRunnables;
    private CompiledChunk compiledChunk;

    public boolean isFinished() {
        ChunkCompileTaskGenerator a;
        return a.finished;
    }

    public ReentrantLock getLock() {
        ChunkCompileTaskGenerator a;
        return a.lock;
    }

    /*
     * WARNING - void declaration
     */
    public ChunkCompileTaskGenerator(RenderChunk renderChunk, ChunkCompileTaskGenerator$Type chunkCompileTaskGenerator$Type) {
        void a;
        ChunkCompileTaskGenerator a2;
        ChunkCompileTaskGenerator chunkCompileTaskGenerator = a2;
        ChunkCompileTaskGenerator chunkCompileTaskGenerator2 = a2;
        a2.lock = new ReentrantLock();
        chunkCompileTaskGenerator2.listFinishRunnables = Lists.newArrayList();
        a2.status = ChunkCompileTaskGenerator$Status.UPLOADING;
        chunkCompileTaskGenerator.renderChunk = a;
        chunkCompileTaskGenerator.type = chunkCompileTaskGenerator$Type;
    }

    public void addFinishRunnable(Runnable a) {
        ChunkCompileTaskGenerator a2;
        a2.lock.lock();
        try {
            ChunkCompileTaskGenerator chunkCompileTaskGenerator = a2;
            chunkCompileTaskGenerator.listFinishRunnables.add(a);
            if (chunkCompileTaskGenerator.finished) {
                a.run();
            }
            return;
        }
        finally {
            a2.lock.unlock();
        }
    }

    public RenderChunk getRenderChunk() {
        ChunkCompileTaskGenerator a;
        return a.renderChunk;
    }

    public RegionRenderCacheBuilder getRegionRenderCacheBuilder() {
        ChunkCompileTaskGenerator a;
        return a.regionRenderCacheBuilder;
    }

    public void setCompiledChunk(CompiledChunk a) {
        a.compiledChunk = a;
    }

    public ChunkCompileTaskGenerator$Type getType() {
        ChunkCompileTaskGenerator a;
        return a.type;
    }

    public CompiledChunk getCompiledChunk() {
        ChunkCompileTaskGenerator a;
        return a.compiledChunk;
    }

    public void setStatus(ChunkCompileTaskGenerator$Status a) {
        ChunkCompileTaskGenerator a2;
        a2.lock.lock();
        try {
            a2.status = a;
            return;
        }
        finally {
            a2.lock.unlock();
        }
    }

    public static String method2891(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3;
        int cfr_ignored_0 = 5 << 3 ^ 2;
        int n5 = 5 << 4;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public ChunkCompileTaskGenerator$Status getStatus() {
        ChunkCompileTaskGenerator a;
        return a.status;
    }

    public void finish() {
        ChunkCompileTaskGenerator a;
        a.lock.lock();
        try {
            if (a.type == ChunkCompileTaskGenerator$Type.RESORT_TRANSPARENCY && a.status != ChunkCompileTaskGenerator$Status.PENDING) {
                a.renderChunk.setNeedsUpdate(true);
            }
            a.finished = true;
            a.status = ChunkCompileTaskGenerator$Status.PENDING;
            Iterator iterator = a.listFinishRunnables.iterator();
            while (iterator.hasNext()) {
                ((Runnable)iterator.next()).run();
            }
            return;
        }
        finally {
            a.lock.unlock();
        }
    }

    public void setRegionRenderCacheBuilder(RegionRenderCacheBuilder a) {
        a.regionRenderCacheBuilder = a;
    }
}

