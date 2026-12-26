/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreenCustomizePresets;
import net.minecraft.client.gui.GuiScreenCustomizePresets$Info;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class GuiScreenCustomizePresets$ListPreset
extends GuiSlot {
    public final GuiScreenCustomizePresets field_178052_v;
    public int field_178053_u;

    @Override
    public boolean isSelected(int a) {
        GuiScreenCustomizePresets$ListPreset a2;
        if (a == a2.field_178053_u) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public GuiScreenCustomizePresets$ListPreset(GuiScreenCustomizePresets guiScreenCustomizePresets) {
        GuiScreenCustomizePresets$ListPreset a;
        void a2;
        a.field_178052_v = a2;
        void v0 = a2;
        super((Minecraft)((Object)a.field_178052_v.field_175315_a), v0.eventButton, v0.width, 80, a2.width - 32, 38);
        a.field_178053_u = -1;
    }

    @Override
    public int getSize() {
        return GuiScreenCustomizePresets.access$000().size();
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiScreenCustomizePresets$ListPreset a7;
        GuiScreenCustomizePresets$Info a8 = (GuiScreenCustomizePresets$Info)GuiScreenCustomizePresets.access$000().get(a);
        GuiScreenCustomizePresets$ListPreset guiScreenCustomizePresets$ListPreset = a7;
        guiScreenCustomizePresets$ListPreset.func_178051_a(a2, a3, a8.field_178953_b);
        guiScreenCustomizePresets$ListPreset.field_178052_v.fontRendererObj.drawString(a8.field_178955_a, a2 + 32 + 10, a3 + 14, 0xFFFFFF);
    }

    @Override
    public void drawBackground() {
    }

    /*
     * WARNING - void declaration
     */
    private void func_178051_a(int a, int a2, ResourceLocation a3) {
        void a4;
        void a5;
        GuiScreenCustomizePresets$ListPreset a6;
        int n = a + 5;
        GuiScreenCustomizePresets$ListPreset guiScreenCustomizePresets$ListPreset = a6;
        GuiScreenCustomizePresets$ListPreset guiScreenCustomizePresets$ListPreset2 = a6;
        guiScreenCustomizePresets$ListPreset2.field_178052_v.drawHorizontalLine((int)(a5 - true), (int)(a5 + 32), a2 - 1, -2039584);
        guiScreenCustomizePresets$ListPreset2.field_178052_v.drawHorizontalLine((int)(a5 - true), (int)(a5 + 32), a2 + 32, -6250336);
        guiScreenCustomizePresets$ListPreset.field_178052_v.drawVerticalLine((int)(a5 - true), a2 - 1, a2 + 32, -2039584);
        guiScreenCustomizePresets$ListPreset.field_178052_v.drawVerticalLine((int)(a5 + 32), a2 - 1, a2 + 32, -6250336);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        guiScreenCustomizePresets$ListPreset.mc.getTextureManager().deleteTexture(a3);
        int a7 = 32;
        int a8 = 32;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v3 = a4;
        void v4 = a5;
        void v5 = a4;
        v5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v5.pos((double)(a5 + false), a2 + 32, 0.0).tex(0.0, 1.0).noColor();
        a4.pos((double)(v4 + 32), a2 + 32, 0.0).tex(1.0, 1.0).noColor();
        v3.pos((double)(v4 + 32), a2 + 0, 0.0).tex(1.0, 0.0).noColor();
        v3.pos((double)(a5 + false), a2 + 0, 0.0).tex(0.0, 0.0).noColor();
        tessellator.<clinit>();
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
        GuiScreenCustomizePresets$ListPreset a5;
        GuiScreenCustomizePresets$ListPreset guiScreenCustomizePresets$ListPreset = a5;
        guiScreenCustomizePresets$ListPreset.field_178053_u = a;
        guiScreenCustomizePresets$ListPreset.field_178052_v.updateScreen();
        GuiScreenCustomizePresets.access$200(guiScreenCustomizePresets$ListPreset.field_178052_v).writeText(((GuiScreenCustomizePresets$Info)GuiScreenCustomizePresets.access$000().get((int)GuiScreenCustomizePresets.access$100((GuiScreenCustomizePresets)a5.field_178052_v).field_178053_u)).field_178954_c.toString());
    }
}

