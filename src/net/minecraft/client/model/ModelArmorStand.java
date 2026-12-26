/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelArmorStandArmor;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;

public class ModelArmorStand
extends ModelArmorStandArmor {
    public ModelRenderer standRightSide;
    public ModelRenderer standLeftSide;
    public ModelRenderer standWaist;
    public ModelRenderer standBase;

    public ModelArmorStand() {
        ModelArmorStand a;
        a.postRenderArm(0.0f);
    }

    public ModelArmorStand(float a) {
        ModelArmorStand a2;
        ModelArmorStand modelArmorStand = a2;
        boolean a3 = modelArmorStand.bipedLeftLeg.compiled;
        modelArmorStand.bipedLeftLeg.compiled = true;
        super(a);
        modelArmorStand.bipedLeftLeg.compiled = a3;
    }

    @Override
    public void postRenderArm(float a) {
        ModelArmorStand a2;
        ModelArmorStand modelArmorStand = a2;
        modelArmorStand(a, 64, 64);
        modelArmorStand.bipedHeadwear = new ModelRenderer(a2, 0, 0);
        a2.bipedHeadwear.method1829(-1.0f, -7.0f, -1.0f, 2, 7, 2, a);
        modelArmorStand.bipedHeadwear.setRotationPoint(0.0f, 0.0f, 0.0f);
        ModelArmorStand modelArmorStand2 = a2;
        modelArmorStand.bipedHead = new ModelRenderer(a2, 0, 26);
        modelArmorStand.bipedHead.method1829(-6.0f, 0.0f, -1.5f, 12, 3, 3, a);
        modelArmorStand.bipedHead.setRotationPoint(0.0f, 0.0f, 0.0f);
        ModelArmorStand modelArmorStand3 = a2;
        modelArmorStand.bipedLeftLeg = new ModelRenderer(a2, 24, 0);
        modelArmorStand.bipedLeftLeg.method1829(-2.0f, -2.0f, -1.0f, 2, 12, 2, a);
        modelArmorStand.bipedLeftLeg.setRotationPoint(-5.0f, 2.0f, 0.0f);
        ModelArmorStand modelArmorStand4 = a2;
        modelArmorStand.bipedLeftArm = new ModelRenderer(a2, 32, 16);
        modelArmorStand.bipedLeftArm.isHidden = true;
        modelArmorStand.bipedLeftArm.method1829(0.0f, -2.0f, -1.0f, 2, 12, 2, a);
        modelArmorStand.bipedLeftArm.setRotationPoint(5.0f, 2.0f, 0.0f);
        ModelArmorStand modelArmorStand5 = a2;
        modelArmorStand.bipedRightLeg = new ModelRenderer(a2, 8, 0);
        modelArmorStand.bipedRightLeg.method1829(-1.0f, 0.0f, -1.0f, 2, 11, 2, a);
        modelArmorStand.bipedRightLeg.setRotationPoint(-1.9f, 12.0f, 0.0f);
        ModelArmorStand modelArmorStand6 = a2;
        modelArmorStand.bipedRightArm = new ModelRenderer(a2, 40, 16);
        modelArmorStand.bipedRightArm.isHidden = true;
        modelArmorStand.bipedRightArm.method1829(-1.0f, 0.0f, -1.0f, 2, 11, 2, a);
        modelArmorStand.bipedRightArm.setRotationPoint(1.9f, 12.0f, 0.0f);
        ModelArmorStand modelArmorStand7 = a2;
        modelArmorStand.standLeftSide = new ModelRenderer(a2, 16, 0);
        modelArmorStand.standLeftSide.method1829(-3.0f, 3.0f, -1.0f, 2, 7, 2, a);
        modelArmorStand.standLeftSide.setRotationPoint(0.0f, 0.0f, 0.0f);
        modelArmorStand.standLeftSide.compiled = true;
        ModelArmorStand modelArmorStand8 = a2;
        modelArmorStand.standWaist = new ModelRenderer(a2, 48, 16);
        modelArmorStand.standWaist.method1829(1.0f, 3.0f, -1.0f, 2, 7, 2, a);
        modelArmorStand.standWaist.setRotationPoint(0.0f, 0.0f, 0.0f);
        ModelArmorStand modelArmorStand9 = a2;
        modelArmorStand.standRightSide = new ModelRenderer(a2, 0, 48);
        modelArmorStand.standRightSide.method1829(-4.0f, 10.0f, -1.0f, 8, 2, 2, a);
        modelArmorStand.standRightSide.setRotationPoint(0.0f, 0.0f, 0.0f);
        ModelArmorStand modelArmorStand10 = a2;
        modelArmorStand.standBase = new ModelRenderer(a2, 0, 32);
        modelArmorStand.standBase.method1829(-6.0f, 11.0f, -6.0f, 12, 1, 12, a);
        modelArmorStand.standBase.setRotationPoint(0.0f, 12.0f, 0.0f);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setRotationAngles(float f, float f2, float f3, float f4, float f5, float f6, Entity entity) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        ModelArmorStand a8;
        super.setRotationAngles((float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2, (Entity)a);
        if (entity instanceof EntityArmorStand) {
            EntityArmorStand a9 = (EntityArmorStand)a;
            a8.bipedLeftArm.compiled = a9.isSmall();
            a8.bipedLeftLeg.compiled = a9.isSmall();
            a8.standBase.compiled = !a9.hasNoBasePlate();
            ModelArmorStand modelArmorStand = a8;
            EntityArmorStand entityArmorStand = a9;
            ModelArmorStand modelArmorStand2 = a8;
            ModelArmorStand modelArmorStand3 = a8;
            modelArmorStand3.bipedRightArm.setRotationPoint(1.9f, 12.0f, 0.0f);
            modelArmorStand3.bipedRightLeg.setRotationPoint(-1.9f, 12.0f, 0.0f);
            modelArmorStand3.standLeftSide.offsetY = (float)Math.PI / 180 * a9.getLeftArmRotation().getY();
            modelArmorStand3.standLeftSide.offsetZ = (float)Math.PI / 180 * a9.getLeftArmRotation().getZ();
            modelArmorStand3.standLeftSide.textureHeight = (float)Math.PI / 180 * a9.getLeftArmRotation().getX();
            modelArmorStand3.standWaist.offsetY = (float)Math.PI / 180 * a9.getLeftArmRotation().getY();
            modelArmorStand3.standWaist.offsetZ = (float)Math.PI / 180 * a9.getLeftArmRotation().getZ();
            modelArmorStand3.standWaist.textureHeight = (float)Math.PI / 180 * a9.getLeftArmRotation().getX();
            modelArmorStand3.standRightSide.offsetY = (float)Math.PI / 180 * a9.getLeftArmRotation().getY();
            modelArmorStand3.standRightSide.offsetZ = (float)Math.PI / 180 * a9.getLeftArmRotation().getZ();
            modelArmorStand2.standRightSide.textureHeight = (float)Math.PI / 180 * a9.getLeftArmRotation().getX();
            float a10 = (a9.getRightArmRotation().getY() + a9.getLeftLegRotation().getY()) / 2.0f;
            float a11 = (entityArmorStand.getRightArmRotation().getZ() + a9.getLeftLegRotation().getZ()) / 2.0f;
            float a12 = (entityArmorStand.getRightArmRotation().getX() + a9.getLeftLegRotation().getX()) / 2.0f;
            modelArmorStand2.standBase.offsetY = 0.0f;
            modelArmorStand.standBase.offsetZ = (float)Math.PI / 180 * -a.prevDistanceWalkedModified;
            modelArmorStand.standBase.textureHeight = 0.0f;
        }
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelArmorStand a8;
        ModelArmorStand modelArmorStand = a8;
        super.render(a, a2, a3, a4, a5, a6, a7);
        GlStateManager.disableRescaleNormal();
        if (modelArmorStand.standWaist != false) {
            float a9 = 2.0f;
            GlStateManager.scale(1.0f / a9, 1.0f / a9, 1.0f / a9);
            GlStateManager.translate(0.0f, 24.0f * a7, 0.0f);
            ModelArmorStand modelArmorStand2 = a8;
            modelArmorStand2.standLeftSide.render(a7);
            modelArmorStand2.standWaist.render(a7);
            modelArmorStand2.standRightSide.render(a7);
            modelArmorStand2.standBase.render(a7);
        } else {
            if (a.isSilent()) {
                GlStateManager.translate(0.0f, 0.2f, 0.0f);
            }
            ModelArmorStand modelArmorStand3 = a8;
            modelArmorStand3.standLeftSide.render(a7);
            modelArmorStand3.standWaist.render(a7);
            modelArmorStand3.standRightSide.render(a7);
            modelArmorStand3.standBase.render(a7);
        }
        GlStateManager.pushMatrix();
    }
}

