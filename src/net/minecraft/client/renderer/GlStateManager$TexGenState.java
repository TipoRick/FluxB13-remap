/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.GlStateManager$TexGenCoord;
import org.yaml.snakeyaml.constructor.Constructor$1;

public class GlStateManager$TexGenState {
    public GlStateManager$TexGenCoord field_179064_a;
    public GlStateManager$TexGenCoord field_179062_b;
    public GlStateManager$TexGenCoord field_179063_c;
    public GlStateManager$TexGenCoord field_179061_d;

    private GlStateManager$TexGenState() {
        GlStateManager$TexGenState a;
        GlStateManager$TexGenState glStateManager$TexGenState = a;
        a.field_179063_c = new GlStateManager$TexGenCoord(8192, 3168);
        GlStateManager$TexGenState glStateManager$TexGenState2 = a;
        glStateManager$TexGenState.field_179062_b = new GlStateManager$TexGenCoord(8193, 3169);
        GlStateManager$TexGenState glStateManager$TexGenState3 = a;
        a.field_179061_d = new GlStateManager$TexGenCoord(8194, 3170);
        GlStateManager$TexGenState glStateManager$TexGenState4 = a;
        a.field_179064_a = new GlStateManager$TexGenCoord(8195, 3171);
    }

    public GlStateManager$TexGenState(Constructor$1 a) {
        a2();
        GlStateManager$TexGenState a2;
    }
}

