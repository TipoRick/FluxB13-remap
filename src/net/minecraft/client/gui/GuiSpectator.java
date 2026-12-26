/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuRecipient;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.gui.spectator.categories.SpectatorDetails;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class GuiSpectator
extends Gui
implements ISpectatorMenuRecipient {
    private long field_175270_h;
    public static final ResourceLocation field_175267_f;
    private static final ResourceLocation field_175269_a;
    private SpectatorMenu field_175271_i;
    private final Minecraft field_175268_g;

    public boolean func_175262_a() {
        GuiSpectator a;
        if (a.field_175271_i != null) {
            return true;
        }
        return false;
    }

    public void func_175263_a(ScaledResolution a) {
        GuiSpectator a2;
        int a3 = (int)(a2.func_175265_c() * 255.0f);
        if (a3 > 3 && a2.field_175271_i != null) {
            String a4;
            ISpectatorMenuObject a5 = a2.field_175271_i.func_178645_b();
            String string = a4 = a5 != SpectatorMenu.field_178655_b ? a5.getSpectatorName().getUnformattedTextForChat() : a2.field_175271_i.func_178650_c().func_178670_b().getUnformattedTextForChat();
            if (a4 != null) {
                ScaledResolution scaledResolution = a;
                GuiSpectator guiSpectator = a2;
                int a6 = (scaledResolution.getScaledWidth() - guiSpectator.field_175268_g.standardGalacticFontRenderer.getStringWidth(a4)) / 2;
                int a7 = scaledResolution.getScaleFactor() - 35;
                GlStateManager.disableRescaleNormal();
                GlStateManager.enableFog();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                guiSpectator.field_175268_g.standardGalacticFontRenderer.drawStringWithShadow(a4, a6, a7, 0xFFFFFF + (a3 << 24));
                GlStateManager.<clinit>();
                GlStateManager.pushMatrix();
            }
        }
    }

    public void func_175260_a(int a) {
        GuiSpectator a2;
        a2.field_175270_h = Minecraft.getSystemTime();
        if (a2.field_175271_i != null) {
            a2.field_175271_i.func_178644_b(a);
            return;
        }
        a2.field_175271_i = new SpectatorMenu(a2);
    }

    public void renderTooltip(ScaledResolution a, float a2) {
        GuiSpectator a3;
        if (a3.field_175271_i != null) {
            float f;
            float a4 = a3.func_175265_c();
            if (f <= 0.0f) {
                a3.field_175271_i.func_178641_d();
                return;
            }
            int a5 = a.getScaledWidth() / 2;
            SpectatorMenu a6 = a3.field_175271_i;
            a3.field_175271_i = (SpectatorMenu)-90.0f;
            float a7 = (float)a.getScaleFactor() - 22.0f * a4;
            GuiSpectator guiSpectator = a3;
            SpectatorDetails a8 = guiSpectator.field_175271_i.func_178646_f();
            guiSpectator.func_175258_a(a, a4, a5, a7, a8);
            guiSpectator.field_175271_i = a6;
        }
    }

    @Override
    public void func_175257_a(SpectatorMenu spectatorMenu) {
        GuiSpectator a;
        GuiSpectator guiSpectator = a;
        guiSpectator.field_175271_i = null;
        guiSpectator.field_175270_h = 0L;
    }

    public void func_175261_b() {
        GuiSpectator a;
        a.field_175270_h = Minecraft.getSystemTime();
        if (a.func_175262_a()) {
            int a2 = a.field_175271_i.func_178648_e();
            if (a2 != -1) {
                a.field_175271_i.func_178644_b(a2);
                return;
            }
        } else {
            a.field_175271_i = new SpectatorMenu(a);
        }
    }

    public void func_175258_a(ScaledResolution a, float a2, int a3, float a4, SpectatorDetails a5) {
        int a6;
        GuiSpectator a7;
        GlStateManager.enableAlpha();
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0f, 1.0f, 1.0f, a2);
        GuiSpectator guiSpectator = a7;
        guiSpectator.field_175268_g.getTextureManager().deleteTexture(field_175269_a);
        guiSpectator.drawTexturedModalRect((float)(a3 - 91), a4, 0, 0, 182, 22);
        if (a5.func_178681_b() >= 0) {
            a7.drawTexturedModalRect((float)(a3 - 91 - 1 + a5.func_178681_b() * 20), a4 - 1.0f, 0, 22, 24, 22);
        }
        RenderHelper.disableStandardItemLighting();
        int n = a6 = 0;
        while (true) {
            if (n >= 9) break;
            int n2 = a6;
            a7.func_175266_a(n2, a.getScaledWidth() / 2 - 90 + n2 * 20 + 2, a4 + 3.0f, a2, a5.func_178680_a(a6++));
            n = a6;
        }
        RenderHelper.<clinit>();
        GlStateManager.enableCull();
        GlStateManager.<clinit>();
    }

    static {
        field_175269_a = new ResourceLocation("textures/gui/widgets.png");
        field_175267_f = new ResourceLocation("textures/gui/spectator_widgets.png");
    }

    private float func_175265_c() {
        GuiSpectator a;
        return MathHelper.clamp_float((float)(a.field_175270_h - Minecraft.getSystemTime() + 5000L) / 2000.0f, 0.0f, 1.0f);
    }

    /*
     * WARNING - void declaration
     */
    private void func_175266_a(int n, int n2, float f, float f2, ISpectatorMenuObject iSpectatorMenuObject) {
        GuiSpectator a;
        a.field_175268_g.getTextureManager().deleteTexture(field_175267_f);
        if (iSpectatorMenuObject != SpectatorMenu.field_178655_b) {
            void a2;
            void a3;
            float a4;
            void a5;
            void a6;
            void a7;
            int a8 = (int)(a7 * 255.0f);
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate((float)a6, (float)a5, 0.0f);
            float f3 = a4 = a3.func_178662_A_() ? 1.0f : 0.25f;
            GlStateManager.color(f3, f3, f3, (float)a7);
            a3.func_178663_a(a4, a8);
            GlStateManager.pushMatrix();
            String a9 = String.valueOf(GameSettings.getKeyDisplayString(a.field_175268_g.gameSettings.keyBindings[a2].getKeyCode()));
            if (a8 > 3 && a3.func_178662_A_()) {
                String string = a9;
                a.field_175268_g.standardGalacticFontRenderer.drawStringWithShadow(string, (float)(a6 + 19 - 2 - a.field_175268_g.standardGalacticFontRenderer.getStringWidth(string)), (float)(a5 + 6.0f + 3.0f), 0xFFFFFF + (a8 << 24));
            }
        }
    }

    public GuiSpectator(Minecraft minecraft) {
        GuiSpectator a;
        a.field_175268_g = minecraft;
    }

    public void func_175259_b(int a) {
        GuiSpectator a2;
        int a3;
        int n = a3 = a2.field_175271_i.func_178648_e() + a;
        while (n >= 0) {
            if (a3 > 8 || a2.field_175271_i.func_178643_a(a3) != SpectatorMenu.field_178655_b && a2.field_175271_i.func_178643_a(a3).func_178662_A_()) break;
            n = a3 + a;
        }
        if (a3 >= 0) {
            if (a3 <= 8) {
                a2.field_175271_i.func_178644_b(a3);
                a2.field_175270_h = Minecraft.getSystemTime();
            }
        }
    }
}

