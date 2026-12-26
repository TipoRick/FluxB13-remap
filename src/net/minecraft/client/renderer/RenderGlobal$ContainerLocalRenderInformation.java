/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.util.EnumSet;
import java.util.Set;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.EnumFacing;

public class RenderGlobal$ContainerLocalRenderInformation {
    public final EnumFacing facing;
    public final RenderChunk renderChunk;
    public final RenderGlobal field_178033_e;
    public final Set setFacing;
    public final int counter;

    /*
     * WARNING - void declaration
     */
    private RenderGlobal$ContainerLocalRenderInformation(RenderGlobal renderGlobal, RenderChunk renderChunk, EnumFacing enumFacing, int n) {
        void a;
        void a2;
        void a3;
        RenderGlobal$ContainerLocalRenderInformation a4;
        RenderGlobal$ContainerLocalRenderInformation renderGlobal$ContainerLocalRenderInformation = a4;
        RenderGlobal$ContainerLocalRenderInformation renderGlobal$ContainerLocalRenderInformation2 = a4;
        a4.field_178033_e = a3;
        renderGlobal$ContainerLocalRenderInformation2.setFacing = EnumSet.noneOf(EnumFacing.class);
        renderGlobal$ContainerLocalRenderInformation2.renderChunk = a2;
        renderGlobal$ContainerLocalRenderInformation.facing = a;
        renderGlobal$ContainerLocalRenderInformation.counter = n;
    }

    public RenderGlobal$ContainerLocalRenderInformation(RenderGlobal a, RenderChunk a2, EnumFacing a3, int a4, Object a5) {
        a6(a, a2, a3, a4);
        RenderGlobal$ContainerLocalRenderInformation a6;
    }
}

