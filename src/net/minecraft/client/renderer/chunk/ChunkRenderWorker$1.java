/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ListenableFuture
 */
package net.minecraft.client.renderer.chunk;

import com.google.common.util.concurrent.ListenableFuture;
import net.minecraft.client.renderer.chunk.ChunkRenderWorker;

public class ChunkRenderWorker$1
implements Runnable {
    public final ListenableFuture field_178480_a;
    public final ChunkRenderWorker field_178479_b;

    /*
     * WARNING - void declaration
     */
    public ChunkRenderWorker$1(ChunkRenderWorker chunkRenderWorker, ListenableFuture listenableFuture) {
        ChunkRenderWorker$1 a;
        void a2;
        a.field_178479_b = a2;
        a.field_178480_a = listenableFuture;
    }

    @Override
    public void run() {
        ChunkRenderWorker$1 a;
        a.field_178480_a.cancel(false);
    }
}

