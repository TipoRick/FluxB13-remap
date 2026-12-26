/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;

public class GuiLabel
extends Gui {
    public int field_146167_a;
    private int field_146161_f;
    private int field_146162_g;
    private int field_146174_h;
    private int field_175204_i;
    private List field_146173_k;
    private boolean centered;
    private boolean visible;
    private int field_146168_n;
    private FontRenderer fontRenderer;
    public int field_146169_o;
    public int field_146166_p;
    public int field_146165_q;
    public int field_146163_s;
    public boolean labelBgEnabled;

    /*
     * WARNING - void declaration
     */
    public GuiLabel(FontRenderer fontRenderer, int n, int n2, int n3, int n4, int n5, int n6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        GuiLabel a8;
        GuiLabel guiLabel = a8;
        GuiLabel guiLabel2 = a8;
        GuiLabel guiLabel3 = a8;
        GuiLabel guiLabel4 = a8;
        GuiLabel guiLabel5 = a8;
        GuiLabel guiLabel6 = a8;
        GuiLabel guiLabel7 = a8;
        GuiLabel guiLabel8 = a8;
        guiLabel8.field_146166_p = 200;
        guiLabel8.field_146167_a = 20;
        guiLabel7.labelBgEnabled = true;
        guiLabel7.fontRenderer = a7;
        guiLabel6.field_146169_o = a6;
        guiLabel6.field_146163_s = a5;
        guiLabel5.field_146165_q = a4;
        guiLabel5.field_146166_p = a3;
        guiLabel4.field_146167_a = a2;
        guiLabel4.field_146173_k = Lists.newArrayList();
        guiLabel4.visible = false;
        guiLabel3.centered = false;
        guiLabel3.field_146174_h = a;
        guiLabel2.field_175204_i = -1;
        guiLabel2.field_146161_f = -1;
        guiLabel.field_146162_g = -1;
        guiLabel.field_146168_n = 0;
    }

    public void drawLabel(Minecraft a, int a2, int a3) {
        GuiLabel a4;
        if (a4.centered) {
            GuiLabel guiLabel = a4;
            GuiLabel guiLabel2 = a4;
            int a5 = guiLabel.field_146166_p + guiLabel2.field_146168_n * 2;
            int a6 = guiLabel.field_146167_a + a4.field_146168_n * 2;
            int a7 = guiLabel2.field_146163_s - a4.field_146168_n;
            int a8 = guiLabel.field_146165_q - a4.field_146168_n;
            int n = a7;
            GuiLabel.drawRect(n, a8, n + a5, a8 + a6, a4.field_175204_i);
            int n2 = a7;
            guiLabel.drawHorizontalLine(n2, n2 + a5, a8, a4.field_146161_f);
            int n3 = a7;
            guiLabel.drawHorizontalLine(n3, n3 + a5, a8 + a6, a4.field_146162_g);
            int n4 = a8;
            guiLabel.drawVerticalLine(a7, n4, n4 + a6, a4.field_146161_f);
            int n5 = a8;
            guiLabel.drawVerticalLine(a7 + a5, n5, n5 + a6, a4.field_146162_g);
        }
    }

    public void drawLabelBackground(Minecraft a, int a2, int a3) {
        GuiLabel a4;
        if (a4.labelBgEnabled) {
            int a5;
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GuiLabel guiLabel = a4;
            guiLabel.drawLabel(a, a2, a3);
            int a6 = guiLabel.field_146165_q + a4.field_146167_a / 2 + a4.field_146168_n / 2 - a4.field_146173_k.size() * 10 / 2;
            int n = a5 = 0;
            while (n < a4.field_146173_k.size()) {
                if (a4.visible) {
                    GuiLabel guiLabel2 = a4;
                    GuiLabel guiLabel3 = a4;
                    guiLabel2.drawCenteredString(a4.fontRenderer, (String)guiLabel2.field_146173_k.get(a5), guiLabel3.field_146163_s + guiLabel3.field_146166_p / 2, a6 + a5 * 10, a4.field_146174_h);
                } else {
                    GuiLabel guiLabel4 = a4;
                    guiLabel4.drawString(guiLabel4.fontRenderer, (String)guiLabel4.field_146173_k.get(a5), a4.field_146163_s, a6 + a5 * 10, a4.field_146174_h);
                }
                n = ++a5;
            }
        }
    }

    public void func_175202_a(String a) {
        GuiLabel a2;
        a2.field_146173_k.add(I18n.format(a, new Object[0]));
    }

    public GuiLabel setCentered() {
        GuiLabel a;
        a.visible = true;
        return a;
    }
}

