/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class1528;
import today.flux.misc.Class1566;
import today.flux.utility.GLUtils;
import today.flux.utility.Wrapper;

public class GuiButton
extends Gui {
    private Class1566 class1566;
    public boolean enabled;
    public boolean visible;
    public int width;
    public int height;
    public int xPosition;
    private Class1528 class1528;
    public boolean hovered;
    public static final ResourceLocation buttonTextures = new ResourceLocation("textures/gui/widgets.png");
    public int yPosition;
    public String displayString;
    public int id;

    public boolean isMouseOver() {
        GuiButton a;
        return a.hovered;
    }

    public void mouseReleased(int a, int a2) {
    }

    public GuiButton(int a, int a2, int a3, String a4) {
        a5(a, a2, a3, 200, 20, a4);
        GuiButton a5;
    }

    public int getHoverState(boolean a) {
        GuiButton a2;
        int a3 = 1;
        if (!a2.enabled) {
            a3 = 0;
            return 0;
        }
        if (a) {
            a3 = 2;
        }
        return a3;
    }

    public void drawButtonForegroundLayer(int a, int a2) {
    }

    public int getButtonWidth() {
        GuiButton a;
        return a.yPosition;
    }

    /*
     * Unable to fully structure code
     */
    public void drawButton(Minecraft a, int a, int a) {
        block4: {
            if (!a.visible) break block4;
            a = new Color(255, 255, 255).getRGB();
            a = new Color(177, 177, 177).getRGB();
            v0 = a;
            a = v0.standardGalacticFontRenderer;
            v0.getTextureManager().deleteTexture(GuiButton.buttonTextures);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (a < a.height || a < a.id) ** GOTO lbl-1000
            v1 = a;
            if (a >= v1.height + v1.yPosition) ** GOTO lbl-1000
            v2 = a;
            if (a < v2.id + v2.xPosition) {
                v3 = true;
            } else lbl-1000:
            // 3 sources

            {
                v3 = false;
            }
            a.hovered = v3;
            if (a.class1528.method1328(20.0)) {
                v4 = a;
                a.class1566.method1398(v4.hovered);
                v4.class1528.method1330();
            }
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.blendFunc(770, 771);
            v5 = a;
            v5.mouseDragged(a, a, a);
            a = (int)(v5.class1566.method1401() * 100.0);
            if (a < 1 || !a.enabled) {
                a = 1;
            }
            GLUtils.method3121(a.height, a.id, a.yPosition, a.xPosition, 1.0f, new Color(255, 255, 255, a).getRGB(), a.enabled != false ? a : a);
            v6 = a;
            v7 = a;
            Wrapper.mc.standardGalacticFontRenderer.method2154(v6.displayString, v6.height + a.yPosition / 2, v7.id + (v7.xPosition - 8) / 2, a.enabled ? 0xFFFFFF : GLUtils.method3101(0xFFFFFF, 50));
        }
    }

    public void setWidth(int a) {
        a.yPosition = a;
    }

    public void mouseDragged(Minecraft a, int a2, int a3) {
    }

    /*
     * WARNING - void declaration
     */
    public GuiButton(int n, int n2, int n3, int n4, int n5, String string) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiButton a6;
        GuiButton guiButton = a6;
        GuiButton guiButton2 = a6;
        GuiButton guiButton3 = a6;
        GuiButton guiButton4 = a6;
        GuiButton guiButton5 = a6;
        GuiButton guiButton6 = a6;
        a6.class1528 = new Class1528();
        GuiButton guiButton7 = a6;
        guiButton6.class1566 = new Class1566(5);
        guiButton5.yPosition = 200;
        guiButton5.xPosition = 20;
        guiButton4.enabled = true;
        guiButton4.visible = true;
        guiButton3.width = a5;
        guiButton3.height = a4;
        guiButton2.id = a3;
        guiButton2.yPosition = a2;
        guiButton.xPosition = a;
        guiButton.displayString = string;
    }

    public boolean mousePressed(Minecraft a, int a2, int a3) {
        GuiButton a4;
        if (a4.enabled && a4.visible && a2 >= a4.height && a3 >= a4.id) {
            GuiButton guiButton = a4;
            if (a2 < guiButton.height + guiButton.yPosition) {
                GuiButton guiButton2 = a4;
                if (a3 < guiButton2.id + guiButton2.xPosition) {
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void playPressSound(SoundHandler soundHandler) {
        void a;
        a.stopSound(PositionedSoundRecord.create(new ResourceLocation(MovementInput.method163("\u0006s\b(\u0003s\u0015r\u000ehOv\u0013c\u0012u")), 1.0f));
    }
}

