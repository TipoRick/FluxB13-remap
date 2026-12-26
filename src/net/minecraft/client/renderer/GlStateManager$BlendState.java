/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.GlStateManager$BooleanState;
import org.yaml.snakeyaml.constructor.Constructor$1;

public class GlStateManager$BlendState {
    public GlStateManager$BooleanState field_179213_a;
    public int srcFactor;
    public int dstFactor;
    public int srcFactorAlpha;
    public int dstFactorAlpha;

    public GlStateManager$BlendState(Constructor$1 a) {
        a2();
        GlStateManager$BlendState a2;
    }

    private GlStateManager$BlendState() {
        GlStateManager$BlendState a;
        GlStateManager$BlendState glStateManager$BlendState = a;
        GlStateManager$BlendState glStateManager$BlendState2 = a;
        GlStateManager$BlendState glStateManager$BlendState3 = a;
        glStateManager$BlendState3.field_179213_a = new GlStateManager$BooleanState(3042);
        glStateManager$BlendState2.srcFactor = 1;
        glStateManager$BlendState2.dstFactor = 0;
        glStateManager$BlendState.dstFactorAlpha = 1;
        glStateManager$BlendState.srcFactorAlpha = 0;
    }
}

