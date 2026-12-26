/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class TileEntityEnchantmentTableRenderer
extends TileEntitySpecialRenderer {
    private ModelBook field_147541_c;
    private static final ResourceLocation TEXTURE_BOOK = new ResourceLocation("textures/entity/enchanting_table_book.png");

    public TileEntityEnchantmentTableRenderer() {
        TileEntityEnchantmentTableRenderer a;
        TileEntityEnchantmentTableRenderer tileEntityEnchantmentTableRenderer = a;
        tileEntityEnchantmentTableRenderer.field_147541_c = new ModelBook();
    }

    /*
     * WARNING - void declaration
     */
    public void renderTileEntityAt(TileEntityEnchantmentTable a, double a2, double a3, double a4, float a5, int a6) {
        void a7;
        TileEntityEnchantmentTableRenderer a8;
        float a9;
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a2 + 0.5f, (float)a3 + 0.75f, (float)a4 + 0.5f);
        TileEntityEnchantmentTable tileEntityEnchantmentTable = a;
        float f = (float)tileEntityEnchantmentTable.tickCount + a5;
        GlStateManager.translate(0.0f, 0.1f + MathHelper.cos(f * 0.1f) * 0.01f, 0.0f);
        float f2 = a9 = tileEntityEnchantmentTable.pageFlip - a.bookSpreadPrev;
        while (f2 >= (float)Math.PI) {
            f2 = a9 - (float)Math.PI * 2;
        }
        float f3 = a9;
        while (f3 < (float)(-Math.PI)) {
            f3 = a9 + (float)Math.PI * 2;
        }
        TileEntityEnchantmentTable tileEntityEnchantmentTable2 = a;
        GlStateManager.clearColor(-(tileEntityEnchantmentTable2.bookSpreadPrev + a9 * a5) * 180.0f / (float)Math.PI, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(80.0f, 0.0f, 0.0f, 1.0f);
        a8.bindTexture(TEXTURE_BOOK);
        TileEntityEnchantmentTable tileEntityEnchantmentTable3 = a;
        float a10 = tileEntityEnchantmentTable2.field_145924_q + (tileEntityEnchantmentTable3.bookSpread - tileEntityEnchantmentTable3.field_145924_q) * a5 + 0.25f;
        TileEntityEnchantmentTable tileEntityEnchantmentTable4 = a;
        float a11 = a.field_145924_q + (tileEntityEnchantmentTable4.bookSpread - tileEntityEnchantmentTable4.field_145924_q) * a5 + 0.75f;
        float f4 = a10;
        a10 = (f4 - (float)MathHelper.func_154353_e(f4)) * 1.6f - 0.3f;
        float f5 = a11;
        a11 = (f5 - (float)MathHelper.func_154353_e(f5)) * 1.6f - 0.3f;
        if (a10 < 0.0f) {
            a10 = 0.0f;
        }
        if (a11 < 0.0f) {
            a11 = 0.0f;
        }
        if (a10 > 1.0f) {
            a10 = 1.0f;
        }
        if (a11 > 1.0f) {
            a11 = 1.0f;
        }
        TileEntityEnchantmentTable tileEntityEnchantmentTable5 = a;
        float a12 = tileEntityEnchantmentTable5.field_145932_k + (tileEntityEnchantmentTable5.pageFlipPrev - a.field_145932_k) * a5;
        GlStateManager.disableFog();
        a8.field_147541_c.render(null, (float)a7, a10, a11, a12, 0.0f, 0.0625f);
        GlStateManager.pushMatrix();
    }
}

