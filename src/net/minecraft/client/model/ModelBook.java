/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBook
extends ModelBase {
    public ModelRenderer coverRight;
    public ModelRenderer coverLeft;
    public ModelRenderer pagesRight;
    public ModelRenderer pagesLeft;
    public ModelRenderer flippingPageRight;
    public ModelRenderer flippingPageLeft;
    public ModelRenderer bookSpine;

    public ModelBook() {
        ModelBook a;
        ModelBook modelBook = a;
        ModelBook modelBook2 = a;
        modelBook.flippingPageLeft = new ModelRenderer(a).setTextureSize(0, 0).addBox(-6.0f, -5.0f, 0.0f, 6, 10, 0);
        ModelBook modelBook3 = a;
        modelBook2.coverRight = new ModelRenderer(a).setTextureSize(16, 0).addBox(0.0f, -5.0f, 0.0f, 6, 10, 0);
        ModelBook modelBook4 = a;
        modelBook.pagesRight = new ModelRenderer(a).setTextureSize(0, 10).addBox(0.0f, -4.0f, -0.99f, 5, 8, 1);
        ModelBook modelBook5 = a;
        modelBook.bookSpine = new ModelRenderer(a).setTextureSize(12, 10).addBox(0.0f, -4.0f, -0.01f, 5, 8, 1);
        ModelBook modelBook6 = a;
        modelBook.pagesLeft = new ModelRenderer(a).setTextureSize(24, 10).addBox(0.0f, -4.0f, 0.0f, 5, 8, 0);
        ModelBook modelBook7 = a;
        modelBook.coverLeft = new ModelRenderer(a).setTextureSize(24, 10).addBox(0.0f, -4.0f, 0.0f, 5, 8, 0);
        ModelBook modelBook8 = a;
        modelBook.flippingPageRight = new ModelRenderer(a).setTextureSize(12, 0).addBox(-1.0f, -5.0f, 0.0f, 2, 10, 0);
        modelBook.flippingPageLeft.setRotationPoint(0.0f, 0.0f, -1.0f);
        modelBook.coverRight.setRotationPoint(0.0f, 0.0f, 1.0f);
        modelBook.flippingPageRight.offsetZ = 1.5707964f;
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelBook a8;
        float a9 = (MathHelper.cos(a * 0.02f) * 0.1f + 1.25f) * a4;
        ModelBook modelBook = a8;
        modelBook.flippingPageLeft.offsetZ = (float)Math.PI + a9;
        modelBook.coverRight.offsetZ = -a9;
        modelBook.pagesRight.offsetZ = a9;
        modelBook.bookSpine.offsetZ = -a9;
        float f = a9;
        modelBook.pagesLeft.offsetZ = f - f * 2.0f * a2;
        float f2 = a9;
        modelBook.coverLeft.offsetZ = f2 - f2 * 2.0f * a3;
        modelBook.pagesRight.rotationPointY = MathHelper.cos(a9);
        modelBook.bookSpine.rotationPointY = MathHelper.cos(a9);
        modelBook.pagesLeft.rotationPointY = MathHelper.cos(a9);
        modelBook.coverLeft.rotationPointY = MathHelper.cos(a9);
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelBook a8;
        ModelBook modelBook = a8;
        modelBook.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelBook.flippingPageLeft.render(a7);
        modelBook.coverRight.render(a7);
        modelBook.flippingPageRight.render(a7);
        modelBook.pagesRight.render(a7);
        modelBook.bookSpine.render(a7);
        modelBook.pagesLeft.render(a7);
        modelBook.coverLeft.render(a7);
    }
}

