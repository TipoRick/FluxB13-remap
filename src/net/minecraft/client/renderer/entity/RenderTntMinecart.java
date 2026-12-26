/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderMinecart;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;

public class RenderTntMinecart
extends RenderMinecart {
    public void func_180560_a(EntityMinecartTNT a, float a2, IBlockState a3) {
        RenderTntMinecart a4;
        int a5 = a.getFuseTicks();
        if (a5 > -1 && (float)a5 - a2 + 1.0f < 10.0f) {
            float a6 = 1.0f - ((float)a5 - a2 + 1.0f) / 10.0f;
            a6 = MathHelper.clamp_float(a6, 0.0f, 1.0f);
            a6 *= a6;
            a6 *= a6;
            float f = 1.0f + a6 * 0.3f;
            GlStateManager.scale(f, f, f);
        }
        super.func_180560_a(a, a2, a3);
        if (a5 > -1) {
            if (a5 / 5 % 2 == 0) {
                BlockRendererDispatcher a7 = Minecraft.getMinecraft().getBlockRendererDispatcher();
                GlStateManager.enableRescaleNormal();
                GlStateManager.disableAlpha();
                GlStateManager.enableFog();
                GlStateManager.blendFunc(770, 772);
                GlStateManager.color(1.0f, 1.0f, 1.0f, (1.0f - ((float)a5 - a2 + 1.0f) / 100.0f) * 0.8f);
                GlStateManager.disableRescaleNormal();
                a7.renderBlockBrightness(Blocks.air.getDefaultState(), 1.0f);
                GlStateManager.pushMatrix();
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.<clinit>();
                GlStateManager.enableColorLogic();
                GlStateManager.disableNormalize();
            }
        }
    }

    public RenderTntMinecart(RenderManager a) {
        super(a);
        RenderTntMinecart a2;
    }
}

