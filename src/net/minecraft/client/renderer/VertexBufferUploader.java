/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.VertexBuffer;

public class VertexBufferUploader
extends WorldVertexBufferUploader {
    private VertexBuffer vertexBuffer = null;

    /*
     * WARNING - void declaration
     */
    @Override
    public void draw(WorldRenderer worldRenderer) {
        void a;
        a.method161();
        this.vertexBuffer.bufferData(a.getByteBuffer());
    }

    public void setVertexBuffer(VertexBuffer a) {
        a.vertexBuffer = a;
    }

    public VertexBufferUploader() {
        VertexBufferUploader a;
    }
}

