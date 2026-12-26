/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.GlStateManager$BooleanState;
import org.yaml.snakeyaml.constructor.Constructor$1;

public class GlStateManager$FogState {
    public float field_179048_c;
    public float field_179045_d;
    public float field_179046_e;
    public int field_179047_b;
    public GlStateManager$BooleanState field_179049_a;

    public GlStateManager$FogState(Constructor$1 a) {
        a2();
        GlStateManager$FogState a2;
    }

    private GlStateManager$FogState() {
        GlStateManager$FogState a;
        GlStateManager$FogState glStateManager$FogState = a;
        GlStateManager$FogState glStateManager$FogState2 = a;
        GlStateManager$FogState glStateManager$FogState3 = a;
        glStateManager$FogState3.field_179049_a = new GlStateManager$BooleanState(2912);
        glStateManager$FogState2.field_179047_b = 2048;
        glStateManager$FogState2.field_179048_c = 1.0f;
        glStateManager$FogState.field_179046_e = 0.0f;
        glStateManager$FogState.field_179045_d = 1.0f;
    }
}

