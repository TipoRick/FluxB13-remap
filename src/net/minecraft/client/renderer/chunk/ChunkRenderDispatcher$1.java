/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;

public class ChunkRenderDispatcher$1
implements Runnable {
    public final ChunkRenderDispatcher field_178526_b;
    public final ChunkCompileTaskGenerator field_178527_a;

    @Override
    public void run() {
        ChunkRenderDispatcher$1 a;
        ChunkRenderDispatcher.access$000(a.field_178526_b).remove(a.field_178527_a);
    }

    /*
     * WARNING - void declaration
     */
    public ChunkRenderDispatcher$1(ChunkRenderDispatcher chunkRenderDispatcher, ChunkCompileTaskGenerator chunkCompileTaskGenerator) {
        ChunkRenderDispatcher$1 a;
        void a2;
        a.field_178526_b = a2;
        a.field_178527_a = chunkCompileTaskGenerator;
    }
}

