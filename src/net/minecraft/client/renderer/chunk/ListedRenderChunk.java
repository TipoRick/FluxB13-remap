/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class ListedRenderChunk
extends RenderChunk {
    private final int baseDisplayList = GLAllocation.generateDisplayLists(EnumWorldBlockLayer.values().length);

    public ListedRenderChunk(World a, RenderGlobal a2, BlockPos a3, int a4) {
        super(a, a2, a3, a4);
        ListedRenderChunk a5;
    }

    @Override
    public void deleteGlResources() {
        ListedRenderChunk a;
        ListedRenderChunk listedRenderChunk = a;
        super.method909();
        GLAllocation.deleteDisplayLists(listedRenderChunk.baseDisplayList, EnumWorldBlockLayer.values().length);
    }

    public int getDisplayList(EnumWorldBlockLayer a, CompiledChunk a2) {
        if (!a2.isLayerEmpty(a)) {
            ListedRenderChunk a3;
            return a3.baseDisplayList + a.ordinal();
        }
        return -1;
    }
}

