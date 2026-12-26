/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

import java.util.Arrays;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class BreakingFour
extends BakedQuad {
    private final TextureAtlasSprite texture;

    private void remapQuad() {
        int a;
        int n = a = 0;
        while (true) {
            BreakingFour a2;
            if (n >= 4) break;
            a2.remapVert(a++);
            n = a;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void remapVert(int a) {
        BreakingFour a2;
        int a3 = 7 * a;
        BreakingFour breakingFour = a2;
        float a4 = Float.intBitsToFloat(breakingFour.vertexData[a3]);
        float a5 = Float.intBitsToFloat(breakingFour.vertexData[a3 + 1]);
        float a6 = Float.intBitsToFloat(breakingFour.vertexData[a3 + 2]);
        float a7 = 0.0f;
        float a8 = 0.0f;
        switch (a2.face) {
            case SOUTH: {
                a7 = a4 * 16.0f;
                a8 = (1.0f - a6) * 16.0f;
                BreakingFour breakingFour2 = a2;
                break;
            }
            case DOWN: {
                a7 = a4 * 16.0f;
                a8 = a6 * 16.0f;
                BreakingFour breakingFour2 = a2;
                break;
            }
            case WEST: {
                a7 = (1.0f - a4) * 16.0f;
                a8 = (1.0f - a5) * 16.0f;
                BreakingFour breakingFour2 = a2;
                break;
            }
            case NORTH: {
                a7 = a4 * 16.0f;
                a8 = (1.0f - a5) * 16.0f;
                BreakingFour breakingFour2 = a2;
                break;
            }
            case UP: {
                a7 = a6 * 16.0f;
                a8 = (1.0f - a5) * 16.0f;
                BreakingFour breakingFour2 = a2;
                break;
            }
            case EAST: {
                a7 = (1.0f - a6) * 16.0f;
                a8 = (1.0f - a5) * 16.0f;
            }
            default: {
                BreakingFour breakingFour2 = a2;
            }
        }
        breakingFour2.vertexData[a3 + 4] = Float.floatToRawIntBits(a2.texture.getInterpolatedU(a7));
        a2.vertexData[a3 + 4 + 1] = Float.floatToRawIntBits(a2.texture.getInterpolatedV(a8));
    }

    public BreakingFour(BakedQuad a, TextureAtlasSprite a2) {
        super(Arrays.copyOf(a.getVertexData(), a.getVertexData().length), a.tintIndex, FaceBakery.getFacingFromVertexData(a.getVertexData()));
        BreakingFour a3;
        a3.texture = a2;
        a3.remapQuad();
    }
}

