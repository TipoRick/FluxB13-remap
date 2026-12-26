/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class GuiInventory
extends InventoryEffectRenderer {
    private float oldMouseX;
    private float oldMouseY = 1.0f;

    @Override
    public void updateScreen() {
        GuiInventory a;
        GuiInventory guiInventory = a;
        guiInventory.guiTop.clear();
        if (guiInventory.lastClickSlot.playerController.func_181040_m()) {
            a.lastClickSlot.displayGuiScreen(new GuiContainerCreative(a.lastClickSlot.thePlayer));
            return;
        }
        super.initGui();
    }

    /*
     * WARNING - void declaration
     */
    public GuiInventory(EntityPlayer entityPlayer) {
        super(a.openContainer);
        void a;
        GuiInventory a2;
    }

    @Override
    public void initGui() {
        GuiInventory a;
        if (a.lastClickSlot.playerController.func_181040_m()) {
            a.lastClickSlot.displayGuiScreen(new GuiContainerCreative(a.lastClickSlot.thePlayer));
        }
        a.updateActivePotionEffects();
    }

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiInventory a3;
        a3.guiLeft.drawString(I18n.format("container.crafting", new Object[0]), 86, 16, 0x404040);
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        GuiInventory a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiInventory guiInventory = a4;
        guiInventory.lastClickSlot.getTextureManager().deleteTexture(inventoryBackground);
        int a5 = guiInventory.guiTop;
        int a6 = guiInventory.xSize;
        GuiInventory guiInventory2 = a4;
        guiInventory.method2949(a5, a6, 0, 0, guiInventory2.touchUpY, guiInventory2.touchUpX);
        GuiInventory.drawEntityOnScreen(a5 + 51, a6 + 75, 30, (float)(a5 + 51) - a4.oldMouseX, (float)(a6 + 75 - 50) - a4.oldMouseY, a4.lastClickSlot.thePlayer);
    }

    public static void drawEntityOnScreen(int a, int a2, int a3, float a4, float a5, EntityLivingBase a6) {
        RenderManager a7;
        GlStateManager.disableColorLogic();
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate(a, a2, 50.0f);
        GlStateManager.scale(-a3, a3, a3);
        GlStateManager.clearColor(180.0f, 0.0f, 0.0f, 1.0f);
        EntityLivingBase entityLivingBase = a6;
        float a8 = entityLivingBase.cameraPitch;
        float a9 = entityLivingBase.prevDistanceWalkedModified;
        boolean a10 = entityLivingBase.isJumping;
        float a11 = entityLivingBase.limbSwing;
        float a12 = entityLivingBase.lastDamage;
        GlStateManager.clearColor(135.0f, 0.0f, 1.0f, 0.0f);
        RenderHelper.enableGUIStandardItemLighting();
        GlStateManager.clearColor(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(-((float)Math.atan(a5 / 40.0f)) * 20.0f, 1.0f, 0.0f, 0.0f);
        entityLivingBase.cameraPitch = (float)Math.atan(a4 / 40.0f) * 20.0f;
        entityLivingBase.prevDistanceWalkedModified = (float)Math.atan(a4 / 40.0f) * 40.0f;
        entityLivingBase.isJumping = -((float)Math.atan(a5 / 40.0f)) * 20.0f;
        entityLivingBase.lastDamage = entityLivingBase.prevDistanceWalkedModified;
        entityLivingBase.limbSwing = entityLivingBase.prevDistanceWalkedModified;
        GlStateManager.translate(0.0f, 0.0f, 0.0f);
        RenderManager renderManager = a7 = Minecraft.getMinecraft().getRenderManager();
        renderManager.setPlayerViewY(180.0f);
        renderManager.setDebugBoundingBox(false);
        a7.renderEntityWithPosYaw(a6, 0.0, 0.0, 0.0, 0.0f, 1.0f);
        a7.setDebugBoundingBox(true);
        EntityLivingBase entityLivingBase2 = a6;
        EntityLivingBase entityLivingBase3 = a6;
        entityLivingBase3.cameraPitch = a8;
        entityLivingBase3.prevDistanceWalkedModified = a9;
        entityLivingBase2.isJumping = a10;
        entityLivingBase2.limbSwing = a11;
        entityLivingBase2.lastDamage = a12;
        GlStateManager.pushMatrix();
        RenderHelper.<clinit>();
        GlStateManager.enableCull();
        GlStateManager.shadeModel(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
        GlStateManager.enableRescaleNormal();
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiInventory a2;
        if (a.width == 0) {
            GuiInventory guiInventory = a2;
            a2.lastClickSlot.displayGuiScreen(new GuiAchievements(guiInventory, guiInventory.lastClickSlot.thePlayer.getStatFileWriter()));
        }
        if (a.width == 1) {
            GuiInventory guiInventory = a2;
            a2.lastClickSlot.displayGuiScreen(new GuiStats(guiInventory, guiInventory.lastClickSlot.thePlayer.getStatFileWriter()));
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        GuiInventory a4;
        GuiInventory guiInventory = a4;
        void v1 = a3;
        super.drawScreen((int)v1, (int)a2, (float)a);
        guiInventory.oldMouseX = (float)v1;
        guiInventory.oldMouseY = n2;
    }
}

