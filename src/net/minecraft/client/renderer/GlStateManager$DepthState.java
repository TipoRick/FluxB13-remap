/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.GlStateManager$BooleanState;
import org.yaml.snakeyaml.constructor.Constructor$1;

public class GlStateManager$DepthState {
    public boolean maskEnabled;
    public GlStateManager$BooleanState depthTest;
    public int depthFunc;

    public GlStateManager$DepthState(Constructor.1 a) {
        a2();
        GlStateManager$DepthState a2;
    }

    private GlStateManager$DepthState() {
        GlStateManager$DepthState a;
        GlStateManager$DepthState glStateManager$DepthState = a;
        GlStateManager$DepthState glStateManager$DepthState2 = a;
        glStateManager$DepthState2.depthTest = new GlStateManager$BooleanState(2929);
        glStateManager$DepthState.maskEnabled = true;
        glStateManager$DepthState.depthFunc = 513;
    }
}

