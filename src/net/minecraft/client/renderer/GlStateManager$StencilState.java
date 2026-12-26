/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.GlStateManager$StencilFunc;
import org.yaml.snakeyaml.constructor.Constructor$1;

public class GlStateManager$StencilState {
    public int field_179076_b;
    public int field_179077_c;
    public GlStateManager$StencilFunc field_179078_a;
    public int field_179074_d;
    public int field_179075_e;

    public GlStateManager$StencilState(Constructor$1 a) {
        a2();
        GlStateManager$StencilState a2;
    }

    private GlStateManager$StencilState() {
        GlStateManager$StencilState a;
        GlStateManager$StencilState glStateManager$StencilState = a;
        glStateManager$StencilState.field_179078_a = new GlStateManager$StencilFunc(null);
        GlStateManager$StencilState glStateManager$StencilState2 = a;
        GlStateManager$StencilState glStateManager$StencilState3 = a;
        glStateManager$StencilState3.field_179077_c = -1;
        glStateManager$StencilState3.field_179076_b = 7680;
        glStateManager$StencilState2.field_179075_e = 7680;
        glStateManager$StencilState2.field_179074_d = 7680;
    }
}

