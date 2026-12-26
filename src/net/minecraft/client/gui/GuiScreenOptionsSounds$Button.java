/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreenOptionsSounds;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class GuiScreenOptionsSounds$Button
extends GuiButton {
    private final SoundCategory field_146153_r;
    public final GuiScreenOptionsSounds field_146154_q;
    private final String field_146152_s;
    public boolean field_146155_p;
    public float field_146156_o;

    @Override
    public int getHoverState(boolean a) {
        return 0;
    }

    @Override
    public void playPressSound(SoundHandler a) {
    }

    @Override
    public void mouseDragged(Minecraft a, int a2, int a3) {
        GuiScreenOptionsSounds$Button a4;
        if (a4.visible) {
            if (a4.field_146155_p) {
                Minecraft minecraft = a;
                GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button = a4;
                GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button2 = a4;
                guiScreenOptionsSounds$Button2.field_146156_o = (float)(a2 - (guiScreenOptionsSounds$Button2.height + 4)) / (float)(a4.field_146152_s - 8);
                guiScreenOptionsSounds$Button.field_146156_o = MathHelper.clamp_float(guiScreenOptionsSounds$Button2.field_146156_o, 0.0f, 1.0f);
                GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button3 = a4;
                minecraft.gameSettings.setSoundLevel(guiScreenOptionsSounds$Button3.field_146153_r, guiScreenOptionsSounds$Button3.field_146156_o);
                minecraft.gameSettings.loadOptions();
                GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button4 = a4;
                GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button5 = a4;
                guiScreenOptionsSounds$Button.field_146155_p = a4.field_146152_s + ": " + guiScreenOptionsSounds$Button5.field_146154_q.getSoundVolume(guiScreenOptionsSounds$Button5.field_146153_r);
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button = a4;
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button6 = a4;
            guiScreenOptionsSounds$Button.method2949(guiScreenOptionsSounds$Button.height + (int)(guiScreenOptionsSounds$Button6.field_146156_o * (float)(a4.field_146152_s - 8)), (int)a4.field_146156_o, 0, 66, 4, 20);
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button7 = a4;
            guiScreenOptionsSounds$Button.method2949(guiScreenOptionsSounds$Button6.height + (int)(guiScreenOptionsSounds$Button7.field_146156_o * (float)(guiScreenOptionsSounds$Button7.field_146152_s - 8)) + 4, (int)a4.field_146156_o, 196, 66, 4, 20);
        }
    }

    @Override
    public void mouseReleased(int a, int a2) {
        GuiScreenOptionsSounds$Button a3;
        if (a3.field_146155_p) {
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button;
            if (a3.field_146153_r == SoundCategory.MASTER) {
                float f = 1.0f;
                guiScreenOptionsSounds$Button = a3;
            } else {
                GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button2 = a3;
                guiScreenOptionsSounds$Button = guiScreenOptionsSounds$Button2;
                GuiScreenOptionsSounds.access$000(guiScreenOptionsSounds$Button2.field_146154_q).getSoundLevel(a3.field_146153_r);
            }
            guiScreenOptionsSounds$Button.field_146154_q.mc.getSoundHandler().stopSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0f));
        }
        a3.field_146155_p = false;
    }

    /*
     * WARNING - void declaration
     */
    public GuiScreenOptionsSounds$Button(GuiScreenOptionsSounds guiScreenOptionsSounds, int n, int n2, int n3, SoundCategory soundCategory, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        GuiScreenOptionsSounds$Button a5;
        void a6;
        a5.field_146154_q = a6;
        super(n, (int)a4, (int)a3, a2 != false ? 310 : 150, 20, "");
        GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button = a5;
        guiScreenOptionsSounds$Button.field_146156_o = 1.0f;
        guiScreenOptionsSounds$Button.field_146153_r = a;
        GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button2 = a5;
        guiScreenOptionsSounds$Button.field_146152_s = I18n.format("soundCategory." + a.getCategoryName(), new Object[0]);
        GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button3 = a5;
        GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button4 = a5;
        guiScreenOptionsSounds$Button3.field_146155_p = a5.field_146152_s + ": " + a6.getSoundVolume((SoundCategory)a);
        guiScreenOptionsSounds$Button3.field_146156_o = GuiScreenOptionsSounds.access$000((GuiScreenOptionsSounds)a6).getSoundLevel((SoundCategory)a);
    }

    @Override
    public boolean mousePressed(Minecraft a, int a2, int a3) {
        GuiScreenOptionsSounds$Button a4;
        if (super.mousePressed(a, a2, a3)) {
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button = a4;
            Minecraft minecraft = a;
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button2 = a4;
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button3 = a4;
            guiScreenOptionsSounds$Button2.field_146156_o = (float)(a2 - (guiScreenOptionsSounds$Button3.height + 4)) / (float)(a4.field_146152_s - 8);
            guiScreenOptionsSounds$Button2.field_146156_o = MathHelper.clamp_float(guiScreenOptionsSounds$Button3.field_146156_o, 0.0f, 1.0f);
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button4 = a4;
            minecraft.gameSettings.setSoundLevel(guiScreenOptionsSounds$Button4.field_146153_r, guiScreenOptionsSounds$Button4.field_146156_o);
            minecraft.gameSettings.loadOptions();
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button5 = a4;
            GuiScreenOptionsSounds$Button guiScreenOptionsSounds$Button6 = a4;
            guiScreenOptionsSounds$Button.field_146155_p = a4.field_146152_s + ": " + guiScreenOptionsSounds$Button6.field_146154_q.getSoundVolume(guiScreenOptionsSounds$Button6.field_146153_r);
            guiScreenOptionsSounds$Button.field_146155_p = true;
            return true;
        }
        return false;
    }
}

