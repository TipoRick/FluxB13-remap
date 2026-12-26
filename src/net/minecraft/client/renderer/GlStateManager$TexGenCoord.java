/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.GlStateManager$BooleanState;

public class GlStateManager$TexGenCoord {
    public GlStateManager$BooleanState field_179067_a;
    public int field_179065_b;
    public int field_179066_c;

    /*
     * WARNING - void declaration
     */
    public GlStateManager$TexGenCoord(int n, int n2) {
        void a;
        GlStateManager$TexGenCoord a2;
        GlStateManager$TexGenCoord glStateManager$TexGenCoord = a2;
        glStateManager$TexGenCoord.field_179066_c = -1;
        glStateManager$TexGenCoord.field_179065_b = n;
        GlStateManager$TexGenCoord glStateManager$TexGenCoord2 = a2;
        glStateManager$TexGenCoord.field_179067_a = new GlStateManager$BooleanState((int)a);
    }
}

