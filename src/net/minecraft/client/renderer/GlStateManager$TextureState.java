/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.GlStateManager$BooleanState;
import org.yaml.snakeyaml.constructor.Constructor$1;

public class GlStateManager$TextureState {
    public int textureName;
    public GlStateManager$BooleanState texture2DState;

    private GlStateManager$TextureState() {
        GlStateManager$TextureState a;
        GlStateManager$TextureState glStateManager$TextureState = a;
        a.texture2DState = new GlStateManager$BooleanState(3058);
        a.textureName = 5379;
    }

    public GlStateManager$TextureState(Constructor$1 a) {
        a2();
        GlStateManager$TextureState a2;
    }
}

