/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.renderer.GlStateManager;

public class GuiMerchant$MerchantButton
extends GuiButton {
    private final boolean field_146157_o;

    /*
     * WARNING - void declaration
     */
    public GuiMerchant$MerchantButton(int n, int n2, int n3, boolean bl) {
        super((int)a3, (int)a2, (int)a, 12, 19, "");
        void a;
        void a2;
        void a3;
        GuiMerchant$MerchantButton a4;
        a4.field_146157_o = bl;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void drawButton(Minecraft a, int a, int a) {
        block6: {
            if (!a.visible) break block6;
            a.getTextureManager().deleteTexture(GuiMerchant.access$000());
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (a < a.height || a < a.field_146157_o) ** GOTO lbl-1000
            v0 = a;
            if (a >= v0.height + v0.yPosition) ** GOTO lbl-1000
            v1 = a;
            if (a < v1.field_146157_o + v1.xPosition) {
                v2 = true;
            } else lbl-1000:
            // 3 sources

            {
                v2 = false;
            }
            a = v2;
            a = 0;
            a = 176;
            if (!a.enabled) {
                a += a.yPosition * 2;
                v3 = a;
            } else {
                if (a) {
                    a += a.yPosition;
                }
                v3 = a;
            }
            if (!v3.field_146157_o) {
                a += a.xPosition;
            }
            v4 = a;
            v5 = a;
            v4.method2949(v4.height, (int)v4.field_146157_o, a, a, v5.yPosition, v5.xPosition);
        }
    }
}

