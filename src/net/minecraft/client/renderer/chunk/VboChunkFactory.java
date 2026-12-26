/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class VboChunkFactory
implements IRenderChunkFactory {
    @Override
    public RenderChunk makeRenderChunk(World a, RenderGlobal a2, BlockPos a3, int a4) {
        return new RenderChunk(a, a2, a3, a4);
    }

    public VboChunkFactory() {
        VboChunkFactory a;
    }
}

