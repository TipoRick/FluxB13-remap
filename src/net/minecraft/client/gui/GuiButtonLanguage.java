/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;

public class GuiButtonLanguage
extends GuiButton {
    /*
     * Unable to fully structure code
     */
    @Override
    public void drawButton(Minecraft a, int a, int a) {
        block3: {
            if (!a.visible) break block3;
            a.getTextureManager().deleteTexture(GuiButton.buttonTextures);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (a < a.height || a < a.id) ** GOTO lbl-1000
            v0 = a;
            if (a >= v0.height + v0.yPosition) ** GOTO lbl-1000
            v1 = a;
            if (a < v1.id + v1.xPosition) {
                v2 = true;
            } else lbl-1000:
            // 3 sources

            {
                v2 = false;
            }
            a = v2;
            a = 106;
            if (a) {
                a += a.xPosition;
            }
            v3 = a;
            v4 = a;
            v3.method2949(v3.height, v3.id, 0, a, v4.yPosition, v4.xPosition);
        }
    }

    public GuiButtonLanguage(int a, int a2, int a3) {
        super(a, a2, a3, 20, 20, "");
        GuiButtonLanguage a4;
    }
}

