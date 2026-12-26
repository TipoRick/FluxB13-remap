/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.realms.RealmsButton;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RealmsSliderButton
extends RealmsButton {
    private final float value;
    public boolean sliding;
    private int steps;
    private final float minValue;
    public float maxValue;

    /*
     * WARNING - void declaration
     */
    public float toPct(float f) {
        void a;
        RealmsSliderButton a2;
        RealmsSliderButton realmsSliderButton = this;
        RealmsSliderButton realmsSliderButton2 = a2;
        return realmsSliderButton2.clamp(realmsSliderButton.value + (realmsSliderButton.minValue - realmsSliderButton2.value) * MathHelper.clamp_float((float)a, 0.0f, 1.0f));
    }

    public RealmsSliderButton(int a, int a2, int a3, int a4, int a5, int a6, float a7, float a8) {
        RealmsSliderButton a9;
        RealmsSliderButton realmsSliderButton = a9;
        RealmsSliderButton realmsSliderButton2 = a9;
        super(a, a2, a3, a4, 20, "");
        realmsSliderButton2.maxValue = 1.0f;
        realmsSliderButton2.value = a7;
        realmsSliderButton.minValue = a8;
        realmsSliderButton.maxValue = a9.toValue(a6);
        a9.getProxy().displayString = a9.getMessage();
    }

    @Override
    public int getYImage(boolean a) {
        return 0;
    }

    public void clicked(float a) {
    }

    @Override
    public void renderBg(int a, int a2) {
        RealmsSliderButton a3;
        if (a3.getProxy().visible) {
            if (a3.sliding) {
                RealmsSliderButton realmsSliderButton = a3;
                RealmsSliderButton realmsSliderButton2 = a3;
                realmsSliderButton.maxValue = (float)(a - (realmsSliderButton2.getProxy().height + 4)) / (float)(a3.getProxy().getButtonWidth() - 8);
                realmsSliderButton.maxValue = MathHelper.clamp_float(realmsSliderButton2.maxValue, 0.0f, 1.0f);
                float a4 = realmsSliderButton.toPct(realmsSliderButton.maxValue);
                realmsSliderButton.clicked(a4);
                realmsSliderButton.maxValue = realmsSliderButton.toValue(a4);
                realmsSliderButton.getProxy().displayString = a3.getMessage();
            }
            Minecraft.getMinecraft().getTextureManager().deleteTexture((ResourceLocation)maxValue);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            RealmsSliderButton realmsSliderButton = a3;
            RealmsSliderButton realmsSliderButton3 = a3;
            realmsSliderButton.blit(realmsSliderButton.getProxy().height + (int)(realmsSliderButton3.maxValue * (float)(a3.getProxy().getButtonWidth() - 8)), a3.getProxy().id, 0, 66, 4, 20);
            realmsSliderButton.blit(realmsSliderButton3.getProxy().height + (int)(a3.maxValue * (float)(a3.getProxy().getButtonWidth() - 8)) + 4, a3.getProxy().id, 196, 66, 4, 20);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void clicked(int n, int n2) {
        void a;
        RealmsSliderButton a2;
        RealmsSliderButton realmsSliderButton = a2;
        RealmsSliderButton realmsSliderButton2 = a2;
        realmsSliderButton.maxValue = (float)(a - (realmsSliderButton2.getProxy().height + 4)) / (float)(a2.getProxy().getButtonWidth() - 8);
        realmsSliderButton.maxValue = MathHelper.clamp_float(realmsSliderButton2.maxValue, 0.0f, 1.0f);
        a2.clicked(realmsSliderButton.toPct(realmsSliderButton.maxValue));
        a2.getProxy().displayString = a2.getMessage();
        a2.sliding = true;
    }

    public RealmsSliderButton(int a, int a2, int a3, int a4, int a5, int a6) {
        a7(a, a2, a3, a4, a6, 0, 1.0f, a5);
        RealmsSliderButton a7;
    }

    public float toValue(float a) {
        RealmsSliderButton a2;
        RealmsSliderButton realmsSliderButton = a2;
        return MathHelper.clamp_float((a2.clamp(a) - a2.value) / (realmsSliderButton.minValue - realmsSliderButton.value), 0.0f, 1.0f);
    }

    public String getMessage() {
        return "";
    }

    public float clamp(float a) {
        RealmsSliderButton a2;
        a = a2.clampSteps(a);
        RealmsSliderButton realmsSliderButton = a2;
        return MathHelper.clamp_float(a, realmsSliderButton.value, realmsSliderButton.minValue);
    }

    @Override
    public void released(int a, int a2) {
        a.sliding = false;
    }

    public float clampSteps(float a) {
        RealmsSliderButton a2;
        if (a2.steps > 0) {
            a = a2.steps * Math.round(a / (float)a2.steps);
        }
        return a;
    }
}

