/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.FutureCallback
 */
package net.minecraft.client.renderer.chunk;

import com.google.common.util.concurrent.FutureCallback;
import java.util.List;
import java.util.concurrent.CancellationException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator$Status;
import net.minecraft.client.renderer.chunk.ChunkRenderWorker;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.crash.CrashReport;

public class ChunkRenderWorker$2
implements FutureCallback {
    public final ChunkRenderWorker field_178483_c;
    public final CompiledChunk field_178482_b;
    public final ChunkCompileTaskGenerator field_178484_a;

    /*
     * WARNING - void declaration
     */
    public void onFailure(Throwable throwable) {
        void a;
        ChunkRenderWorker$2 a2;
        ChunkRenderWorker$2 chunkRenderWorker$2 = a2;
        ChunkRenderWorker.access$000(chunkRenderWorker$2.field_178483_c, chunkRenderWorker$2.field_178484_a);
        if (!(throwable instanceof CancellationException) && !(a instanceof InterruptedException)) {
            Minecraft.getMinecraft().crashed(CrashReport.makeCrashReport((Throwable)a, "Rendering chunk"));
        }
    }

    /*
     * WARNING - void declaration
     */
    public ChunkRenderWorker$2(ChunkRenderWorker chunkRenderWorker, ChunkCompileTaskGenerator chunkCompileTaskGenerator, CompiledChunk compiledChunk) {
        ChunkRenderWorker$2 a;
        void a2;
        a.field_178483_c = a2;
        a.field_178484_a = chunkCompileTaskGenerator;
        a.field_178482_b = compiledChunk;
    }

    public void onSuccess(List list) {
        ChunkRenderWorker$2 chunkRenderWorker$2;
        ChunkRenderWorker$2 a;
        block5: {
            ChunkRenderWorker$2 chunkRenderWorker$22 = a;
            ChunkRenderWorker.access$000(this.field_178483_c, chunkRenderWorker$22.field_178484_a);
            chunkRenderWorker$22.field_178484_a.getLock().lock();
            if (a.field_178484_a.getStatus() != ChunkCompileTaskGenerator$Status.DONE) break block5;
            a.field_178484_a.setStatus(ChunkCompileTaskGenerator$Status.PENDING);
            chunkRenderWorker$2 = a;
            chunkRenderWorker$2.field_178484_a.getLock().unlock();
        }
        try {
            if (!a.field_178484_a.isFinished()) {
                ChunkRenderWorker.access$100().warn(new StringBuilder().insert(0, "Chunk render task was ").append((Object)a.field_178484_a.getStatus()).append(" when I expected it to be uploading; aborting task").toString());
            }
            return;
        }
        finally {
            a.field_178484_a.getLock().unlock();
        }
        chunkRenderWorker$2.field_178484_a.getRenderChunk().setCompiledChunk(a.field_178482_b);
    }
}

