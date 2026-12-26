/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelChicken
extends ModelBase {
    public ModelRenderer head;
    public ModelRenderer body;
    public ModelRenderer rightLeg;
    public ModelRenderer leftLeg;
    public ModelRenderer rightWing;
    public ModelRenderer leftWing;
    public ModelRenderer bill;
    public ModelRenderer chin;

    public ModelChicken() {
        ModelChicken a;
        ModelChicken modelChicken = a;
        ModelChicken modelChicken2 = a;
        int a2 = 16;
        ModelChicken modelChicken3 = a;
        modelChicken.leftWing = new ModelRenderer(a, 0, 0);
        modelChicken2.leftWing.method1829(-2.0f, -6.0f, -2.0f, 4, 6, 3, 0.0f);
        modelChicken.leftWing.setRotationPoint(0.0f, -1 + a2, -4.0f);
        ModelChicken modelChicken4 = a;
        modelChicken.chin = new ModelRenderer(a, 14, 0);
        modelChicken.chin.method1829(-2.0f, -4.0f, -4.0f, 4, 2, 2, 0.0f);
        modelChicken.chin.setRotationPoint(0.0f, -1 + a2, -4.0f);
        ModelChicken modelChicken5 = a;
        modelChicken.bill = new ModelRenderer(a, 14, 4);
        modelChicken.bill.method1829(-1.0f, -2.0f, -3.0f, 2, 2, 2, 0.0f);
        modelChicken.bill.setRotationPoint(0.0f, -1 + a2, -4.0f);
        ModelChicken modelChicken6 = a;
        modelChicken.rightLeg = new ModelRenderer(a, 0, 9);
        modelChicken.rightLeg.method1829(-3.0f, -4.0f, -3.0f, 6, 8, 6, 0.0f);
        modelChicken.rightLeg.setRotationPoint(0.0f, a2, 0.0f);
        ModelChicken modelChicken7 = a;
        modelChicken.head = new ModelRenderer(a, 26, 0);
        modelChicken.head.addBox(-1.0f, 0.0f, -3.0f, 3, 5, 3);
        a.head.setRotationPoint(-2.0f, 3 + a2, 1.0f);
        a.body = new ModelRenderer(a, 26, 0);
        a.body.addBox(-1.0f, 0.0f, -3.0f, 3, 5, 3);
        a.body.setRotationPoint(1.0f, 3 + a2, 1.0f);
        a.rightWing = new ModelRenderer(a, 24, 13);
        a.rightWing.addBox(0.0f, 0.0f, -3.0f, 1, 4, 6);
        a.rightWing.setRotationPoint(-4.0f, -3 + a2, 0.0f);
        a.leftLeg = new ModelRenderer(a, 24, 13);
        a.leftLeg.addBox(-1.0f, 0.0f, -3.0f, 1, 4, 6);
        a.leftLeg.setRotationPoint(4.0f, -3 + a2, 0.0f);
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelChicken a8;
        ModelChicken modelChicken = a8;
        modelChicken.leftWing.offsetY = a5 / 57.295776f;
        modelChicken.leftWing.offsetZ = a4 / 57.295776f;
        modelChicken.chin.offsetY = a8.leftWing.offsetY;
        modelChicken.chin.offsetZ = a8.leftWing.offsetZ;
        modelChicken.bill.offsetY = a8.leftWing.offsetY;
        modelChicken.bill.offsetZ = a8.leftWing.offsetZ;
        modelChicken.rightLeg.offsetY = 1.5707964f;
        modelChicken.head.offsetY = MathHelper.sqrt_float(a * 0.6662f) * 1.4f * a2;
        modelChicken.body.offsetY = MathHelper.sqrt_float(a * 0.6662f + (float)Math.PI) * 1.4f * a2;
        modelChicken.rightWing.textureHeight = a3;
        modelChicken.leftLeg.textureHeight = -a3;
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelChicken a8;
        ModelChicken modelChicken = a8;
        modelChicken.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        if (modelChicken.rightLeg != false) {
            float a9 = 2.0f;
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate(0.0f, 5.0f * a7, 2.0f * a7);
            ModelChicken modelChicken2 = a8;
            ModelChicken modelChicken3 = a8;
            ModelChicken modelChicken4 = a8;
            modelChicken4.leftWing.render(a7);
            modelChicken4.chin.render(a7);
            modelChicken3.bill.render(a7);
            GlStateManager.pushMatrix();
            GlStateManager.disableRescaleNormal();
            GlStateManager.scale(1.0f / a9, 1.0f / a9, 1.0f / a9);
            GlStateManager.translate(0.0f, 24.0f * a7, 0.0f);
            modelChicken2.rightLeg.render(a7);
            modelChicken3.head.render(a7);
            modelChicken2.body.render(a7);
            modelChicken2.rightWing.render(a7);
            modelChicken2.leftLeg.render(a7);
            GlStateManager.pushMatrix();
            return;
        }
        ModelChicken modelChicken5 = a8;
        modelChicken5.leftWing.render(a7);
        modelChicken5.chin.render(a7);
        modelChicken5.bill.render(a7);
        modelChicken5.rightLeg.render(a7);
        modelChicken5.head.render(a7);
        modelChicken5.body.render(a7);
        modelChicken5.rightWing.render(a7);
        modelChicken5.leftLeg.render(a7);
    }
}

