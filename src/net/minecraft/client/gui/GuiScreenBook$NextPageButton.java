/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.renderer.GlStateManager;

public class GuiScreenBook$NextPageButton
extends GuiButton {
    private final boolean field_146151_o;

    /*
     * WARNING - void declaration
     */
    public GuiScreenBook$NextPageButton(int n, int n2, int n3, boolean bl) {
        super((int)a3, (int)a2, (int)a, 23, 13, "");
        void a;
        void a2;
        void a3;
        GuiScreenBook$NextPageButton a4;
        a4.field_146151_o = bl;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void drawButton(Minecraft a, int a, int a) {
        block4: {
            if (!a.visible) break block4;
            if (a < a.height || a < a.field_146151_o) ** GOTO lbl-1000
            v0 = a;
            if (a >= v0.height + v0.yPosition) ** GOTO lbl-1000
            v1 = a;
            if (a < v1.field_146151_o + v1.xPosition) {
                v2 = true;
            } else lbl-1000:
            // 3 sources

            {
                v2 = false;
            }
            a = v2;
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            a.getTextureManager().deleteTexture(GuiScreenBook.access$000());
            a = 0;
            a = 192;
            if (a) {
                a += 23;
            }
            if (!a.field_146151_o) {
                a += 13;
            }
            v3 = a;
            v3.method2949(v3.height, (int)v3.field_146151_o, a, a, 23, 13);
        }
    }
}

