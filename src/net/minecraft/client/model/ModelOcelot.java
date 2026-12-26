/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.util.MathHelper;

public class ModelOcelot
extends ModelBase {
    public ModelRenderer ocelotBackLeftLeg;
    public ModelRenderer ocelotBackRightLeg;
    public ModelRenderer ocelotFrontLeftLeg;
    public ModelRenderer ocelotFrontRightLeg;
    public ModelRenderer ocelotTail;
    public ModelRenderer ocelotTail2;
    public int field_78163_i;
    public ModelRenderer ocelotHead;
    public ModelRenderer ocelotBody;

    public ModelOcelot() {
        ModelOcelot a;
        ModelOcelot modelOcelot = this;
        ModelOcelot modelOcelot2 = this;
        this.field_78163_i = 1;
        modelOcelot2.setTextureOffset("head.main", 0, 0);
        modelOcelot2.setTextureOffset("head.nose", 0, 24);
        modelOcelot.setTextureOffset("head.ear1", 0, 10);
        modelOcelot.setTextureOffset("head.ear2", 6, 10);
        modelOcelot.ocelotBackRightLeg = new ModelRenderer(a, "head");
        a.ocelotBackRightLeg.addBox("main", -2.5f, -2.0f, -3.0f, 5, 4, 5);
        a.ocelotBackRightLeg.addBox("nose", -1.5f, 0.0f, -4.0f, 3, 2, 2);
        a.ocelotBackRightLeg.addBox("ear1", -2.0f, -3.0f, 0.0f, 1, 1, 2);
        a.ocelotBackRightLeg.addBox("ear2", 1.0f, -3.0f, 0.0f, 1, 1, 2);
        ModelOcelot modelOcelot3 = a;
        modelOcelot3.ocelotBackRightLeg.setRotationPoint(0.0f, 15.0f, -9.0f);
        modelOcelot3.ocelotTail2 = new ModelRenderer(a, 20, 0);
        a.ocelotTail2.method1829(-2.0f, 3.0f, -8.0f, 4, 16, 6, 0.0f);
        modelOcelot3.ocelotTail2.setRotationPoint(0.0f, 12.0f, -10.0f);
        ModelOcelot modelOcelot4 = a;
        modelOcelot3.ocelotHead = new ModelRenderer(a, 0, 15);
        modelOcelot3.ocelotHead.addBox(-0.5f, 0.0f, 0.0f, 1, 8, 1);
        ModelOcelot modelOcelot5 = a;
        modelOcelot5.ocelotHead.offsetY = 0.9f;
        modelOcelot5.ocelotHead.setRotationPoint(0.0f, 15.0f, 8.0f);
        ModelOcelot modelOcelot6 = a;
        a.ocelotFrontLeftLeg = new ModelRenderer(a, 4, 15);
        modelOcelot5.ocelotFrontLeftLeg.addBox(-0.5f, 0.0f, 0.0f, 1, 8, 1);
        a.ocelotFrontLeftLeg.setRotationPoint(0.0f, 20.0f, 14.0f);
        a.ocelotBody = new ModelRenderer(a, 8, 13);
        a.ocelotBody.addBox(-1.0f, 0.0f, 1.0f, 2, 6, 2);
        a.ocelotBody.setRotationPoint(1.1f, 18.0f, 5.0f);
        a.ocelotTail = new ModelRenderer(a, 8, 13);
        a.ocelotTail.addBox(-1.0f, 0.0f, 1.0f, 2, 6, 2);
        a.ocelotTail.setRotationPoint(-1.1f, 18.0f, 5.0f);
        a.ocelotFrontRightLeg = new ModelRenderer(a, 40, 0);
        a.ocelotFrontRightLeg.addBox(-1.0f, 0.0f, 0.0f, 2, 10, 2);
        a.ocelotFrontRightLeg.setRotationPoint(1.2f, 13.8f, -5.0f);
        a.ocelotBackLeftLeg = new ModelRenderer(a, 40, 0);
        a.ocelotBackLeftLeg.addBox(-1.0f, 0.0f, 0.0f, 2, 10, 2);
        a.ocelotBackLeftLeg.setRotationPoint(-1.2f, 13.8f, -5.0f);
    }

    @Override
    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
        ModelOcelot a5;
        EntityOcelot a6 = (EntityOcelot)a;
        ModelOcelot modelOcelot = a5;
        modelOcelot.ocelotTail2.rotateAngleX = 12.0f;
        modelOcelot.ocelotTail2.rotationPointZ = -10.0f;
        modelOcelot.ocelotBackRightLeg.rotateAngleX = 15.0f;
        modelOcelot.ocelotBackRightLeg.rotationPointZ = -9.0f;
        modelOcelot.ocelotHead.rotateAngleX = 15.0f;
        modelOcelot.ocelotHead.rotationPointZ = 8.0f;
        modelOcelot.ocelotFrontLeftLeg.rotateAngleX = 20.0f;
        modelOcelot.ocelotFrontLeftLeg.rotationPointZ = 14.0f;
        a5.ocelotBackLeftLeg.rotateAngleX = 13.8f;
        modelOcelot.ocelotFrontRightLeg.rotateAngleX = 13.8f;
        ModelOcelot modelOcelot2 = a5;
        modelOcelot2.ocelotBackLeftLeg.rotationPointZ = -5.0f;
        modelOcelot2.ocelotFrontRightLeg.rotationPointZ = -5.0f;
        ModelOcelot modelOcelot3 = a5;
        modelOcelot3.ocelotTail.rotateAngleX = 18.0f;
        modelOcelot3.ocelotBody.rotateAngleX = 18.0f;
        ModelOcelot modelOcelot4 = a5;
        modelOcelot4.ocelotTail.rotationPointZ = 5.0f;
        modelOcelot4.ocelotBody.rotationPointZ = 5.0f;
        a5.ocelotHead.offsetY = 0.9f;
        if (a6.isSilent()) {
            ModelOcelot modelOcelot5 = a5;
            ModelOcelot modelOcelot6 = a5;
            modelOcelot6.ocelotTail2.rotateAngleX += 1.0f;
            modelOcelot6.ocelotBackRightLeg.rotateAngleX += 2.0f;
            modelOcelot6.ocelotHead.rotateAngleX += 1.0f;
            modelOcelot6.ocelotFrontLeftLeg.rotateAngleX += -4.0f;
            modelOcelot6.ocelotFrontLeftLeg.rotationPointZ += 2.0f;
            modelOcelot5.ocelotHead.offsetY = 1.5707964f;
            modelOcelot5.ocelotFrontLeftLeg.offsetY = 1.5707964f;
            modelOcelot5.field_78163_i = 0;
            return;
        }
        if (a6.sendCommandFeedback()) {
            ModelOcelot modelOcelot7 = a5;
            ModelOcelot modelOcelot8 = a5;
            a5.ocelotFrontLeftLeg.rotateAngleX = modelOcelot8.ocelotHead.rotateAngleX;
            modelOcelot8.ocelotFrontLeftLeg.rotationPointZ += 2.0f;
            modelOcelot7.ocelotHead.offsetY = 1.5707964f;
            modelOcelot7.ocelotFrontLeftLeg.offsetY = 1.5707964f;
            modelOcelot7.field_78163_i = 2;
            return;
        }
        if (a6.isSitting()) {
            a5.ocelotTail2.offsetY = 0.7853982f;
            ModelOcelot modelOcelot9 = a5;
            modelOcelot9.ocelotTail2.rotateAngleX += -4.0f;
            modelOcelot9.ocelotTail2.rotationPointZ += 5.0f;
            modelOcelot9.ocelotBackRightLeg.rotateAngleX += -3.3f;
            modelOcelot9.ocelotBackRightLeg.rotationPointZ += 1.0f;
            modelOcelot9.ocelotHead.rotateAngleX += 8.0f;
            modelOcelot9.ocelotHead.rotationPointZ += -2.0f;
            modelOcelot9.ocelotFrontLeftLeg.rotateAngleX += 2.0f;
            modelOcelot9.ocelotFrontLeftLeg.rotationPointZ += -0.8f;
            modelOcelot9.ocelotHead.offsetY = 1.7278761f;
            modelOcelot9.ocelotFrontLeftLeg.offsetY = 2.670354f;
            a5.ocelotBackLeftLeg.offsetY = -0.15707964f;
            modelOcelot9.ocelotFrontRightLeg.offsetY = -0.15707964f;
            ModelOcelot modelOcelot10 = a5;
            modelOcelot10.ocelotBackLeftLeg.rotateAngleX = 15.8f;
            modelOcelot10.ocelotFrontRightLeg.rotateAngleX = 15.8f;
            ModelOcelot modelOcelot11 = a5;
            modelOcelot11.ocelotBackLeftLeg.rotationPointZ = -7.0f;
            modelOcelot11.ocelotFrontRightLeg.rotationPointZ = -7.0f;
            ModelOcelot modelOcelot12 = a5;
            modelOcelot12.ocelotTail.offsetY = -1.5707964f;
            modelOcelot12.ocelotBody.offsetY = -1.5707964f;
            ModelOcelot modelOcelot13 = a5;
            modelOcelot13.ocelotTail.rotateAngleX = 21.0f;
            modelOcelot13.ocelotBody.rotateAngleX = 21.0f;
            ModelOcelot modelOcelot14 = a5;
            modelOcelot14.ocelotTail.rotationPointZ = 1.0f;
            modelOcelot14.ocelotBody.rotationPointZ = 1.0f;
            a5.field_78163_i = 3;
            return;
        }
        a5.field_78163_i = 1;
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelOcelot a8;
        a8.ocelotBackRightLeg.offsetY = a5 / 57.295776f;
        a8.ocelotBackRightLeg.offsetZ = a4 / 57.295776f;
        if (a8.field_78163_i != 3) {
            a8.ocelotTail2.offsetY = 1.5707964f;
            if (a8.field_78163_i == 2) {
                ModelOcelot modelOcelot = a8;
                modelOcelot.ocelotBody.offsetY = MathHelper.sqrt_float(a * 0.6662f) * 1.0f * a2;
                modelOcelot.ocelotTail.offsetY = MathHelper.sqrt_float(a * 0.6662f + 0.3f) * 1.0f * a2;
                modelOcelot.ocelotFrontRightLeg.offsetY = MathHelper.sqrt_float(a * 0.6662f + (float)Math.PI + 0.3f) * 1.0f * a2;
                modelOcelot.ocelotBackLeftLeg.offsetY = MathHelper.sqrt_float(a * 0.6662f + (float)Math.PI) * 1.0f * a2;
                modelOcelot.ocelotFrontLeftLeg.offsetY = 1.7278761f + 0.31415927f * MathHelper.sqrt_float(a) * a2;
                return;
            }
            a8.ocelotBody.offsetY = MathHelper.sqrt_float(a * 0.6662f) * 1.0f * a2;
            a8.ocelotTail.offsetY = MathHelper.sqrt_float(a * 0.6662f + (float)Math.PI) * 1.0f * a2;
            a8.ocelotFrontRightLeg.offsetY = MathHelper.sqrt_float(a * 0.6662f + (float)Math.PI) * 1.0f * a2;
            a8.ocelotBackLeftLeg.offsetY = MathHelper.sqrt_float(a * 0.6662f) * 1.0f * a2;
            if (a8.field_78163_i == 1) {
                a8.ocelotFrontLeftLeg.offsetY = 1.7278761f + 0.7853982f * MathHelper.sqrt_float(a) * a2;
                return;
            }
            a8.ocelotFrontLeftLeg.offsetY = 1.7278761f + 0.47123894f * MathHelper.sqrt_float(a) * a2;
        }
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelOcelot a8;
        ModelOcelot modelOcelot = a8;
        modelOcelot.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        if (modelOcelot.ocelotFrontRightLeg != false) {
            float a9 = 2.0f;
            GlStateManager.disableRescaleNormal();
            GlStateManager.scale(1.5f / a9, 1.5f / a9, 1.5f / a9);
            GlStateManager.translate(0.0f, 10.0f * a7, 4.0f * a7);
            ModelOcelot modelOcelot2 = a8;
            ModelOcelot modelOcelot3 = a8;
            modelOcelot3.ocelotBackRightLeg.render(a7);
            GlStateManager.pushMatrix();
            GlStateManager.disableRescaleNormal();
            GlStateManager.scale(1.0f / a9, 1.0f / a9, 1.0f / a9);
            GlStateManager.translate(0.0f, 24.0f * a7, 0.0f);
            modelOcelot2.ocelotTail2.render(a7);
            modelOcelot3.ocelotBody.render(a7);
            modelOcelot2.ocelotTail.render(a7);
            modelOcelot2.ocelotFrontRightLeg.render(a7);
            modelOcelot2.ocelotBackLeftLeg.render(a7);
            modelOcelot2.ocelotHead.render(a7);
            modelOcelot2.ocelotFrontLeftLeg.render(a7);
            GlStateManager.pushMatrix();
            return;
        }
        ModelOcelot modelOcelot4 = a8;
        modelOcelot4.ocelotBackRightLeg.render(a7);
        modelOcelot4.ocelotTail2.render(a7);
        modelOcelot4.ocelotHead.render(a7);
        modelOcelot4.ocelotFrontLeftLeg.render(a7);
        modelOcelot4.ocelotBody.render(a7);
        modelOcelot4.ocelotTail.render(a7);
        modelOcelot4.ocelotFrontRightLeg.render(a7);
        modelOcelot4.ocelotBackLeftLeg.render(a7);
    }
}

