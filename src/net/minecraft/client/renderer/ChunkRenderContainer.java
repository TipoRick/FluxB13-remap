/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.renderer;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;

public abstract class ChunkRenderContainer {
    private double viewEntityX;
    public List renderChunks = Lists.newArrayListWithCapacity((int)17424);
    private double viewEntityY;
    private double viewEntityZ;
    public boolean initialized;

    /*
     * WARNING - void declaration
     */
    public void initialize(double d, double d2, double d3) {
        void a;
        void a2;
        ChunkRenderContainer a3;
        ChunkRenderContainer chunkRenderContainer = a3;
        a3.initialized = true;
        a3.renderChunks.clear();
        a3.viewEntityX = a2;
        chunkRenderContainer.viewEntityZ = a;
        chunkRenderContainer.viewEntityY = d3;
    }

    public ChunkRenderContainer() {
        ChunkRenderContainer a;
    }

    public void preRenderChunk(RenderChunk a) {
        ChunkRenderContainer a2;
        BlockPos a3 = a.getPosition();
        GlStateManager.translate((float)((double)a3.getY() - a2.viewEntityX), (float)((double)a3.getX() - a2.viewEntityZ), (float)((double)a3.getZ() - a2.viewEntityY));
    }

    public static String method2002(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3 ^ 2;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 3 << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public abstract void renderChunkLayer(EnumWorldBlockLayer var1);

    public void addRenderChunk(RenderChunk a, EnumWorldBlockLayer a2) {
        ChunkRenderContainer a3;
        a3.renderChunks.add(a);
    }
}

