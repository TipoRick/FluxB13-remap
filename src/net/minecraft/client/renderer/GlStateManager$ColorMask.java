/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import org.yaml.snakeyaml.constructor.Constructor$1;

public class GlStateManager$ColorMask {
    public boolean red;
    public boolean green;
    public boolean blue;
    public boolean alpha;

    public GlStateManager$ColorMask(Constructor$1 a) {
        a2();
        GlStateManager$ColorMask a2;
    }

    private GlStateManager$ColorMask() {
        GlStateManager$ColorMask a;
        GlStateManager$ColorMask glStateManager$ColorMask = a;
        GlStateManager$ColorMask glStateManager$ColorMask2 = a;
        glStateManager$ColorMask2.green = true;
        glStateManager$ColorMask2.red = true;
        glStateManager$ColorMask.blue = true;
        glStateManager$ColorMask.alpha = true;
    }
}

