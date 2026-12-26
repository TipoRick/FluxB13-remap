/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelSpider
extends ModelBase {
    public ModelRenderer spiderHead;
    public ModelRenderer spiderNeck;
    public ModelRenderer spiderBody;
    public ModelRenderer spiderLeg1;
    public ModelRenderer spiderLeg2;
    public ModelRenderer spiderLeg3;
    public ModelRenderer spiderLeg4;
    public ModelRenderer spiderLeg5;
    public ModelRenderer spiderLeg6;
    public ModelRenderer spiderLeg7;
    public ModelRenderer spiderLeg8;

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelSpider a8;
        ModelSpider modelSpider = a8;
        ModelSpider modelSpider2 = a8;
        a8.spiderLeg2.offsetZ = a4 / 57.295776f;
        modelSpider2.spiderLeg2.offsetY = a5 / 57.295776f;
        float a9 = 0.7853982f;
        modelSpider.spiderLeg8.textureHeight = -a9;
        modelSpider2.spiderLeg5.textureHeight = a9;
        modelSpider.spiderHead.textureHeight = -a9 * 0.74f;
        modelSpider.spiderLeg4.textureHeight = a9 * 0.74f;
        modelSpider.spiderBody.textureHeight = -a9 * 0.74f;
        modelSpider.spiderLeg1.textureHeight = a9 * 0.74f;
        modelSpider.spiderLeg6.textureHeight = -a9;
        modelSpider.spiderNeck.textureHeight = a9;
        float a10 = -0.0f;
        float a11 = 0.3926991f;
        modelSpider.spiderLeg8.offsetZ = a11 * 2.0f + a10;
        modelSpider.spiderLeg5.offsetZ = -a11 * 2.0f - a10;
        modelSpider.spiderHead.offsetZ = a11 * 1.0f + a10;
        modelSpider.spiderLeg4.offsetZ = -a11 * 1.0f - a10;
        modelSpider.spiderBody.offsetZ = -a11 * 1.0f + a10;
        modelSpider.spiderLeg1.offsetZ = a11 * 1.0f - a10;
        modelSpider.spiderLeg6.offsetZ = -a11 * 2.0f + a10;
        modelSpider.spiderNeck.offsetZ = a11 * 2.0f - a10;
        float a12 = -(MathHelper.sqrt_float(a * 0.6662f * 2.0f + 0.0f) * 0.4f) * a2;
        float a13 = -(MathHelper.sqrt_float(a * 0.6662f * 2.0f + (float)Math.PI) * 0.4f) * a2;
        float a14 = -(MathHelper.sqrt_float(a * 0.6662f * 2.0f + 1.5707964f) * 0.4f) * a2;
        float a15 = -(MathHelper.sqrt_float(a * 0.6662f * 2.0f + 4.712389f) * 0.4f) * a2;
        float a16 = Math.abs(MathHelper.cos(a * 0.6662f + 0.0f) * 0.4f) * a2;
        float a17 = Math.abs(MathHelper.cos(a * 0.6662f + (float)Math.PI) * 0.4f) * a2;
        float a18 = Math.abs(MathHelper.cos(a * 0.6662f + 1.5707964f) * 0.4f) * a2;
        float a19 = Math.abs(MathHelper.cos(a * 0.6662f + 4.712389f) * 0.4f) * a2;
        modelSpider.spiderLeg8.offsetZ += a12;
        modelSpider.spiderLeg5.offsetZ += -a12;
        modelSpider.spiderHead.offsetZ += a13;
        modelSpider.spiderLeg4.offsetZ += -a13;
        modelSpider.spiderBody.offsetZ += a14;
        modelSpider.spiderLeg1.offsetZ += -a14;
        modelSpider.spiderLeg6.offsetZ += a15;
        modelSpider.spiderNeck.offsetZ += -a15;
        modelSpider.spiderLeg8.textureHeight += a16;
        modelSpider.spiderLeg5.textureHeight += -a16;
        modelSpider.spiderHead.textureHeight += a17;
        modelSpider.spiderLeg4.textureHeight += -a17;
        modelSpider.spiderBody.textureHeight += a18;
        modelSpider.spiderLeg1.textureHeight += -a18;
        modelSpider.spiderLeg6.textureHeight += a19;
        modelSpider.spiderNeck.textureHeight += -a19;
    }

    public ModelSpider() {
        ModelSpider a;
        ModelSpider modelSpider = a;
        ModelSpider modelSpider2 = a;
        float a2 = 0.0f;
        int a3 = 15;
        ModelSpider modelSpider3 = a;
        modelSpider.spiderLeg2 = new ModelRenderer(a, 32, 4);
        modelSpider2.spiderLeg2.method1829(-4.0f, -4.0f, -8.0f, 8, 8, 8, a2);
        modelSpider.spiderLeg2.setRotationPoint(0.0f, a3, -3.0f);
        ModelSpider modelSpider4 = a;
        modelSpider.spiderLeg7 = new ModelRenderer(a, 0, 0);
        modelSpider.spiderLeg7.method1829(-3.0f, -3.0f, -3.0f, 6, 6, 6, a2);
        modelSpider.spiderLeg7.setRotationPoint(0.0f, a3, 0.0f);
        ModelSpider modelSpider5 = a;
        modelSpider.spiderLeg3 = new ModelRenderer(a, 0, 12);
        modelSpider.spiderLeg3.method1829(-5.0f, -4.0f, -6.0f, 10, 8, 12, a2);
        modelSpider.spiderLeg3.setRotationPoint(0.0f, a3, 9.0f);
        ModelSpider modelSpider6 = a;
        modelSpider.spiderLeg8 = new ModelRenderer(a, 18, 0);
        modelSpider.spiderLeg8.method1829(-15.0f, -1.0f, -1.0f, 16, 2, 2, a2);
        modelSpider.spiderLeg8.setRotationPoint(-4.0f, a3, 2.0f);
        ModelSpider modelSpider7 = a;
        modelSpider.spiderLeg5 = new ModelRenderer(a, 18, 0);
        modelSpider.spiderLeg5.method1829(-1.0f, -1.0f, -1.0f, 16, 2, 2, a2);
        modelSpider.spiderLeg5.setRotationPoint(4.0f, a3, 2.0f);
        ModelSpider modelSpider8 = a;
        modelSpider.spiderHead = new ModelRenderer(a, 18, 0);
        modelSpider.spiderHead.method1829(-15.0f, -1.0f, -1.0f, 16, 2, 2, a2);
        modelSpider.spiderHead.setRotationPoint(-4.0f, a3, 1.0f);
        ModelSpider modelSpider9 = a;
        modelSpider.spiderLeg4 = new ModelRenderer(a, 18, 0);
        modelSpider.spiderLeg4.method1829(-1.0f, -1.0f, -1.0f, 16, 2, 2, a2);
        modelSpider.spiderLeg4.setRotationPoint(4.0f, a3, 1.0f);
        ModelSpider modelSpider10 = a;
        modelSpider.spiderBody = new ModelRenderer(a, 18, 0);
        modelSpider.spiderBody.method1829(-15.0f, -1.0f, -1.0f, 16, 2, 2, a2);
        modelSpider.spiderBody.setRotationPoint(-4.0f, a3, 0.0f);
        ModelSpider modelSpider11 = a;
        modelSpider.spiderLeg1 = new ModelRenderer(a, 18, 0);
        modelSpider.spiderLeg1.method1829(-1.0f, -1.0f, -1.0f, 16, 2, 2, a2);
        modelSpider.spiderLeg1.setRotationPoint(4.0f, a3, 0.0f);
        ModelSpider modelSpider12 = a;
        modelSpider.spiderLeg6 = new ModelRenderer(a, 18, 0);
        modelSpider.spiderLeg6.method1829(-15.0f, -1.0f, -1.0f, 16, 2, 2, a2);
        modelSpider.spiderLeg6.setRotationPoint(-4.0f, a3, -1.0f);
        ModelSpider modelSpider13 = a;
        modelSpider.spiderNeck = new ModelRenderer(a, 18, 0);
        modelSpider.spiderNeck.method1829(-1.0f, -1.0f, -1.0f, 16, 2, 2, a2);
        modelSpider.spiderNeck.setRotationPoint(4.0f, a3, -1.0f);
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelSpider a8;
        ModelSpider modelSpider = a8;
        modelSpider.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelSpider.spiderLeg2.render(a7);
        modelSpider.spiderLeg7.render(a7);
        modelSpider.spiderLeg3.render(a7);
        modelSpider.spiderLeg8.render(a7);
        modelSpider.spiderLeg5.render(a7);
        modelSpider.spiderHead.render(a7);
        modelSpider.spiderLeg4.render(a7);
        modelSpider.spiderBody.render(a7);
        modelSpider.spiderLeg1.render(a7);
        modelSpider.spiderLeg6.render(a7);
        modelSpider.spiderNeck.render(a7);
    }
}

