/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.realms.RealmsSimpleScrolledSelectionList;
import net.minecraft.util.MathHelper;

public class GuiSimpleScrolledSelectionListProxy
extends GuiSlot {
    private final RealmsSimpleScrolledSelectionList field_178050_u;

    /*
     * WARNING - void declaration
     */
    public GuiSimpleScrolledSelectionListProxy(RealmsSimpleScrolledSelectionList realmsSimpleScrolledSelectionList, int n, int n2, int n3, int n4, int n5) {
        super(Minecraft.getMinecraft(), (int)a5, (int)a4, (int)a3, (int)a2, (int)a);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiSimpleScrolledSelectionListProxy a6;
        a6.field_178050_u = realmsSimpleScrolledSelectionList;
    }

    @Override
    public int getSize() {
        GuiSimpleScrolledSelectionListProxy a;
        return a.field_178050_u.ym();
    }

    public int getWidth() {
        GuiSimpleScrolledSelectionListProxy a;
        return a.left;
    }

    @Override
    public boolean isSelected(int a) {
        GuiSimpleScrolledSelectionListProxy a2;
        return a2.field_178050_u.isSelectedItem(a);
    }

    public int getMouseY() {
        GuiSimpleScrolledSelectionListProxy a;
        return a.field_178050_u.width();
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiSimpleScrolledSelectionListProxy a4;
        if (a4.field_178041_q) {
            GuiSimpleScrolledSelectionListProxy guiSimpleScrolledSelectionListProxy = a4;
            a4.top = a;
            guiSimpleScrolledSelectionListProxy.scrollDownButtonID = a2;
            a4.drawBackground();
            int a5 = guiSimpleScrolledSelectionListProxy.getSize();
            int a6 = a5 + 6;
            guiSimpleScrolledSelectionListProxy.handleMouseInput();
            GlStateManager.disableAlpha();
            GlStateManager.disableCull();
            Tessellator a7 = Tessellator.getInstance();
            WorldRenderer a8 = a7.getWorldRenderer();
            int a9 = guiSimpleScrolledSelectionListProxy.mouseX + a4.left / 2 - a4.getSlotHeight() / 2 + 2;
            int a10 = guiSimpleScrolledSelectionListProxy.slotHeight + 4 - (int)a4.amountScrolled;
            if (guiSimpleScrolledSelectionListProxy.hasListHeader) {
                a4.drawListHeader(a9, a10, a7);
            }
            GuiSimpleScrolledSelectionListProxy guiSimpleScrolledSelectionListProxy2 = a4;
            a4.overlayBackground(a9, a10, a, a2);
            GlStateManager.enableColorMaterial();
            int n = 4;
            GuiSimpleScrolledSelectionListProxy guiSimpleScrolledSelectionListProxy3 = a4;
            guiSimpleScrolledSelectionListProxy3.drawSelectionBox(0, guiSimpleScrolledSelectionListProxy3.slotHeight, 255, 255);
            GuiSimpleScrolledSelectionListProxy guiSimpleScrolledSelectionListProxy4 = a4;
            guiSimpleScrolledSelectionListProxy4.drawSelectionBox(guiSimpleScrolledSelectionListProxy2.width, guiSimpleScrolledSelectionListProxy4.selectedElement, 255, 255);
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
            GlStateManager.enableTexture2D();
            GlStateManager.colorLogicOp(7425);
            GlStateManager.enableRescaleNormal();
            int a11 = guiSimpleScrolledSelectionListProxy2.getListWidth();
            if (a11 > 0) {
                GuiSimpleScrolledSelectionListProxy guiSimpleScrolledSelectionListProxy5 = a4;
                GuiSimpleScrolledSelectionListProxy guiSimpleScrolledSelectionListProxy6 = a4;
                int a12 = (guiSimpleScrolledSelectionListProxy5.width - guiSimpleScrolledSelectionListProxy5.slotHeight) * (a4.width - guiSimpleScrolledSelectionListProxy6.slotHeight) / a4.getContentHeight();
                GuiSimpleScrolledSelectionListProxy guiSimpleScrolledSelectionListProxy7 = a4;
                a12 = MathHelper.clamp_int(a12, 32, guiSimpleScrolledSelectionListProxy7.width - guiSimpleScrolledSelectionListProxy7.slotHeight - 8);
                GuiSimpleScrolledSelectionListProxy guiSimpleScrolledSelectionListProxy8 = a4;
                int a13 = (int)guiSimpleScrolledSelectionListProxy6.amountScrolled * (guiSimpleScrolledSelectionListProxy8.width - guiSimpleScrolledSelectionListProxy8.slotHeight - a12) / a11 + a4.slotHeight;
                if (a13 < a4.slotHeight) {
                    a13 = a4.slotHeight;
                }
                WorldRenderer worldRenderer = a8;
                WorldRenderer worldRenderer2 = a8;
                WorldRenderer worldRenderer3 = a8;
                int n2 = a6;
                WorldRenderer worldRenderer4 = a8;
                WorldRenderer worldRenderer5 = a8;
                int n3 = a6;
                WorldRenderer worldRenderer6 = a8;
                worldRenderer6.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer6.pos(a5, a4.width, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).noColor();
                a8.pos(n3, a4.width, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer5.pos(n3, a4.slotHeight, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).noColor();
                worldRenderer5.pos(a5, a4.slotHeight, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).noColor();
                a7.<clinit>();
                worldRenderer4.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer4.pos(a5, a13 + a12, 0.0).tex(0.0, 1.0).color(128, 128, 128, 255).noColor();
                a8.pos(n2, a13 + a12, 0.0).tex(1.0, 1.0).color(128, 128, 128, 255).noColor();
                worldRenderer3.pos(n2, a13, 0.0).tex(1.0, 0.0).color(128, 128, 128, 255).noColor();
                worldRenderer3.pos(a5, a13, 0.0).tex(0.0, 0.0).color(128, 128, 128, 255).noColor();
                a7.<clinit>();
                worldRenderer2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer2.pos(a5, a13 + a12 - 1, 0.0).tex(0.0, 1.0).color(192, 192, 192, 255).noColor();
                worldRenderer.pos(a6 - 1, a13 + a12 - 1, 0.0).tex(1.0, 1.0).color(192, 192, 192, 255).noColor();
                worldRenderer.pos(a6 - 1, a13, 0.0).tex(1.0, 0.0).color(192, 192, 192, 255).noColor();
                a8.pos(a5, a13, 0.0).tex(0.0, 0.0).color(192, 192, 192, 255).noColor();
                a7.<clinit>();
            }
            a4.registerScrollButtons(a, a2);
            GlStateManager.disableNormalize();
            GlStateManager.colorLogicOp(7424);
            GlStateManager.disableTexture2D();
            GlStateManager.<clinit>();
        }
    }

    @Override
    public void drawBackground() {
        GuiSimpleScrolledSelectionListProxy a;
        a.field_178050_u.mouseEvent();
    }

    @Override
    public void handleMouseInput() {
        GuiSimpleScrolledSelectionListProxy a;
        super.bindAmountScrolled();
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiSimpleScrolledSelectionListProxy a7;
        a7.field_178050_u.renderItem(a, a2, a3, a4, a5, a6);
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
        GuiSimpleScrolledSelectionListProxy a5;
        a5.field_178050_u.selectItem(a, a2, a3, a4);
    }

    public int getMouseX() {
        GuiSimpleScrolledSelectionListProxy a;
        return a.top;
    }

    @Override
    public int getContentHeight() {
        GuiSimpleScrolledSelectionListProxy a;
        return a.field_178050_u.getScrollbarPosition();
    }

    @Override
    public int getScrollBarX() {
        GuiSimpleScrolledSelectionListProxy a;
        return a.scrollDownButtonID;
    }
}

