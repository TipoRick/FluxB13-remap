/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class GuiBeacon$Button
extends GuiButton {
    private final int field_146144_p;
    private final int field_146143_q;
    private final ResourceLocation field_146145_o;
    private boolean field_146142_r;

    /*
     * WARNING - void declaration
     */
    public GuiBeacon$Button(int n, int n2, int n3, ResourceLocation resourceLocation, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiBeacon$Button a6;
        GuiBeacon$Button guiBeacon$Button = a6;
        super((int)a5, (int)a4, (int)a3, 22, 22, "");
        a6.field_146145_o = a2;
        guiBeacon$Button.field_146144_p = a;
        guiBeacon$Button.field_146143_q = n5;
    }

    public void func_146140_b(boolean a) {
        a.field_146142_r = a;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void drawButton(Minecraft a, int a, int a) {
        block8: {
            if (!a.visible) break block8;
            a.getTextureManager().deleteTexture(GuiBeacon.access$000());
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (a < a.height || a < a.field_146142_r) ** GOTO lbl-1000
            v0 = a;
            if (a >= v0.height + v0.yPosition) ** GOTO lbl-1000
            v1 = a;
            if (a < v1.field_146142_r + v1.xPosition) {
                v2 = true;
            } else lbl-1000:
            // 3 sources

            {
                v2 = false;
            }
            a.hovered = v2;
            a = 219;
            a = 0;
            if (!a.enabled) {
                a += a.yPosition * 2;
                v3 = a;
            } else if (a.field_146142_r) {
                a += a.yPosition * 1;
                v3 = a;
            } else {
                if (a.hovered) {
                    a += a.yPosition * 3;
                }
                v3 = a;
            }
            v4 = a;
            v5 = a;
            v3.method2949(v4.height, (int)v4.field_146142_r, a, a, v5.yPosition, v5.xPosition);
            if (!GuiBeacon.access$000().equals(a.field_146145_o)) {
                a.getTextureManager().deleteTexture(a.field_146145_o);
            }
            v6 = a;
            v7 = a;
            v6.method2949(v6.height + 2, a.field_146142_r + 2, v7.field_146144_p, v7.field_146143_q, 18, 18);
        }
    }

    public boolean func_146141_c() {
        GuiBeacon$Button a;
        return a.field_146142_r;
    }
}

