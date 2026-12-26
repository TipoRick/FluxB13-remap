/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.EnumWorldBlockLayer;

public class ChunkRenderDispatcher$3
implements Runnable {
    public final CompiledChunk field_178530_d;
    public final EnumWorldBlockLayer field_178534_a;
    public final ChunkRenderDispatcher field_178531_e;
    public final RenderChunk field_178533_c;
    public final WorldRenderer field_178532_b;

    @Override
    public void run() {
        ChunkRenderDispatcher$3 a;
        ChunkRenderDispatcher$3 chunkRenderDispatcher$3 = a;
        ChunkRenderDispatcher$3 chunkRenderDispatcher$32 = a;
        chunkRenderDispatcher$3.field_178531_e.uploadChunk(chunkRenderDispatcher$3.field_178534_a, chunkRenderDispatcher$32.field_178532_b, chunkRenderDispatcher$32.field_178533_c, a.field_178530_d);
    }

    /*
     * WARNING - void declaration
     */
    public ChunkRenderDispatcher$3(ChunkRenderDispatcher chunkRenderDispatcher, EnumWorldBlockLayer enumWorldBlockLayer, WorldRenderer worldRenderer, RenderChunk renderChunk, CompiledChunk compiledChunk) {
        void a;
        ChunkRenderDispatcher$3 a2;
        ChunkRenderDispatcher$3 chunkRenderDispatcher$3 = a2;
        a2.field_178531_e = a;
        chunkRenderDispatcher$3.field_178534_a = enumWorldBlockLayer;
        chunkRenderDispatcher$3.field_178532_b = worldRenderer;
        a2.field_178533_c = renderChunk;
        a2.field_178530_d = compiledChunk;
    }
}

