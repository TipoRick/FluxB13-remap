/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

public class GlStateManager$Color {
    public float red;
    public float green;
    public float blue;
    public float alpha;

    public GlStateManager$Color() {
        GlStateManager$Color a;
        GlStateManager$Color glStateManager$Color = a;
        GlStateManager$Color glStateManager$Color2 = a;
        glStateManager$Color2.blue = 1.0f;
        glStateManager$Color2.green = 1.0f;
        glStateManager$Color.alpha = 1.0f;
        glStateManager$Color.red = 1.0f;
    }

    /*
     * WARNING - void declaration
     */
    public GlStateManager$Color(float f, float f2, float f3, float f4) {
        void a;
        void a2;
        void a3;
        GlStateManager$Color a4;
        GlStateManager$Color glStateManager$Color = a4;
        GlStateManager$Color glStateManager$Color2 = a4;
        GlStateManager$Color glStateManager$Color3 = a4;
        GlStateManager$Color glStateManager$Color4 = a4;
        glStateManager$Color4.blue = 1.0f;
        glStateManager$Color4.green = 1.0f;
        glStateManager$Color3.alpha = 1.0f;
        glStateManager$Color3.red = 1.0f;
        glStateManager$Color2.blue = a3;
        glStateManager$Color2.green = a2;
        glStateManager$Color.alpha = a;
        glStateManager$Color.red = f4;
    }
}

