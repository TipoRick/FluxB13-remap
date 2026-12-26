/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelSnowMan
extends ModelBase {
    public ModelRenderer body;
    public ModelRenderer bottomBody;
    public ModelRenderer head;
    public ModelRenderer rightHand;
    public ModelRenderer leftHand;

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelSnowMan a8;
        ModelSnowMan modelSnowMan = a8;
        super.setRotationAngles(a, a2, a3, a4, a5, a6, a7);
        modelSnowMan.head.offsetZ = a4 / 57.295776f;
        modelSnowMan.head.offsetY = a5 / 57.295776f;
        modelSnowMan.bottomBody.offsetZ = a4 / 57.295776f * 0.25f;
        float a9 = MathHelper.cos(modelSnowMan.bottomBody.offsetZ);
        float a10 = MathHelper.sqrt_float(modelSnowMan.bottomBody.offsetZ);
        modelSnowMan.leftHand.textureHeight = 1.0f;
        modelSnowMan.body.textureHeight = -1.0f;
        modelSnowMan.leftHand.offsetZ = 0.0f + a8.bottomBody.offsetZ;
        modelSnowMan.body.offsetZ = (float)Math.PI + a8.bottomBody.offsetZ;
        modelSnowMan.leftHand.rotationPointY = a10 * 5.0f;
        modelSnowMan.leftHand.rotationPointZ = -a9 * 5.0f;
        modelSnowMan.body.rotationPointY = -a10 * 5.0f;
        modelSnowMan.body.rotationPointZ = a9 * 5.0f;
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelSnowMan a8;
        ModelSnowMan modelSnowMan = a8;
        modelSnowMan.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelSnowMan.bottomBody.render(a7);
        modelSnowMan.rightHand.render(a7);
        modelSnowMan.head.render(a7);
        modelSnowMan.leftHand.render(a7);
        modelSnowMan.body.render(a7);
    }

    public ModelSnowMan() {
        ModelSnowMan a;
        ModelSnowMan modelSnowMan = a;
        ModelSnowMan modelSnowMan2 = a;
        float a2 = 4.0f;
        float a3 = 0.0f;
        ModelSnowMan modelSnowMan3 = a;
        modelSnowMan.head = new ModelRenderer(a, 0, 0).setTextureOffset(64, 64);
        modelSnowMan2.head.method1829(-4.0f, -8.0f, -4.0f, 8, 8, 8, a3 - 0.5f);
        modelSnowMan.head.setRotationPoint(0.0f, 0.0f + a2, 0.0f);
        ModelSnowMan modelSnowMan4 = a;
        modelSnowMan.leftHand = new ModelRenderer(a, 32, 0).setTextureOffset(64, 64);
        modelSnowMan.leftHand.method1829(-1.0f, 0.0f, -1.0f, 12, 2, 2, a3 - 0.5f);
        modelSnowMan.leftHand.setRotationPoint(0.0f, 0.0f + a2 + 9.0f - 7.0f, 0.0f);
        ModelSnowMan modelSnowMan5 = a;
        modelSnowMan.body = new ModelRenderer(a, 32, 0).setTextureOffset(64, 64);
        modelSnowMan.body.method1829(-1.0f, 0.0f, -1.0f, 12, 2, 2, a3 - 0.5f);
        modelSnowMan.body.setRotationPoint(0.0f, 0.0f + a2 + 9.0f - 7.0f, 0.0f);
        ModelSnowMan modelSnowMan6 = a;
        modelSnowMan.bottomBody = new ModelRenderer(a, 0, 16).setTextureOffset(64, 64);
        modelSnowMan.bottomBody.method1829(-5.0f, -10.0f, -5.0f, 10, 10, 10, a3 - 0.5f);
        modelSnowMan.bottomBody.setRotationPoint(0.0f, 0.0f + a2 + 9.0f, 0.0f);
        ModelSnowMan modelSnowMan7 = a;
        modelSnowMan.rightHand = new ModelRenderer(a, 0, 36).setTextureOffset(64, 64);
        modelSnowMan.rightHand.method1829(-6.0f, -12.0f, -6.0f, 12, 12, 12, a3 - 0.5f);
        modelSnowMan.rightHand.setRotationPoint(0.0f, 0.0f + a2 + 20.0f, 0.0f);
    }
}

