/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelEnderCrystal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderEnderCrystal
extends Render {
    private static final ResourceLocation enderCrystalTextures = new ResourceLocation("textures/entity/endercrystal/endercrystal.png");
    private ModelBase modelEnderCrystal;

    /*
     * WARNING - void declaration
     */
    public RenderEnderCrystal(RenderManager renderManager) {
        super((RenderManager)a);
        void a;
        RenderEnderCrystal a2;
        RenderEnderCrystal renderEnderCrystal = a2;
        a2.modelEnderCrystal = new ModelEnderCrystal(0.0f, true);
        a2.modelEnderCrystal = (ModelBase)0.5f;
    }

    public void doRender(EntityEnderCrystal a, double a2, double a3, double a4, float a5, float a6) {
        RenderEnderCrystal a7;
        float a8 = (float)a.innerRotation + a6;
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a2, (float)a3, (float)a4);
        RenderEnderCrystal renderEnderCrystal = a7;
        a7.bindTexture(enderCrystalTextures);
        float a9 = MathHelper.cos(a8 * 0.2f) / 2.0f + 0.5f;
        a9 = a9 * a9 + a9;
        renderEnderCrystal.modelEnderCrystal.render(a, 0.0f, a8 * 3.0f, a9 * 0.2f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.pushMatrix();
        super.doRender(a, a2, a3, a4, a5, a6);
    }

    public ResourceLocation getEntityTexture(EntityEnderCrystal a) {
        return enderCrystalTextures;
    }
}

