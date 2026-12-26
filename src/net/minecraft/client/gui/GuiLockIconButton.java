/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiLockIconButton$Icon;
import net.minecraft.client.renderer.GlStateManager;

public class GuiLockIconButton
extends GuiButton {
    private boolean field_175231_o = false;

    public boolean func_175230_c() {
        GuiLockIconButton a;
        return a.field_175231_o;
    }

    /*
     * WARNING - void declaration
     */
    public GuiLockIconButton(int n, int n2, int n3) {
        super((int)a3, (int)a2, (int)a, 20, 20, "");
        void a;
        void a2;
        void a3;
        GuiLockIconButton a4;
    }

    public void func_175229_b(boolean a) {
        a.field_175231_o = a;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void drawButton(Minecraft a, int a, int a) {
        block12: {
            if (!a.visible) break block12;
            a.getTextureManager().deleteTexture(GuiButton.buttonTextures);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (a < a.height || a < a.field_175231_o) ** GOTO lbl-1000
            v0 = a;
            if (a >= v0.height + v0.yPosition) ** GOTO lbl-1000
            v1 = a;
            if (a < v1.field_175231_o + v1.xPosition) {
                v2 = true;
            } else lbl-1000:
            // 3 sources

            {
                v2 = false;
            }
            a = v2;
            if (a.field_175231_o) {
                if (!a.enabled) {
                    var5_5 = GuiLockIconButton$Icon.UNLOCKED;
                    v3 = a;
                } else if (a) {
                    a = GuiLockIconButton$Icon.LOCKED;
                    v3 = a;
                } else {
                    a = GuiLockIconButton$Icon.UNLOCKED_DISABLED;
                    v3 = a;
                }
            } else if (!a.enabled) {
                a = GuiLockIconButton$Icon.UNLOCKED_HOVER;
                v3 = a;
            } else if (a) {
                a = GuiLockIconButton$Icon.LOCKED_DISABLED;
                v3 = a;
            } else {
                a = GuiLockIconButton$Icon.LOCKED_HOVER;
                v3 = a;
            }
            v4 = a;
            v5 = a;
            v3.method2949(v4.height, (int)v4.field_175231_o, a.func_178910_a(), a.func_178912_b(), v5.yPosition, v5.xPosition);
        }
    }
}

