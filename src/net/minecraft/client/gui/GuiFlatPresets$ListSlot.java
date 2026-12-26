/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiFlatPresets;
import net.minecraft.client.gui.GuiFlatPresets$LayerItem;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class GuiFlatPresets$ListSlot
extends GuiSlot {
    public final GuiFlatPresets field_148174_l;
    public int field_148175_k;

    private void func_148173_e(int a, int a2) {
        GuiFlatPresets$ListSlot a3;
        a3.func_148171_c(a, a2, 0, 0);
    }

    /*
     * WARNING - void declaration
     */
    public GuiFlatPresets$ListSlot(GuiFlatPresets guiFlatPresets) {
        GuiFlatPresets$ListSlot a;
        void a2;
        a.field_148174_l = a2;
        void v0 = a2;
        super((Minecraft)((Object)a.field_148174_l.field_146434_t), v0.eventButton, v0.width, 80, a2.width - 37, 24);
        a.field_148175_k = -1;
    }

    /*
     * WARNING - void declaration
     */
    private void func_148171_c(int a, int a2, int a3, int a4) {
        void a5;
        GuiFlatPresets$ListSlot a6;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        a6.mc.getTextureManager().deleteTexture(Gui.icons);
        float a7 = 0.0078125f;
        float a8 = 0.0078125f;
        int a9 = 18;
        int a10 = 18;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a5;
        int n = a;
        void v3 = a5;
        v3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v3.pos(a + 0, a2 + 18, (double)a6.field_148174_l.presetsShare).tex((float)(a3 + 0) * 0.0078125f, (float)(a4 + 18) * 0.0078125f).noColor();
        a5.pos(n + 18, a2 + 18, (double)a6.field_148174_l.presetsShare).tex((float)(a3 + 18) * 0.0078125f, (float)(a4 + 18) * 0.0078125f).noColor();
        v1.pos(n + 18, a2 + 0, (double)a6.field_148174_l.presetsShare).tex((float)(a3 + 18) * 0.0078125f, (float)(a4 + 0) * 0.0078125f).noColor();
        v1.pos(a + 0, a2 + 0, (double)a6.field_148174_l.presetsShare).tex((float)(a3 + 0) * 0.0078125f, (float)(a4 + 0) * 0.0078125f).noColor();
        tessellator.<clinit>();
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
        GuiFlatPresets$ListSlot a5;
        GuiFlatPresets$ListSlot guiFlatPresets$ListSlot = a5;
        guiFlatPresets$ListSlot.field_148175_k = a;
        guiFlatPresets$ListSlot.field_148174_l.handleMouseInput();
        GuiFlatPresets.access$600(guiFlatPresets$ListSlot.field_148174_l).writeText(((GuiFlatPresets$LayerItem)GuiFlatPresets.access$400().get((int)GuiFlatPresets.access$500((GuiFlatPresets)a5.field_148174_l).field_148175_k)).field_148233_c);
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiFlatPresets$ListSlot a7;
        GuiFlatPresets$LayerItem a8 = (GuiFlatPresets$LayerItem)GuiFlatPresets.access$400().get(a);
        GuiFlatPresets$ListSlot guiFlatPresets$ListSlot = a7;
        GuiFlatPresets$LayerItem guiFlatPresets$LayerItem = a8;
        guiFlatPresets$ListSlot.func_178054_a(a2, a3, guiFlatPresets$LayerItem.field_148234_a, guiFlatPresets$LayerItem.field_179037_b);
        guiFlatPresets$ListSlot.field_148174_l.fontRendererObj.drawString(a8.field_148232_b, a2 + 18 + 5, a3 + 6, 0xFFFFFF);
    }

    @Override
    public int getSize() {
        return GuiFlatPresets.access$400().size();
    }

    @Override
    public void drawBackground() {
    }

    private void func_178054_a(int a, int a2, Item a3, int a4) {
        GuiFlatPresets$ListSlot a5;
        GuiFlatPresets$ListSlot guiFlatPresets$ListSlot = a5;
        guiFlatPresets$ListSlot.func_148173_e(a + 1, a2 + 1);
        GlStateManager.enableAlpha();
        RenderHelper.disableStandardItemLighting();
        ((RenderItem)((Object)guiFlatPresets$ListSlot.field_148174_l.presetsTitle)).renderItemAndEffectIntoGUI(new ItemStack(a3, 1, a4), a + 2, a2 + 2);
        RenderHelper.<clinit>();
        GlStateManager.enableCull();
    }

    @Override
    public boolean isSelected(int a) {
        GuiFlatPresets$ListSlot a2;
        if (a == a2.field_148175_k) {
            return true;
        }
        return false;
    }
}

