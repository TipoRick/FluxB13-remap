/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import java.awt.Color;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.ResourceLocation;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class2798;
import today.flux.module.implement.Render.StorageESP;

public class TileEntityEnderChestRenderer
extends TileEntitySpecialRenderer {
    private static final ResourceLocation ENDER_CHEST_TEXTURE = new ResourceLocation("textures/entity/chest/ender.png");
    private ModelChest field_147521_c;

    public TileEntityEnderChestRenderer() {
        TileEntityEnderChestRenderer a;
        TileEntityEnderChestRenderer tileEntityEnderChestRenderer = a;
        tileEntityEnderChestRenderer.field_147521_c = new ModelChest();
    }

    public void renderTileEntityAt(TileEntityEnderChest a, double a2, double a3, double a4, float a5, int a6) {
        TileEntityEnderChestRenderer a7;
        int a8 = 0;
        if (a.isInvalid()) {
            a8 = a.getBlockMetadata();
        }
        if (a6 >= 0) {
            a7.bindTexture(ENDER_CHEST_TEXTURE[a6]);
            GlStateManager.matrixMode(5890);
            GlStateManager.disableRescaleNormal();
            GlStateManager.scale(4.0f, 4.0f, 1.0f);
            GlStateManager.translate(0.0625f, 0.0625f, 0.0625f);
            GlStateManager.matrixMode(5888);
        } else {
            a7.bindTexture(ENDER_CHEST_TEXTURE);
        }
        GlStateManager.disableRescaleNormal();
        GlStateManager.enableAlpha();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.translate((float)a2, (float)a3 + 1.0f, (float)a4 + 1.0f);
        GlStateManager.scale(1.0f, -1.0f, -1.0f);
        GlStateManager.translate(0.5f, 0.5f, 0.5f);
        int a9 = 0;
        if (a8 == 2) {
            a9 = 180;
        }
        if (a8 == 3) {
            a9 = 0;
        }
        if (a8 == 4) {
            a9 = 90;
        }
        if (a8 == 5) {
            a9 = -90;
        }
        GlStateManager.clearColor(a9, 0.0f, 1.0f, 0.0f);
        GlStateManager.translate(-0.5f, -0.5f, -0.5f);
        TileEntityEnderChest tileEntityEnderChest = a;
        float a10 = tileEntityEnderChest.lidAngle + (tileEntityEnderChest.prevLidAngle - a.lidAngle) * a5;
        float f = a10 = 1.0f - a10;
        a10 = 1.0f - f * f * a10;
        a7.field_147521_c.chestBelow.offsetY = -(a10 * (float)Math.PI / 2.0f);
        boolean a11 = Class2798.storageESP.isEnabled() && StorageESP.enderchest.getValue().booleanValue();
        if (a11 && a.isInvalid()) {
            TileEntityEnderChestRenderer tileEntityEnderChestRenderer = a7;
            tileEntityEnderChestRenderer.field_147521_c.renderAll();
            RenderUtil.method606();
            tileEntityEnderChestRenderer.field_147521_c.renderAll();
            RenderUtil.method616();
            tileEntityEnderChestRenderer.field_147521_c.renderAll();
            RenderUtil.method628();
            RenderUtil.method617(new Color(26, 129, 112).getRGB());
            tileEntityEnderChestRenderer.field_147521_c.renderAll();
            RenderUtil.method661();
        } else {
            a7.field_147521_c.renderAll();
        }
        GlStateManager.enableCull();
        GlStateManager.pushMatrix();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (a6 >= 0) {
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.matrixMode(5888);
        }
    }
}

