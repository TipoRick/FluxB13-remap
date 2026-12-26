/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;

public final class CompiledChunk$1
extends CompiledChunk {
    public CompiledChunk$1() {
        CompiledChunk$1 a;
    }

    @Override
    public void setLayerUsed(EnumWorldBlockLayer a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void setLayerStarted(EnumWorldBlockLayer a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean isVisible(EnumFacing a, EnumFacing a2) {
        return false;
    }
}

