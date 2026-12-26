/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;

public class WorldRenderer$State {
    private TextureAtlasSprite[] array;
    private final int[] stateRawBuffer;
    public final WorldRenderer field_179021_a;
    private final VertexFormat stateVertexFormat;

    /*
     * WARNING - void declaration
     */
    public WorldRenderer$State(WorldRenderer worldRenderer, int[] nArray, VertexFormat vertexFormat) {
        void a;
        void a2;
        WorldRenderer$State a3;
        WorldRenderer$State worldRenderer$State = a3;
        a3.field_179021_a = a2;
        worldRenderer$State.stateRawBuffer = a;
        worldRenderer$State.stateVertexFormat = vertexFormat;
    }

    public VertexFormat getVertexFormat() {
        WorldRenderer$State a;
        return a.stateVertexFormat;
    }

    public int[] getRawBuffer() {
        WorldRenderer$State a;
        return a.stateRawBuffer;
    }

    /*
     * WARNING - void declaration
     */
    public WorldRenderer$State(WorldRenderer worldRenderer, int[] nArray, VertexFormat vertexFormat, TextureAtlasSprite[] textureAtlasSpriteArray) {
        void a;
        void a2;
        void a3;
        WorldRenderer$State a4;
        WorldRenderer$State worldRenderer$State = a4;
        a4.field_179021_a = a3;
        a4.stateRawBuffer = a2;
        worldRenderer$State.stateVertexFormat = a;
        worldRenderer$State.array = textureAtlasSpriteArray;
    }

    public static TextureAtlasSprite[] getArray(WorldRenderer$State a) {
        return a.array;
    }

    public int getVertexCount() {
        WorldRenderer$State a;
        return a.stateRawBuffer.length / a.stateVertexFormat.getNormalOffset();
    }
}

