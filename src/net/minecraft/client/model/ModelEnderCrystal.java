/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;

public class ModelEnderCrystal
extends ModelBase {
    private ModelRenderer cube;
    private ModelRenderer glass;
    private ModelRenderer base;

    public ModelEnderCrystal(float f, boolean bl) {
        ModelEnderCrystal a;
        this.base = new ModelRenderer(a, "glass");
        a.base.setTextureSize(0, 0).addBox(-4.0f, -4.0f, -4.0f, 8, 8, 8);
        a.cube = new ModelRenderer(a, "cube");
        a.cube.setTextureSize(32, 0).addBox(-4.0f, -4.0f, -4.0f, 8, 8, 8);
        if (bl) {
            a.glass = new ModelRenderer(a, "base");
            a.glass.setTextureSize(0, 16).addBox(-6.0f, 0.0f, -6.0f, 12, 4, 12);
        }
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelEnderCrystal a8;
        GlStateManager.disableRescaleNormal();
        GlStateManager.scale(2.0f, 2.0f, 2.0f);
        GlStateManager.translate(0.0f, -0.5f, 0.0f);
        if (a8.glass != null) {
            a8.glass.render(a7);
        }
        GlStateManager.clearColor(a3, 0.0f, 1.0f, 0.0f);
        GlStateManager.translate(0.0f, 0.8f + a4, 0.0f);
        GlStateManager.clearColor(60.0f, 0.7071f, 0.0f, 0.7071f);
        ModelEnderCrystal modelEnderCrystal = a8;
        modelEnderCrystal.base.render(a7);
        float a9 = 0.875f;
        GlStateManager.scale(0.875f, 0.875f, 0.875f);
        GlStateManager.clearColor(60.0f, 0.7071f, 0.0f, 0.7071f);
        GlStateManager.clearColor(a3, 0.0f, 1.0f, 0.0f);
        modelEnderCrystal.base.render(a7);
        float f = a9;
        GlStateManager.scale(f, f, f);
        GlStateManager.clearColor(60.0f, 0.7071f, 0.0f, 0.7071f);
        GlStateManager.clearColor(a3, 0.0f, 1.0f, 0.0f);
        modelEnderCrystal.cube.render(a7);
        GlStateManager.pushMatrix();
    }
}

