/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;

public class ChunkRenderDispatcher$2
implements Runnable {
    public final ChunkCompileTaskGenerator field_178529_a;
    public final ChunkRenderDispatcher field_178528_b;

    @Override
    public void run() {
        ChunkRenderDispatcher$2 a;
        ChunkRenderDispatcher.access$000(a.field_178528_b).remove(a.field_178529_a);
    }

    /*
     * WARNING - void declaration
     */
    public ChunkRenderDispatcher$2(ChunkRenderDispatcher chunkRenderDispatcher, ChunkCompileTaskGenerator chunkCompileTaskGenerator) {
        ChunkRenderDispatcher$2 a;
        void a2;
        a.field_178528_b = a2;
        a.field_178529_a = chunkCompileTaskGenerator;
    }
}

