/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer;

import java.util.Iterator;
import net.minecraft.client.renderer.ChunkRenderContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.chunk.ListedRenderChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.EnumWorldBlockLayer;
import org.lwjgl.opengl.GL11;
import today.flux.utility.SystemInfo;

public class RenderList
extends ChunkRenderContainer {
    @Override
    public void renderChunkLayer(EnumWorldBlockLayer a) {
        RenderList a2;
        if (a2.initialized) {
            Iterator iterator;
            if (a2.renderChunks.size() == 0) {
                return;
            }
            Iterator iterator2 = iterator = a2.renderChunks.iterator();
            while (iterator2.hasNext()) {
                RenderChunk a3 = (RenderChunk)iterator.next();
                ListedRenderChunk a4 = (ListedRenderChunk)a3;
                GlStateManager.disableRescaleNormal();
                iterator2 = iterator;
                a2.preRenderChunk(a3);
                ListedRenderChunk listedRenderChunk = a4;
                GL11.glCallList((int)listedRenderChunk.getDisplayList(a, listedRenderChunk.getCompiledChunk()));
                GlStateManager.pushMatrix();
            }
            if (SystemInfo.method2601()) {
                GlStateManager.disableDepth();
            }
            GlStateManager.disableBlend();
            a2.renderChunks.clear();
        }
    }

    public RenderList() {
        RenderList a;
    }
}

