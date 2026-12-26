/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.util.MathHelper;

public class ModelBat
extends ModelBase {
    private ModelRenderer batHead;
    private ModelRenderer batBody;
    private ModelRenderer batRightWing;
    private ModelRenderer batLeftWing;
    private ModelRenderer batOuterRightWing;
    private ModelRenderer batOuterLeftWing;

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelBat a8;
        ModelBat modelBat = a8;
        modelBat.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelBat.batRightWing.render(a7);
        modelBat.batHead.render(a7);
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelBat a8;
        if (((EntityBat)a7).getCanSpawnHere()) {
            float a9 = 57.295776f;
            ModelBat modelBat = a8;
            modelBat.batRightWing.offsetY = a5 / 57.295776f;
            modelBat.batRightWing.offsetZ = (float)Math.PI - a4 / 57.295776f;
            modelBat.batRightWing.textureHeight = (float)Math.PI;
            modelBat.batRightWing.setRotationPoint(0.0f, -2.0f, 0.0f);
            modelBat.batOuterLeftWing.setRotationPoint(-3.0f, 0.0f, 3.0f);
            modelBat.batBody.setRotationPoint(3.0f, 0.0f, 3.0f);
            modelBat.batHead.offsetY = (float)Math.PI;
            modelBat.batOuterLeftWing.offsetY = -0.15707964f;
            modelBat.batOuterLeftWing.offsetZ = -1.2566371f;
            modelBat.batLeftWing.offsetZ = -1.7278761f;
            modelBat.batBody.offsetY = a8.batOuterLeftWing.offsetY;
            modelBat.batBody.offsetZ = -a8.batOuterLeftWing.offsetZ;
            modelBat.batOuterRightWing.offsetZ = -a8.batLeftWing.offsetZ;
            return;
        }
        float a10 = 57.295776f;
        ModelBat modelBat = a8;
        modelBat.batRightWing.offsetY = a5 / 57.295776f;
        modelBat.batRightWing.offsetZ = a4 / 57.295776f;
        modelBat.batRightWing.textureHeight = 0.0f;
        modelBat.batRightWing.setRotationPoint(0.0f, 0.0f, 0.0f);
        modelBat.batOuterLeftWing.setRotationPoint(0.0f, 0.0f, 0.0f);
        modelBat.batBody.setRotationPoint(0.0f, 0.0f, 0.0f);
        modelBat.batHead.offsetY = 0.7853982f + MathHelper.sqrt_float(a3 * 0.1f) * 0.15f;
        modelBat.batHead.offsetZ = 0.0f;
        modelBat.batOuterLeftWing.offsetZ = MathHelper.sqrt_float(a3 * 1.3f) * (float)Math.PI * 0.25f;
        modelBat.batBody.offsetZ = -a8.batOuterLeftWing.offsetZ;
        modelBat.batLeftWing.offsetZ = a8.batOuterLeftWing.offsetZ * 0.5f;
        modelBat.batOuterRightWing.offsetZ = -a8.batOuterLeftWing.offsetZ * 0.5f;
    }

    public ModelBat() {
        ModelBat a;
        ModelBat modelBat = this;
        modelBat.textureWidth = 64;
        modelBat.batBody = (ModelRenderer)64;
        modelBat.batRightWing = new ModelRenderer(a, 0, 0);
        a.batRightWing.addBox(-3.0f, -3.0f, -3.0f, 6, 6, 6);
        ModelRenderer a2 = new ModelRenderer(a, 24, 0);
        a2.addBox(-4.0f, -6.0f, -2.0f, 3, 4, 1);
        a.batRightWing.addChild(a2);
        ModelRenderer a3 = new ModelRenderer(a, 24, 0);
        a3.isHidden = true;
        a3.addBox(1.0f, -6.0f, -2.0f, 3, 4, 1);
        a.batRightWing.addChild(a3);
        a.batHead = new ModelRenderer(a, 0, 16);
        a.batHead.addBox(-3.0f, 4.0f, -3.0f, 6, 12, 6);
        a.batHead.setTextureSize(0, 34).addBox(-5.0f, 16.0f, 0.0f, 10, 6, 1);
        a.batOuterLeftWing = new ModelRenderer(a, 42, 0);
        a.batOuterLeftWing.addBox(-12.0f, 1.0f, 1.5f, 10, 16, 1);
        a.batLeftWing = new ModelRenderer(a, 24, 16);
        a.batLeftWing.setRotationPoint(-12.0f, 1.0f, 1.5f);
        a.batLeftWing.addBox(-8.0f, 1.0f, 0.0f, 8, 12, 1);
        ModelBat modelBat2 = a;
        a.batBody = new ModelRenderer(a, 42, 0);
        modelBat2.batBody.isHidden = true;
        a.batBody.addBox(2.0f, 1.0f, 1.5f, 10, 16, 1);
        ModelBat modelBat3 = a;
        ModelBat modelBat4 = a;
        modelBat3.batOuterRightWing = new ModelRenderer(a, 24, 16);
        modelBat4.batOuterRightWing.isHidden = true;
        modelBat3.batOuterRightWing.setRotationPoint(12.0f, 1.0f, 1.5f);
        modelBat3.batOuterRightWing.addBox(0.0f, 1.0f, 0.0f, 8, 12, 1);
        ModelBat modelBat5 = a;
        ModelBat modelBat6 = a;
        modelBat5.batHead.addChild(modelBat6.batOuterLeftWing);
        modelBat5.batHead.addChild(a.batBody);
        modelBat6.batOuterLeftWing.addChild(a.batLeftWing);
        modelBat5.batBody.addChild(a.batOuterRightWing);
    }
}

