/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.settings.GameSettings$Options;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class GuiOptionSlider
extends GuiButton {
    public boolean dragging;
    private final float sliderValue;
    private final float field_146132_r;
    private float field_146131_s;
    private GameSettings$Options options;

    public GuiOptionSlider(int a, int a2, int a3, GameSettings$Options a4) {
        a5(a, a2, a3, a4, 0.0f, 1.0f);
        GuiOptionSlider a5;
    }

    @Override
    public void mouseDragged(Minecraft a, int a2, int a3) {
        GuiOptionSlider a4;
        if (a4.visible) {
            if (a4.dragging) {
                GuiOptionSlider guiOptionSlider = a4;
                a4.field_146131_s = (float)(a2 - (guiOptionSlider.height + 4)) / (float)(a4.field_146131_s - 8);
                a4.field_146131_s = MathHelper.clamp_float(guiOptionSlider.field_146131_s, 0.0f, 1.0f);
                float a5 = a4.options.snapToStepClamp(a4.field_146131_s);
                a.gameSettings.method2903(a4.options, a5);
                a4.field_146131_s = a4.options.denormalizeValue(a5);
                a4.displayString = a.gameSettings.getKeyBinding(a4.options);
            }
            a.getTextureManager().deleteTexture((ResourceLocation)sliderValue);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GuiOptionSlider guiOptionSlider = a4;
            GuiOptionSlider guiOptionSlider2 = a4;
            guiOptionSlider.method2949(guiOptionSlider.height + (int)(guiOptionSlider2.field_146131_s * (float)(a4.field_146131_s - 8)), (int)a4.options, 0, 66, 4, 20);
            GuiOptionSlider guiOptionSlider3 = a4;
            guiOptionSlider.method2949(guiOptionSlider2.height + (int)(guiOptionSlider3.field_146131_s * (float)(guiOptionSlider3.field_146131_s - 8)) + 4, (int)a4.options, 196, 66, 4, 20);
        }
    }

    @Override
    public int getHoverState(boolean a) {
        return 0;
    }

    @Override
    public void mouseReleased(int a, int a2) {
        a.dragging = false;
    }

    public GuiOptionSlider(int a, int a2, int a3, GameSettings$Options a4, float a5, float a6) {
        GuiOptionSlider a7;
        GuiOptionSlider guiOptionSlider = a7;
        GuiOptionSlider guiOptionSlider2 = a7;
        GuiOptionSlider guiOptionSlider3 = a7;
        super(a, a2, a3, 150, 20, "");
        guiOptionSlider3.field_146131_s = 1.0f;
        guiOptionSlider3.options = a4;
        guiOptionSlider2.sliderValue = a5;
        guiOptionSlider.field_146132_r = a6;
        Minecraft a8 = Minecraft.getMinecraft();
        GameSettings$Options gameSettings$Options = a4;
        guiOptionSlider2.field_146131_s = gameSettings$Options.denormalizeValue(a8.gameSettings.getOptionFloatValue(gameSettings$Options));
        guiOptionSlider.displayString = a8.gameSettings.getKeyBinding(a4);
    }

    @Override
    public boolean mousePressed(Minecraft a, int a2, int a3) {
        GuiOptionSlider a4;
        if (super.mousePressed(a, a2, a3)) {
            GuiOptionSlider guiOptionSlider = a4;
            Minecraft minecraft = a;
            GuiOptionSlider guiOptionSlider2 = a4;
            GuiOptionSlider guiOptionSlider3 = a4;
            guiOptionSlider2.field_146131_s = (float)(a2 - (guiOptionSlider3.height + 4)) / (float)(a4.field_146131_s - 8);
            guiOptionSlider2.field_146131_s = MathHelper.clamp_float(guiOptionSlider3.field_146131_s, 0.0f, 1.0f);
            GuiOptionSlider guiOptionSlider4 = a4;
            minecraft.gameSettings.method2903(guiOptionSlider4.options, guiOptionSlider4.options.snapToStepClamp(a4.field_146131_s));
            guiOptionSlider.displayString = minecraft.gameSettings.getKeyBinding(a4.options);
            guiOptionSlider.dragging = true;
            return true;
        }
        return false;
    }
}

