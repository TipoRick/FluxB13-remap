/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.util.MathHelper;

public class ModelRabbit
extends ModelBase {
    public ModelRenderer rabbitLeftFoot;
    public ModelRenderer rabbitRightFoot;
    public ModelRenderer rabbitLeftThigh;
    public ModelRenderer rabbitRightThigh;
    private float field_178701_m;
    public ModelRenderer rabbitBody;
    public ModelRenderer rabbitLeftArm;
    public ModelRenderer rabbitRightArm;
    private float field_178699_n;
    public ModelRenderer rabbitHead;
    public ModelRenderer rabbitRightEar;
    public ModelRenderer rabbitLeftEar;
    public ModelRenderer rabbitTail;
    public ModelRenderer rabbitNose;

    public ModelRabbit() {
        ModelRabbit a;
        ModelRabbit modelRabbit = this;
        ModelRabbit modelRabbit2 = this;
        ModelRabbit modelRabbit3 = this;
        modelRabbit3.field_178699_n = 0.0f;
        modelRabbit3.field_178701_m = 0.0f;
        modelRabbit2.setTextureOffset("head.main", 0, 0);
        modelRabbit2.setTextureOffset("head.nose", 0, 24);
        modelRabbit.setTextureOffset("head.ear1", 0, 10);
        modelRabbit.setTextureOffset("head.ear2", 6, 10);
        modelRabbit.rabbitRightFoot = new ModelRenderer(a, 26, 24);
        a.rabbitRightFoot.addBox(-1.0f, 5.5f, -3.7f, 2, 1, 7);
        ModelRabbit modelRabbit4 = a;
        modelRabbit4.rabbitRightFoot.setRotationPoint(3.0f, 17.5f, 3.7f);
        modelRabbit4.rabbitRightFoot.isHidden = true;
        modelRabbit4.setRotationOffset(modelRabbit4.rabbitRightFoot, 0.0f, 0.0f, 0.0f);
        ModelRabbit modelRabbit5 = a;
        modelRabbit4.rabbitRightThigh = new ModelRenderer(a, 8, 24);
        modelRabbit4.rabbitRightThigh.addBox(-1.0f, 5.5f, -3.7f, 2, 1, 7);
        ModelRabbit modelRabbit6 = a;
        modelRabbit6.rabbitRightThigh.setRotationPoint(-3.0f, 17.5f, 3.7f);
        modelRabbit6.rabbitRightThigh.isHidden = true;
        modelRabbit6.setRotationOffset(modelRabbit6.rabbitRightThigh, 0.0f, 0.0f, 0.0f);
        ModelRabbit modelRabbit7 = a;
        modelRabbit6.rabbitRightEar = new ModelRenderer(a, 30, 15);
        modelRabbit6.rabbitRightEar.addBox(-1.0f, 0.0f, 0.0f, 2, 4, 5);
        ModelRabbit modelRabbit8 = a;
        modelRabbit8.rabbitRightEar.setRotationPoint(3.0f, 17.5f, 3.7f);
        modelRabbit8.rabbitRightEar.isHidden = true;
        modelRabbit8.setRotationOffset(modelRabbit8.rabbitRightEar, -0.34906584f, 0.0f, 0.0f);
        ModelRabbit modelRabbit9 = a;
        modelRabbit8.rabbitLeftThigh = new ModelRenderer(a, 16, 15);
        modelRabbit8.rabbitLeftThigh.addBox(-1.0f, 0.0f, 0.0f, 2, 4, 5);
        ModelRabbit modelRabbit10 = a;
        modelRabbit10.rabbitLeftThigh.setRotationPoint(-3.0f, 17.5f, 3.7f);
        modelRabbit10.rabbitLeftThigh.isHidden = true;
        modelRabbit10.setRotationOffset(modelRabbit10.rabbitLeftThigh, -0.34906584f, 0.0f, 0.0f);
        ModelRabbit modelRabbit11 = a;
        modelRabbit10.rabbitLeftFoot = new ModelRenderer(a, 0, 0);
        modelRabbit10.rabbitLeftFoot.addBox(-3.0f, -2.0f, -10.0f, 6, 5, 10);
        ModelRabbit modelRabbit12 = a;
        modelRabbit12.rabbitLeftFoot.setRotationPoint(0.0f, 19.0f, 8.0f);
        modelRabbit12.rabbitLeftFoot.isHidden = true;
        modelRabbit12.setRotationOffset(modelRabbit12.rabbitLeftFoot, -0.34906584f, 0.0f, 0.0f);
        ModelRabbit modelRabbit13 = a;
        modelRabbit12.rabbitLeftArm = new ModelRenderer(a, 8, 15);
        modelRabbit12.rabbitLeftArm.addBox(-1.0f, 0.0f, -1.0f, 2, 7, 2);
        ModelRabbit modelRabbit14 = a;
        modelRabbit14.rabbitLeftArm.setRotationPoint(3.0f, 17.0f, -1.0f);
        modelRabbit14.rabbitLeftArm.isHidden = true;
        modelRabbit14.setRotationOffset(modelRabbit14.rabbitLeftArm, -0.17453292f, 0.0f, 0.0f);
        ModelRabbit modelRabbit15 = a;
        modelRabbit14.rabbitNose = new ModelRenderer(a, 0, 15);
        modelRabbit14.rabbitNose.addBox(-1.0f, 0.0f, -1.0f, 2, 7, 2);
        ModelRabbit modelRabbit16 = a;
        modelRabbit16.rabbitNose.setRotationPoint(-3.0f, 17.0f, -1.0f);
        modelRabbit16.rabbitNose.isHidden = true;
        modelRabbit16.setRotationOffset(modelRabbit16.rabbitNose, -0.17453292f, 0.0f, 0.0f);
        ModelRabbit modelRabbit17 = a;
        modelRabbit16.rabbitTail = new ModelRenderer(a, 32, 0);
        modelRabbit16.rabbitTail.addBox(-2.5f, -4.0f, -5.0f, 5, 4, 5);
        ModelRabbit modelRabbit18 = a;
        modelRabbit18.rabbitTail.setRotationPoint(0.0f, 16.0f, -1.0f);
        modelRabbit18.rabbitTail.isHidden = true;
        modelRabbit18.setRotationOffset(modelRabbit18.rabbitTail, 0.0f, 0.0f, 0.0f);
        ModelRabbit modelRabbit19 = a;
        modelRabbit18.rabbitRightArm = new ModelRenderer(a, 52, 0);
        modelRabbit18.rabbitRightArm.addBox(-2.5f, -9.0f, -1.0f, 2, 5, 1);
        ModelRabbit modelRabbit20 = a;
        modelRabbit20.rabbitRightArm.setRotationPoint(0.0f, 16.0f, -1.0f);
        modelRabbit20.rabbitRightArm.isHidden = true;
        modelRabbit20.setRotationOffset(modelRabbit20.rabbitRightArm, 0.0f, -0.2617994f, 0.0f);
        ModelRabbit modelRabbit21 = a;
        modelRabbit20.rabbitBody = new ModelRenderer(a, 58, 0);
        modelRabbit20.rabbitBody.addBox(0.5f, -9.0f, -1.0f, 2, 5, 1);
        ModelRabbit modelRabbit22 = a;
        modelRabbit22.rabbitBody.setRotationPoint(0.0f, 16.0f, -1.0f);
        modelRabbit22.rabbitBody.isHidden = true;
        modelRabbit22.setRotationOffset(modelRabbit22.rabbitBody, 0.0f, 0.2617994f, 0.0f);
        ModelRabbit modelRabbit23 = a;
        modelRabbit22.rabbitLeftEar = new ModelRenderer(a, 52, 6);
        modelRabbit22.rabbitLeftEar.addBox(-1.5f, -1.5f, 0.0f, 3, 3, 2);
        ModelRabbit modelRabbit24 = a;
        modelRabbit24.rabbitLeftEar.setRotationPoint(0.0f, 20.0f, 7.0f);
        modelRabbit24.rabbitLeftEar.isHidden = true;
        modelRabbit24.setRotationOffset(modelRabbit24.rabbitLeftEar, -0.3490659f, 0.0f, 0.0f);
        ModelRabbit modelRabbit25 = a;
        modelRabbit24.rabbitHead = new ModelRenderer(a, 32, 9);
        modelRabbit24.rabbitHead.addBox(-0.5f, -2.5f, -5.5f, 1, 1, 1);
        ModelRabbit modelRabbit26 = a;
        modelRabbit26.rabbitHead.setRotationPoint(0.0f, 16.0f, -1.0f);
        modelRabbit26.rabbitHead.isHidden = true;
        modelRabbit26.setRotationOffset(modelRabbit26.rabbitHead, 0.0f, 0.0f, 0.0f);
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelRabbit a8;
        float a9 = a3 - (float)a7.chunkCoordY;
        EntityRabbit a10 = (EntityRabbit)a7;
        ModelRabbit modelRabbit = a8;
        ModelRabbit modelRabbit2 = a8;
        modelRabbit2.rabbitRightArm.offsetY = modelRabbit2.rabbitBody.offsetY = a5 * ((float)Math.PI / 180);
        modelRabbit.rabbitTail.offsetY = modelRabbit2.rabbitBody.offsetY;
        modelRabbit.rabbitHead.offsetY = modelRabbit2.rabbitBody.offsetY;
        ModelRabbit modelRabbit3 = a8;
        modelRabbit3.rabbitHead.offsetZ = modelRabbit3.rabbitTail.offsetZ = a4 * ((float)Math.PI / 180);
        ModelRabbit modelRabbit4 = a8;
        a8.rabbitRightArm.offsetZ = a8.rabbitHead.offsetZ - 0.2617994f;
        modelRabbit4.rabbitBody.offsetZ = a8.rabbitHead.offsetZ + 0.2617994f;
        modelRabbit4.field_178699_n = MathHelper.cos(a10.func_175521_o(a9) * (float)Math.PI);
        modelRabbit4.rabbitRightEar.offsetY = a8.rabbitLeftThigh.offsetY = (a8.field_178699_n * 50.0f - 21.0f) * ((float)Math.PI / 180);
        ModelRabbit modelRabbit5 = a8;
        modelRabbit5.rabbitRightFoot.offsetY = modelRabbit5.rabbitRightThigh.offsetY = a8.field_178699_n * 50.0f * ((float)Math.PI / 180);
        ModelRabbit modelRabbit6 = a8;
        modelRabbit6.rabbitLeftArm.offsetY = modelRabbit6.rabbitNose.offsetY = (a8.field_178699_n * -40.0f - 11.0f) * ((float)Math.PI / 180);
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelRabbit a8;
        ModelRabbit modelRabbit = a8;
        modelRabbit.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        if (modelRabbit.field_178699_n != false) {
            float a9 = 2.0f;
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate(0.0f, 5.0f * a7, 2.0f * a7);
            ModelRabbit modelRabbit2 = a8;
            ModelRabbit modelRabbit3 = a8;
            ModelRabbit modelRabbit4 = a8;
            modelRabbit4.rabbitTail.render(a7);
            modelRabbit4.rabbitBody.render(a7);
            modelRabbit4.rabbitRightArm.render(a7);
            modelRabbit3.rabbitHead.render(a7);
            GlStateManager.pushMatrix();
            GlStateManager.disableRescaleNormal();
            GlStateManager.scale(1.0f / a9, 1.0f / a9, 1.0f / a9);
            GlStateManager.translate(0.0f, 24.0f * a7, 0.0f);
            modelRabbit2.rabbitRightFoot.render(a7);
            modelRabbit3.rabbitRightThigh.render(a7);
            modelRabbit2.rabbitRightEar.render(a7);
            modelRabbit2.rabbitLeftThigh.render(a7);
            modelRabbit2.rabbitLeftFoot.render(a7);
            modelRabbit2.rabbitLeftArm.render(a7);
            modelRabbit2.rabbitNose.render(a7);
            modelRabbit2.rabbitLeftEar.render(a7);
            GlStateManager.pushMatrix();
            return;
        }
        ModelRabbit modelRabbit5 = a8;
        modelRabbit5.rabbitRightFoot.render(a7);
        modelRabbit5.rabbitRightThigh.render(a7);
        modelRabbit5.rabbitRightEar.render(a7);
        modelRabbit5.rabbitLeftThigh.render(a7);
        modelRabbit5.rabbitLeftFoot.render(a7);
        modelRabbit5.rabbitLeftArm.render(a7);
        modelRabbit5.rabbitNose.render(a7);
        modelRabbit5.rabbitTail.render(a7);
        modelRabbit5.rabbitRightArm.render(a7);
        modelRabbit5.rabbitBody.render(a7);
        modelRabbit5.rabbitLeftEar.render(a7);
        modelRabbit5.rabbitHead.render(a7);
    }

    /*
     * WARNING - void declaration
     */
    private void setRotationOffset(ModelRenderer modelRenderer, float f, float f2, float f3) {
        void a;
        void a2;
        void a3;
        void v0 = a3;
        a3.offsetY = a2;
        v0.offsetZ = a;
        v0.textureHeight = f3;
    }

    @Override
    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
    }
}

