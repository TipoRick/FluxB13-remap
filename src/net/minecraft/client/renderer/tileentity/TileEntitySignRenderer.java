/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.tileentity;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraft.client.model.ModelSign;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class TileEntitySignRenderer
extends TileEntitySpecialRenderer {
    private final ModelSign model;
    private static final ResourceLocation SIGN_TEXTURE = new ResourceLocation("textures/entity/sign.png");

    public TileEntitySignRenderer() {
        ModelSign modelSign;
        TileEntitySignRenderer a;
        TileEntitySignRenderer tileEntitySignRenderer = a;
        modelSign.renderSign();
        tileEntitySignRenderer.model = modelSign;
    }

    public void renderTileEntityAt(TileEntitySign a, double a2, double a3, double a4, float a5, int a6) {
        TileEntitySignRenderer a7;
        float a8;
        int n;
        Block a9 = a.getBlockType();
        GlStateManager.disableRescaleNormal();
        float a10 = 0.6666667f;
        if (a9 == Blocks.brown_mushroom_block) {
            GlStateManager.translate((float)a2 + 0.5f, (float)a3 + 0.75f * a10, (float)a4 + 0.5f);
            float a11 = (float)(a.getBlockMetadata() * 360) / 16.0f;
            GlStateManager.clearColor(-a11, 0.0f, 1.0f, 0.0f);
            a7.model.signBoard.compiled = true;
            n = a6;
        } else {
            int a12 = a.getBlockMetadata();
            a8 = 0.0f;
            if (a12 == 2) {
                a8 = 180.0f;
            }
            if (a12 == 4) {
                a8 = 90.0f;
            }
            if (a12 == 5) {
                a8 = -90.0f;
            }
            GlStateManager.translate((float)a2 + 0.5f, (float)a3 + 0.75f * a10, (float)a4 + 0.5f);
            GlStateManager.clearColor(-a8, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(0.0f, -0.3125f, -0.4375f);
            n = a6;
            a7.model.signBoard.compiled = false;
        }
        if (n >= 0) {
            a7.bindTexture((ResourceLocation)((Object)model[a6]));
            GlStateManager.matrixMode(5890);
            GlStateManager.disableRescaleNormal();
            GlStateManager.scale(4.0f, 2.0f, 1.0f);
            GlStateManager.translate(0.0625f, 0.0625f, 0.0625f);
            GlStateManager.matrixMode(5888);
        } else {
            a7.bindTexture(SIGN_TEXTURE);
        }
        GlStateManager.enableAlpha();
        GlStateManager.disableRescaleNormal();
        float f = a10;
        GlStateManager.scale(f, -a10, -f);
        TileEntitySignRenderer tileEntitySignRenderer = a7;
        tileEntitySignRenderer.model();
        GlStateManager.pushMatrix();
        FontRenderer a13 = tileEntitySignRenderer.getFontRenderer();
        a8 = 0.015625f * a10;
        GlStateManager.translate(0.0f, 0.5f * a10, 0.07f * a10);
        float f2 = a8;
        GlStateManager.scale(f2, -a8, f2);
        GL11.glNormal3f((float)0.0f, (float)0.0f, (float)(-1.0f * a8));
        GlStateManager.depthMask(false);
        int a14 = 0;
        if (a6 < 0) {
            int a15;
            int n2 = a15 = 0;
            while (n2 < a.signText.length) {
                if (a.signText[a15] != null) {
                    String a16;
                    List a17 = GuiUtilRenderComponents.func_178908_a(a.signText[a15], 90, a13, false, true);
                    String string = a17 != null && a17.size() > 0 ? ((IChatComponent)a17.get(0)).getUnformattedTextForChat() : (a16 = "");
                    if (a15 == a.lineBeingEdited) {
                        a16 = new StringBuilder().insert(0, "> ").append(a16).append(" <").toString();
                        FontRenderer fontRenderer = a13;
                        fontRenderer.drawString(a16, -fontRenderer.getStringWidth(a16) / 2, a15 * 10 - a.signText.length * 5, a14);
                    } else {
                        FontRenderer fontRenderer = a13;
                        String string2 = a16;
                        fontRenderer.drawString(string2, -fontRenderer.getStringWidth(string2) / 2, a15 * 10 - a.signText.length * 5, a14);
                    }
                }
                n2 = ++a15;
            }
        }
        GlStateManager.depthMask(true);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.pushMatrix();
        if (a6 >= 0) {
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.matrixMode(5888);
        }
    }
}

