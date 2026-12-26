/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiPageButtonList$GuiResponder;
import net.minecraft.client.gui.GuiSlider$FormatHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;

public class GuiSlider
extends GuiButton {
    private final float sliderPosition;
    public boolean isMouseDown;
    private final float min;
    private String name;
    private float max;
    private GuiSlider$FormatHelper formatHelper;
    private final GuiPageButtonList$GuiResponder responder;

    public GuiSlider(GuiPageButtonList$GuiResponder a, int a2, int a3, int a4, String a5, float a6, float a7, float a8, GuiSlider$FormatHelper a9) {
        GuiSlider a10;
        GuiSlider guiSlider = a10;
        GuiSlider guiSlider2 = a10;
        GuiSlider guiSlider3 = a10;
        super(a2, a3, a4, 150, 20, "");
        a10.max = 1.0f;
        guiSlider3.name = a5;
        guiSlider3.sliderPosition = a6;
        guiSlider2.min = a7;
        guiSlider2.max = (a8 - a6) / (a7 - a6);
        a10.formatHelper = a9;
        guiSlider.responder = a;
        guiSlider.formatHelper = a10.getDisplayString();
    }

    @Override
    public void mouseDragged(Minecraft a, int a2, int a3) {
        GuiSlider a4;
        if (a4.visible) {
            if (a4.isMouseDown) {
                GuiSlider guiSlider = a4;
                guiSlider.max = (float)(a2 - (guiSlider.height + 4)) / (float)(a4.max - 8);
                if (guiSlider.max < 0.0f) {
                    a4.max = 0.0f;
                }
                if (a4.max > 1.0f) {
                    a4.max = 1.0f;
                }
                GuiSlider guiSlider2 = a4;
                guiSlider2.formatHelper = guiSlider2.getDisplayString();
                guiSlider2.responder.onTick(a4.width, a4.func_175220_c());
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GuiSlider guiSlider = a4;
            GuiSlider guiSlider3 = a4;
            guiSlider.method2949(guiSlider.height + (int)(guiSlider3.max * (float)(a4.max - 8)), (int)a4.responder, 0, 66, 4, 20);
            GuiSlider guiSlider4 = a4;
            guiSlider.method2949(guiSlider3.height + (int)(guiSlider4.max * (float)(guiSlider4.max - 8)) + 4, (int)a4.responder, 196, 66, 4, 20);
        }
    }

    public float func_175220_c() {
        GuiSlider a;
        GuiSlider guiSlider = a;
        return guiSlider.sliderPosition + (guiSlider.min - a.sliderPosition) * a.max;
    }

    /*
     * WARNING - void declaration
     */
    public void func_175218_a(float f, boolean bl) {
        void a;
        GuiSlider a2;
        GuiSlider guiSlider = a2;
        GuiSlider guiSlider2 = a2;
        GuiSlider guiSlider3 = a2;
        guiSlider.max = (a - guiSlider2.sliderPosition) / (guiSlider3.min - guiSlider3.sliderPosition);
        guiSlider.formatHelper = guiSlider2.getDisplayString();
        if (bl) {
            GuiSlider guiSlider4 = a2;
            guiSlider4.responder.onTick(guiSlider4.width, a2.func_175220_c());
        }
    }

    @Override
    public boolean mousePressed(Minecraft a, int a2, int a3) {
        GuiSlider a4;
        if (super.mousePressed(a, a2, a3)) {
            GuiSlider guiSlider = a4;
            guiSlider.max = (float)(a2 - (guiSlider.height + 4)) / (float)(a4.max - 8);
            if (guiSlider.max < 0.0f) {
                a4.max = 0.0f;
            }
            if (a4.max > 1.0f) {
                a4.max = 1.0f;
            }
            GuiSlider guiSlider2 = a4;
            guiSlider2.formatHelper = guiSlider2.getDisplayString();
            guiSlider2.responder.onTick(a4.width, a4.func_175220_c());
            a4.isMouseDown = true;
            return true;
        }
        return false;
    }

    @Override
    public int getHoverState(boolean a) {
        return 0;
    }

    public void func_175219_a(float a) {
        GuiSlider a2;
        GuiSlider guiSlider = a2;
        guiSlider.max = a;
        guiSlider.formatHelper = guiSlider.getDisplayString();
        guiSlider.responder.onTick(a2.width, a2.func_175220_c());
    }

    @Override
    public void mouseReleased(int a, int a2) {
        a.isMouseDown = false;
    }

    public float func_175217_d() {
        GuiSlider a;
        return a.max;
    }

    private String getDisplayString() {
        GuiSlider a;
        if (a.formatHelper == null) {
            return I18n.format(a.name, new Object[0]) + ": " + a.func_175220_c();
        }
        GuiSlider guiSlider = a;
        return guiSlider.formatHelper.getText(guiSlider.width, I18n.format(a.name, new Object[0]), a.func_175220_c());
    }
}

