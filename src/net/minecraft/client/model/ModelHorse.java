/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.util.MathHelper;

public class ModelHorse
extends ModelBase {
    private ModelRenderer head;
    private ModelRenderer field_178711_b;
    private ModelRenderer field_178712_c;
    private ModelRenderer horseLeftEar;
    private ModelRenderer horseRightEar;
    private ModelRenderer muleLeftEar;
    private ModelRenderer muleRightEar;
    private ModelRenderer neck;
    private ModelRenderer horseFaceRopes;
    private ModelRenderer mane;
    private ModelRenderer body;
    private ModelRenderer tailBase;
    private ModelRenderer tailMiddle;
    private ModelRenderer tailTip;
    private ModelRenderer backLeftLeg;
    private ModelRenderer backLeftShin;
    private ModelRenderer backLeftHoof;
    private ModelRenderer backRightLeg;
    private ModelRenderer backRightShin;
    private ModelRenderer backRightHoof;
    private ModelRenderer frontLeftLeg;
    private ModelRenderer frontLeftShin;
    private ModelRenderer frontLeftHoof;
    private ModelRenderer frontRightLeg;
    private ModelRenderer frontRightShin;
    private ModelRenderer frontRightHoof;
    private ModelRenderer muleLeftChest;
    private ModelRenderer muleRightChest;
    private ModelRenderer horseSaddleBottom;
    private ModelRenderer horseSaddleFront;
    private ModelRenderer horseSaddleBack;
    private ModelRenderer horseLeftSaddleRope;
    private ModelRenderer horseLeftSaddleMetal;
    private ModelRenderer horseRightSaddleRope;
    private ModelRenderer horseRightSaddleMetal;
    private ModelRenderer horseLeftFaceMetal;
    private ModelRenderer horseRightFaceMetal;
    private ModelRenderer horseLeftRein;
    private ModelRenderer horseRightRein;

    /*
     * Unable to fully structure code
     */
    @Override
    public void render(Entity a, float a, float a, float a, float a, float a, float a) {
        a = (EntityHorse)a;
        a = a.getHorseType();
        a = a.getMouthOpennessAngle(0.0f);
        a = a.isUndead();
        a = a && a.canWearArmor();
        a = a && a.allowLeashing();
        if (a == 1) ** GOTO lbl-1000
        if (a == 2) lbl-1000:
        // 2 sources

        {
            v0 = true;
        } else {
            v0 = false;
        }
        a = v0;
        v1 = a;
        a = v1.getHorseSize();
        a = v1.horseJumping != null;
        if (a) {
            v2 = a;
            v2.frontRightLeg.render(a);
            v2.horseLeftEar.render(a);
            v2.tailBase.render(a);
            v2.horseLeftSaddleRope.render(a);
            v2.horseSaddleBack.render(a);
            v2.horseRightEar.render(a);
            v2.body.render(a);
            v2.horseRightSaddleMetal.render(a);
            v2.neck.render(a);
            v2.head.render(a);
            if (a) {
                v3 = a;
                v3.backLeftLeg.render(a);
                v3.tailMiddle.render(a);
            }
        }
        if (!a) {
            GlStateManager.disableRescaleNormal();
            v4 = a;
            GlStateManager.scale(v4, 0.5f + a * 0.5f, v4);
            GlStateManager.translate(0.0f, 0.95f * (1.0f - a), 0.0f);
        }
        v5 = a;
        v5.field_178712_c.render(a);
        v5.backLeftShin.render(a);
        v5.horseLeftSaddleMetal.render(a);
        v5.horseFaceRopes.render(a);
        v5.frontLeftLeg.render(a);
        v5.muleLeftChest.render(a);
        v5.horseRightRein.render(a);
        v5.horseLeftFaceMetal.render(a);
        v5.horseSaddleFront.render(a);
        v5.horseRightSaddleRope.render(a);
        v5.horseLeftRein.render(a);
        v5.frontLeftHoof.render(a);
        if (!a) {
            GlStateManager.pushMatrix();
            GlStateManager.disableRescaleNormal();
            v6 = a;
            GlStateManager.scale(v6, v6, v6);
            GlStateManager.translate(0.0f, 1.35f * (1.0f - a), 0.0f);
        }
        v7 = a;
        v7.mane.render(a);
        v7.tailTip.render(a);
        v7.field_178711_b.render(a);
        v7.horseSaddleBottom.render(a);
        v7.frontRightHoof.render(a);
        v7.frontLeftShin.render(a);
        if (a) ** GOTO lbl82
        GlStateManager.pushMatrix();
        GlStateManager.disableRescaleNormal();
        v8 = a;
        v9 = 0.5f + v8 * v8 * 0.5f;
        GlStateManager.scale(v9, v9, v9);
        if (a <= 0.0f) {
            GlStateManager.translate(0.0f, 1.35f * (1.0f - a), 0.0f);
            v10 = a;
        } else {
            GlStateManager.translate(0.0f, 0.9f * (1.0f - a) * a + 1.35f * (1.0f - a) * (1.0f - a), 0.15f * (1.0f - a) * a);
lbl82:
            // 2 sources

            v10 = a;
        }
        if (v10) {
            v11 = a;
            v12 = v11;
            v11.backLeftHoof.render(a);
            v11.frontRightShin.render(a);
        } else {
            v13 = a;
            v12 = v13;
            v13.backRightLeg.render(a);
            v13.muleRightChest.render(a);
        }
        v12.muleRightEar.render(a);
        if (!a) {
            GlStateManager.pushMatrix();
        }
        if (a) {
            v14 = a;
            v14.backRightHoof.render(a);
            v14.horseRightFaceMetal.render(a);
        }
    }

    private float updateHorseRotation(float a, float a2, float a3) {
        float a4;
        float f = a4 = a2 - a;
        while (f < -180.0f) {
            f = a4 + 360.0f;
        }
        float f2 = a4;
        while (f2 >= 180.0f) {
            f2 = a4 - 360.0f;
        }
        return a + a3 * a4;
    }

    /*
     * WARNING - void declaration
     */
    private void setBoxRotation(ModelRenderer modelRenderer, float f, float f2, float f3) {
        void a;
        void a2;
        void a3;
        void v0 = a3;
        a3.offsetY = a2;
        v0.offsetZ = a;
        v0.textureHeight = f3;
    }

    public ModelHorse() {
        ModelHorse a;
        ModelHorse modelHorse = this;
        modelHorse.horseLeftSaddleMetal = (ModelRenderer)128;
        modelHorse.horseRightSaddleMetal = (ModelRenderer)128;
        modelHorse.mane = new ModelRenderer(a, 0, 34);
        a.mane.addBox(-5.0f, -8.0f, -19.0f, 10, 10, 24);
        a.mane.setRotationPoint(0.0f, 11.0f, 9.0f);
        a.tailTip = new ModelRenderer(a, 44, 0);
        a.tailTip.addBox(-1.0f, -1.0f, 0.0f, 2, 2, 3);
        ModelHorse modelHorse2 = a;
        modelHorse2.tailTip.setRotationPoint(0.0f, 3.0f, 14.0f);
        modelHorse2.setBoxRotation(modelHorse2.tailTip, -1.134464f, 0.0f, 0.0f);
        ModelHorse modelHorse3 = a;
        modelHorse2.field_178711_b = new ModelRenderer(a, 38, 7);
        modelHorse2.field_178711_b.addBox(-1.5f, -2.0f, 3.0f, 3, 4, 7);
        ModelHorse modelHorse4 = a;
        modelHorse4.field_178711_b.setRotationPoint(0.0f, 3.0f, 14.0f);
        modelHorse4.setBoxRotation(modelHorse4.field_178711_b, -1.134464f, 0.0f, 0.0f);
        ModelHorse modelHorse5 = a;
        modelHorse4.horseSaddleBottom = new ModelRenderer(a, 24, 3);
        modelHorse4.horseSaddleBottom.addBox(-1.5f, -4.5f, 9.0f, 3, 4, 7);
        ModelHorse modelHorse6 = a;
        modelHorse6.horseSaddleBottom.setRotationPoint(0.0f, 3.0f, 14.0f);
        modelHorse6.setBoxRotation(modelHorse6.horseSaddleBottom, -1.40215f, 0.0f, 0.0f);
        ModelHorse modelHorse7 = a;
        modelHorse6.field_178712_c = new ModelRenderer(a, 78, 29);
        modelHorse6.field_178712_c.addBox(-2.5f, -2.0f, -2.5f, 4, 9, 5);
        a.field_178712_c.setRotationPoint(4.0f, 9.0f, 11.0f);
        a.backLeftShin = new ModelRenderer(a, 78, 43);
        a.backLeftShin.addBox(-2.0f, 0.0f, -1.5f, 3, 5, 3);
        a.backLeftShin.setRotationPoint(4.0f, 16.0f, 11.0f);
        a.horseLeftSaddleMetal = new ModelRenderer(a, 78, 51);
        a.horseLeftSaddleMetal.addBox(-2.5f, 5.1f, -2.0f, 4, 3, 4);
        a.horseLeftSaddleMetal.setRotationPoint(4.0f, 16.0f, 11.0f);
        a.horseFaceRopes = new ModelRenderer(a, 96, 29);
        a.horseFaceRopes.addBox(-1.5f, -2.0f, -2.5f, 4, 9, 5);
        a.horseFaceRopes.setRotationPoint(-4.0f, 9.0f, 11.0f);
        a.frontLeftLeg = new ModelRenderer(a, 96, 43);
        a.frontLeftLeg.addBox(-1.0f, 0.0f, -1.5f, 3, 5, 3);
        a.frontLeftLeg.setRotationPoint(-4.0f, 16.0f, 11.0f);
        a.muleLeftChest = new ModelRenderer(a, 96, 51);
        a.muleLeftChest.addBox(-1.5f, 5.1f, -2.0f, 4, 3, 4);
        a.muleLeftChest.setRotationPoint(-4.0f, 16.0f, 11.0f);
        a.horseRightRein = new ModelRenderer(a, 44, 29);
        a.horseRightRein.addBox(-1.9f, -1.0f, -2.1f, 3, 8, 4);
        a.horseRightRein.setRotationPoint(4.0f, 9.0f, -8.0f);
        a.horseLeftFaceMetal = new ModelRenderer(a, 44, 41);
        a.horseLeftFaceMetal.addBox(-1.9f, 0.0f, -1.6f, 3, 5, 3);
        a.horseLeftFaceMetal.setRotationPoint(4.0f, 16.0f, -8.0f);
        a.horseSaddleFront = new ModelRenderer(a, 44, 51);
        a.horseSaddleFront.addBox(-2.4f, 5.1f, -2.1f, 4, 3, 4);
        a.horseSaddleFront.setRotationPoint(4.0f, 16.0f, -8.0f);
        a.horseRightSaddleRope = new ModelRenderer(a, 60, 29);
        a.horseRightSaddleRope.addBox(-1.1f, -1.0f, -2.1f, 3, 8, 4);
        a.horseRightSaddleRope.setRotationPoint(-4.0f, 9.0f, -8.0f);
        a.horseLeftRein = new ModelRenderer(a, 60, 41);
        a.horseLeftRein.addBox(-1.1f, 0.0f, -1.6f, 3, 5, 3);
        a.horseLeftRein.setRotationPoint(-4.0f, 16.0f, -8.0f);
        a.frontLeftHoof = new ModelRenderer(a, 60, 51);
        a.frontLeftHoof.addBox(-1.6f, 5.1f, -2.1f, 4, 3, 4);
        a.frontLeftHoof.setRotationPoint(-4.0f, 16.0f, -8.0f);
        a.muleRightEar = new ModelRenderer(a, 0, 0);
        a.muleRightEar.addBox(-2.5f, -10.0f, -1.5f, 5, 5, 7);
        ModelHorse modelHorse8 = a;
        modelHorse8.muleRightEar.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse8.setBoxRotation(modelHorse8.muleRightEar, 0.5235988f, 0.0f, 0.0f);
        ModelHorse modelHorse9 = a;
        modelHorse8.backRightShin = new ModelRenderer(a, 24, 18);
        modelHorse8.backRightShin.addBox(-2.0f, -10.0f, -7.0f, 4, 3, 6);
        ModelHorse modelHorse10 = a;
        modelHorse10.backRightShin.setRotationPoint(0.0f, 3.95f, -10.0f);
        modelHorse10.setBoxRotation(modelHorse10.backRightShin, 0.5235988f, 0.0f, 0.0f);
        ModelHorse modelHorse11 = a;
        modelHorse10.muleLeftEar = new ModelRenderer(a, 24, 27);
        modelHorse10.muleLeftEar.addBox(-2.0f, -7.0f, -6.5f, 4, 2, 5);
        ModelHorse modelHorse12 = a;
        modelHorse12.muleLeftEar.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse12.setBoxRotation(modelHorse12.muleLeftEar, 0.5235988f, 0.0f, 0.0f);
        modelHorse12.muleRightEar.addChild(a.backRightShin);
        modelHorse12.muleRightEar.addChild(a.muleLeftEar);
        ModelHorse modelHorse13 = a;
        modelHorse2.backRightLeg = new ModelRenderer(a, 0, 0);
        ModelHorse modelHorse14 = a;
        a.backRightLeg.addBox(0.45f, -12.0f, 4.0f, 2, 3, 1);
        ModelHorse modelHorse15 = a;
        modelHorse15.backRightLeg.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse15.setBoxRotation(modelHorse15.backRightLeg, 0.5235988f, 0.0f, 0.0f);
        ModelHorse modelHorse16 = a;
        modelHorse15.muleRightChest = new ModelRenderer(a, 0, 0);
        modelHorse14.muleRightChest.addBox(-2.45f, -12.0f, 4.0f, 2, 3, 1);
        ModelHorse modelHorse17 = a;
        modelHorse17.muleRightChest.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse17.setBoxRotation(modelHorse17.muleRightChest, 0.5235988f, 0.0f, 0.0f);
        ModelHorse modelHorse18 = a;
        modelHorse17.backLeftHoof = new ModelRenderer(a, 0, 12);
        modelHorse17.backLeftHoof.addBox(-2.0f, -16.0f, 4.0f, 2, 7, 1);
        ModelHorse modelHorse19 = a;
        modelHorse19.backLeftHoof.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse19.setBoxRotation(modelHorse19.backLeftHoof, 0.5235988f, 0.0f, 0.2617994f);
        ModelHorse modelHorse20 = a;
        modelHorse19.frontRightShin = new ModelRenderer(a, 0, 12);
        modelHorse19.frontRightShin.addBox(0.0f, -16.0f, 4.0f, 2, 7, 1);
        ModelHorse modelHorse21 = a;
        modelHorse21.frontRightShin.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse21.setBoxRotation(modelHorse21.frontRightShin, 0.5235988f, 0.0f, -0.2617994f);
        ModelHorse modelHorse22 = a;
        modelHorse21.frontRightHoof = new ModelRenderer(a, 0, 12);
        modelHorse21.frontRightHoof.addBox(-2.05f, -9.8f, -2.0f, 4, 14, 8);
        ModelHorse modelHorse23 = a;
        modelHorse23.frontRightHoof.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse23.setBoxRotation(modelHorse23.frontRightHoof, 0.5235988f, 0.0f, 0.0f);
        ModelHorse modelHorse24 = a;
        modelHorse23.backRightHoof = new ModelRenderer(a, 0, 34);
        modelHorse23.backRightHoof.addBox(-3.0f, 0.0f, 0.0f, 8, 8, 3);
        ModelHorse modelHorse25 = a;
        modelHorse25.backRightHoof.setRotationPoint(-7.5f, 3.0f, 10.0f);
        modelHorse25.setBoxRotation(modelHorse25.backRightHoof, 0.0f, 1.5707964f, 0.0f);
        ModelHorse modelHorse26 = a;
        modelHorse25.horseRightFaceMetal = new ModelRenderer(a, 0, 47);
        modelHorse25.horseRightFaceMetal.addBox(-3.0f, 0.0f, 0.0f, 8, 8, 3);
        ModelHorse modelHorse27 = a;
        modelHorse27.horseRightFaceMetal.setRotationPoint(4.5f, 3.0f, 10.0f);
        modelHorse27.setBoxRotation(modelHorse27.horseRightFaceMetal, 0.0f, 1.5707964f, 0.0f);
        ModelHorse modelHorse28 = a;
        modelHorse27.horseLeftEar = new ModelRenderer(a, 80, 0);
        modelHorse27.horseLeftEar.addBox(-5.0f, 0.0f, -3.0f, 10, 1, 8);
        a.horseLeftEar.setRotationPoint(0.0f, 2.0f, 2.0f);
        a.tailBase = new ModelRenderer(a, 106, 9);
        a.tailBase.addBox(-1.5f, -1.0f, -3.0f, 3, 1, 2);
        a.tailBase.setRotationPoint(0.0f, 2.0f, 2.0f);
        a.horseLeftSaddleRope = new ModelRenderer(a, 80, 9);
        a.horseLeftSaddleRope.addBox(-4.0f, -1.0f, 3.0f, 8, 1, 2);
        a.horseLeftSaddleRope.setRotationPoint(0.0f, 2.0f, 2.0f);
        a.horseRightEar = new ModelRenderer(a, 74, 0);
        a.horseRightEar.addBox(-0.5f, 6.0f, -1.0f, 1, 2, 2);
        a.horseRightEar.setRotationPoint(5.0f, 3.0f, 2.0f);
        a.horseSaddleBack = new ModelRenderer(a, 70, 0);
        a.horseSaddleBack.addBox(-0.5f, 0.0f, -0.5f, 1, 6, 1);
        a.horseSaddleBack.setRotationPoint(5.0f, 3.0f, 2.0f);
        a.horseRightSaddleMetal = new ModelRenderer(a, 74, 4);
        a.horseRightSaddleMetal.addBox(-0.5f, 6.0f, -1.0f, 1, 2, 2);
        a.horseRightSaddleMetal.setRotationPoint(-5.0f, 3.0f, 2.0f);
        a.body = new ModelRenderer(a, 80, 0);
        a.body.addBox(-0.5f, 0.0f, -0.5f, 1, 6, 1);
        a.body.setRotationPoint(-5.0f, 3.0f, 2.0f);
        a.neck = new ModelRenderer(a, 74, 13);
        a.neck.addBox(1.5f, -8.0f, -4.0f, 1, 2, 2);
        ModelHorse modelHorse29 = a;
        modelHorse29.neck.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse29.setBoxRotation(modelHorse29.neck, 0.5235988f, 0.0f, 0.0f);
        ModelHorse modelHorse30 = a;
        modelHorse29.head = new ModelRenderer(a, 74, 13);
        modelHorse29.head.addBox(-2.5f, -8.0f, -4.0f, 1, 2, 2);
        ModelHorse modelHorse31 = a;
        modelHorse31.head.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse31.setBoxRotation(modelHorse31.head, 0.5235988f, 0.0f, 0.0f);
        ModelHorse modelHorse32 = a;
        modelHorse31.backLeftLeg = new ModelRenderer(a, 44, 10);
        modelHorse31.backLeftLeg.addBox(2.6f, -6.0f, -6.0f, 0, 3, 16);
        a.backLeftLeg.setRotationPoint(0.0f, 4.0f, -10.0f);
        ModelHorse modelHorse33 = a;
        a.tailMiddle = new ModelRenderer(a, 44, 5);
        modelHorse14.tailMiddle.addBox(-2.6f, -6.0f, -6.0f, 0, 3, 16);
        a.tailMiddle.setRotationPoint(0.0f, 4.0f, -10.0f);
        a.frontLeftShin = new ModelRenderer(a, 58, 0);
        a.frontLeftShin.addBox(-1.0f, -11.5f, 5.0f, 2, 16, 4);
        ModelHorse modelHorse34 = a;
        modelHorse34.frontLeftShin.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse34.setBoxRotation(modelHorse34.frontLeftShin, 0.5235988f, 0.0f, 0.0f);
        ModelHorse modelHorse35 = a;
        modelHorse34.frontRightLeg = new ModelRenderer(a, 80, 12);
        modelHorse34.frontRightLeg.method1829(-2.5f, -10.1f, -7.0f, 5, 5, 12, 0.2f);
        modelHorse34.frontRightLeg.setRotationPoint(0.0f, 4.0f, -10.0f);
        modelHorse34.setBoxRotation(modelHorse34.frontRightLeg, 0.5235988f, 0.0f, 0.0f);
    }

    @Override
    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
        ModelHorse modelHorse;
        float f;
        ModelHorse a5;
        ModelHorse modelHorse2 = a5;
        EntityLivingBase entityLivingBase = a;
        super.setLivingAnimations(entityLivingBase, a2, a3, a4);
        EntityLivingBase entityLivingBase2 = a;
        float a6 = modelHorse2.updateHorseRotation(entityLivingBase.onGroundSpeedFactor, entityLivingBase2.cameraPitch, a4);
        EntityLivingBase entityLivingBase3 = a;
        float a7 = modelHorse2.updateHorseRotation(entityLivingBase2.limbSwing, entityLivingBase3.lastDamage, a4);
        EntityLivingBase entityLivingBase4 = a;
        double a8 = entityLivingBase3.newRotationPitch + (entityLivingBase4.isJumping - entityLivingBase4.newRotationPitch) * a4;
        float a9 = a7 - a6;
        double a10 = a8 / 57.295776f;
        if (a9 > 20.0f) {
            a9 = 20.0f;
        }
        if (a9 < -20.0f) {
            a9 = -20.0f;
        }
        if (a3 > 0.2f) {
            a10 += MathHelper.sqrt_float(a2 * 0.4f) * 0.15f * a3;
        }
        EntityHorse a11 = (EntityHorse)a;
        float a12 = a11.getMouthOpennessAngle(a4);
        float a13 = a11.getGrassEatingAmount(a4);
        float a14 = 1.0f - a13;
        float a15 = a11.getRearingAmount(a4);
        boolean a16 = a11.gallopTime != 0;
        EntityHorse entityHorse = a11;
        boolean a17 = entityHorse.canWearArmor();
        boolean a18 = entityHorse.horseJumping != null;
        float a19 = (float)a.chunkCoordY + a4;
        float a20 = MathHelper.sqrt_float(a2 * 0.6662f + (float)Math.PI);
        float a21 = a20 * 0.8f * a3;
        ModelHorse modelHorse3 = a5;
        ModelHorse modelHorse4 = a5;
        ModelHorse modelHorse5 = a5;
        ModelHorse modelHorse6 = a5;
        modelHorse6.muleRightEar.rotateAngleX = 4.0f;
        modelHorse6.muleRightEar.rotationPointZ = -10.0f;
        modelHorse6.tailTip.rotateAngleX = 3.0f;
        modelHorse6.field_178711_b.rotationPointZ = 14.0f;
        modelHorse6.horseRightFaceMetal.rotateAngleX = 3.0f;
        modelHorse6.horseRightFaceMetal.rotationPointZ = 10.0f;
        modelHorse6.mane.offsetY = 0.0f;
        modelHorse6.muleRightEar.offsetY = 0.5235988f + a10;
        modelHorse6.muleRightEar.offsetZ = a9 / 57.295776f;
        modelHorse6.muleRightEar.offsetY = a13 * (0.2617994f + a10) + a12 * 2.18166f + (1.0f - Math.max(a13, a12)) * a5.muleRightEar.offsetY;
        modelHorse6.muleRightEar.offsetZ = a13 * a9 / 57.295776f + (1.0f - Math.max(a13, a12)) * a5.muleRightEar.offsetZ;
        modelHorse6.muleRightEar.rotateAngleX = a13 * -6.0f + a12 * 11.0f + (1.0f - Math.max(a13, a12)) * a5.muleRightEar.rotateAngleX;
        modelHorse6.muleRightEar.rotationPointZ = a13 * -1.0f + a12 * -10.0f + (1.0f - Math.max(a13, a12)) * a5.muleRightEar.rotationPointZ;
        modelHorse6.tailTip.rotateAngleX = a13 * 9.0f + a14 * a5.tailTip.rotateAngleX;
        modelHorse6.field_178711_b.rotationPointZ = a13 * 18.0f + a14 * a5.field_178711_b.rotationPointZ;
        modelHorse6.horseRightFaceMetal.rotateAngleX = a13 * 5.5f + a14 * a5.horseRightFaceMetal.rotateAngleX;
        modelHorse6.horseRightFaceMetal.rotationPointZ = a13 * 15.0f + a14 * a5.horseRightFaceMetal.rotationPointZ;
        modelHorse6.mane.offsetY = a13 * -45.0f / 57.295776f + a14 * a5.mane.offsetY;
        modelHorse6.backRightLeg.rotateAngleX = a5.muleRightEar.rotateAngleX;
        modelHorse6.muleRightChest.rotateAngleX = a5.muleRightEar.rotateAngleX;
        modelHorse6.backLeftHoof.rotateAngleX = a5.muleRightEar.rotateAngleX;
        modelHorse6.frontRightShin.rotateAngleX = a5.muleRightEar.rotateAngleX;
        modelHorse6.frontRightHoof.rotateAngleX = a5.muleRightEar.rotateAngleX;
        modelHorse6.backRightShin.rotateAngleX = 0.02f;
        modelHorse6.muleLeftEar.rotateAngleX = 0.0f;
        modelHorse6.frontLeftShin.rotateAngleX = a5.muleRightEar.rotateAngleX;
        modelHorse6.backRightLeg.rotationPointZ = a5.muleRightEar.rotationPointZ;
        modelHorse6.muleRightChest.rotationPointZ = a5.muleRightEar.rotationPointZ;
        modelHorse6.backLeftHoof.rotationPointZ = a5.muleRightEar.rotationPointZ;
        modelHorse6.frontRightShin.rotationPointZ = a5.muleRightEar.rotationPointZ;
        modelHorse6.frontRightHoof.rotationPointZ = a5.muleRightEar.rotationPointZ;
        modelHorse6.backRightShin.rotationPointZ = 0.02f - a15 * 1.0f;
        modelHorse6.muleLeftEar.rotationPointZ = 0.0f + a15 * 1.0f;
        modelHorse6.frontLeftShin.rotationPointZ = a5.muleRightEar.rotationPointZ;
        modelHorse6.backRightLeg.offsetY = a5.muleRightEar.offsetY;
        modelHorse6.muleRightChest.offsetY = a5.muleRightEar.offsetY;
        modelHorse6.backLeftHoof.offsetY = a5.muleRightEar.offsetY;
        modelHorse6.frontRightShin.offsetY = a5.muleRightEar.offsetY;
        modelHorse6.frontRightHoof.offsetY = a5.muleRightEar.offsetY;
        modelHorse6.backRightShin.offsetY = 0.0f - 0.09424778f * a15;
        modelHorse6.muleLeftEar.offsetY = 0.0f + 0.15707964f * a15;
        modelHorse6.frontLeftShin.offsetY = a5.muleRightEar.offsetY;
        modelHorse6.backRightLeg.offsetZ = a5.muleRightEar.offsetZ;
        modelHorse6.muleRightChest.offsetZ = a5.muleRightEar.offsetZ;
        modelHorse6.backLeftHoof.offsetZ = a5.muleRightEar.offsetZ;
        modelHorse6.frontRightShin.offsetZ = a5.muleRightEar.offsetZ;
        modelHorse6.frontRightHoof.offsetZ = a5.muleRightEar.offsetZ;
        modelHorse6.backRightShin.offsetZ = 0.0f;
        modelHorse6.muleLeftEar.offsetZ = 0.0f;
        modelHorse6.frontLeftShin.offsetZ = a5.muleRightEar.offsetZ;
        modelHorse6.backRightHoof.offsetY = a21 / 5.0f;
        modelHorse5.horseRightFaceMetal.offsetY = -a21 / 5.0f;
        float a22 = 1.5707964f;
        float a23 = 4.712389f;
        float a24 = -1.0471976f;
        float a25 = 0.2617994f * a13;
        float a26 = MathHelper.sqrt_float(a19 * 0.6f + (float)Math.PI);
        modelHorse4.horseRightRein.rotateAngleX = -2.0f * a13 + 9.0f * a14;
        modelHorse5.horseRightRein.rotationPointZ = -2.0f * a13 + -8.0f * a14;
        modelHorse4.horseRightSaddleRope.rotateAngleX = a5.horseRightRein.rotateAngleX;
        modelHorse4.horseRightSaddleRope.rotationPointZ = a5.horseRightRein.rotationPointZ;
        modelHorse4.backLeftShin.rotateAngleX = a5.field_178712_c.rotateAngleX + MathHelper.cos(1.5707964f + a25 + a14 * -a20 * 0.5f * a3) * 7.0f;
        modelHorse4.backLeftShin.rotationPointZ = a5.field_178712_c.rotationPointZ + MathHelper.sqrt_float(4.712389f + a25 + a14 * -a20 * 0.5f * a3) * 7.0f;
        modelHorse4.frontLeftLeg.rotateAngleX = a5.horseFaceRopes.rotateAngleX + MathHelper.cos(1.5707964f + a25 + a14 * a20 * 0.5f * a3) * 7.0f;
        modelHorse4.frontLeftLeg.rotationPointZ = a5.horseFaceRopes.rotationPointZ + MathHelper.sqrt_float(4.712389f + a25 + a14 * a20 * 0.5f * a3) * 7.0f;
        float a27 = (-1.0471976f + a26) * a13 + a21 * a14;
        float a28 = (-1.0471976f + -a26) * a13 + -a21 * a14;
        modelHorse4.horseLeftFaceMetal.rotateAngleX = a5.horseRightRein.rotateAngleX + MathHelper.cos(1.5707964f + a27) * 7.0f;
        modelHorse4.horseLeftFaceMetal.rotationPointZ = a5.horseRightRein.rotationPointZ + MathHelper.sqrt_float(4.712389f + a27) * 7.0f;
        modelHorse4.horseLeftRein.rotateAngleX = a5.horseRightSaddleRope.rotateAngleX + MathHelper.cos(1.5707964f + a28) * 7.0f;
        modelHorse4.horseLeftRein.rotationPointZ = a5.horseRightSaddleRope.rotationPointZ + MathHelper.sqrt_float(4.712389f + a28) * 7.0f;
        modelHorse4.field_178712_c.offsetY = a25 + -a20 * 0.5f * a3 * a14;
        modelHorse4.backLeftShin.offsetY = -0.08726646f * a13 + (-a20 * 0.5f * a3 - Math.max(0.0f, a20 * 0.5f * a3)) * a14;
        modelHorse4.horseLeftSaddleMetal.offsetY = a5.backLeftShin.offsetY;
        modelHorse4.horseFaceRopes.offsetY = a25 + a20 * 0.5f * a3 * a14;
        modelHorse4.frontLeftLeg.offsetY = -0.08726646f * a13 + (a20 * 0.5f * a3 - Math.max(0.0f, -a20 * 0.5f * a3)) * a14;
        modelHorse4.muleLeftChest.offsetY = a5.frontLeftLeg.offsetY;
        modelHorse4.horseRightRein.offsetY = a27;
        modelHorse4.horseLeftFaceMetal.offsetY = (a5.horseRightRein.offsetY + (float)Math.PI * Math.max(0.0f, 0.2f + a26 * 0.2f)) * a13 + (a21 + Math.max(0.0f, a20 * 0.5f * a3)) * a14;
        modelHorse4.horseSaddleFront.offsetY = a5.horseLeftFaceMetal.offsetY;
        modelHorse4.horseRightSaddleRope.offsetY = a28;
        modelHorse4.horseLeftRein.offsetY = (a5.horseRightSaddleRope.offsetY + (float)Math.PI * Math.max(0.0f, 0.2f - a26 * 0.2f)) * a13 + (-a21 + Math.max(0.0f, -a20 * 0.5f * a3)) * a14;
        modelHorse4.frontLeftHoof.offsetY = a5.horseLeftRein.offsetY;
        modelHorse3.horseLeftSaddleMetal.rotateAngleX = a5.backLeftShin.rotateAngleX;
        modelHorse3.horseLeftSaddleMetal.rotationPointZ = a5.backLeftShin.rotationPointZ;
        modelHorse3.muleLeftChest.rotateAngleX = a5.frontLeftLeg.rotateAngleX;
        modelHorse3.muleLeftChest.rotationPointZ = a5.frontLeftLeg.rotationPointZ;
        ModelHorse modelHorse7 = a5;
        modelHorse7.horseSaddleFront.rotateAngleX = a5.horseLeftFaceMetal.rotateAngleX;
        modelHorse7.horseSaddleFront.rotationPointZ = a5.horseLeftFaceMetal.rotationPointZ;
        a5.frontLeftHoof.rotateAngleX = a5.horseLeftRein.rotateAngleX;
        modelHorse7.frontLeftHoof.rotationPointZ = a5.horseLeftRein.rotationPointZ;
        if (a17) {
            ModelHorse modelHorse8 = a5;
            modelHorse8.horseLeftEar.rotateAngleX = a13 * 0.5f + a14 * 2.0f;
            modelHorse8.horseLeftEar.rotationPointZ = a13 * 11.0f + a14 * 2.0f;
            modelHorse8.tailBase.rotateAngleX = a5.horseLeftEar.rotateAngleX;
            modelHorse8.horseLeftSaddleRope.rotateAngleX = a5.horseLeftEar.rotateAngleX;
            modelHorse8.horseSaddleBack.rotateAngleX = a5.horseLeftEar.rotateAngleX;
            modelHorse8.body.rotateAngleX = a5.horseLeftEar.rotateAngleX;
            modelHorse8.horseRightEar.rotateAngleX = a5.horseLeftEar.rotateAngleX;
            modelHorse8.horseRightSaddleMetal.rotateAngleX = a5.horseLeftEar.rotateAngleX;
            modelHorse8.backRightHoof.rotateAngleX = a5.horseRightFaceMetal.rotateAngleX;
            modelHorse8.tailBase.rotationPointZ = a5.horseLeftEar.rotationPointZ;
            modelHorse8.horseLeftSaddleRope.rotationPointZ = a5.horseLeftEar.rotationPointZ;
            modelHorse8.horseSaddleBack.rotationPointZ = a5.horseLeftEar.rotationPointZ;
            modelHorse8.body.rotationPointZ = a5.horseLeftEar.rotationPointZ;
            modelHorse8.horseRightEar.rotationPointZ = a5.horseLeftEar.rotationPointZ;
            modelHorse8.horseRightSaddleMetal.rotationPointZ = a5.horseLeftEar.rotationPointZ;
            modelHorse8.backRightHoof.rotationPointZ = a5.horseRightFaceMetal.rotationPointZ;
            modelHorse8.horseLeftEar.offsetY = a5.mane.offsetY;
            modelHorse8.tailBase.offsetY = a5.mane.offsetY;
            modelHorse8.horseLeftSaddleRope.offsetY = a5.mane.offsetY;
            modelHorse8.backLeftLeg.rotateAngleX = a5.muleRightEar.rotateAngleX;
            modelHorse8.tailMiddle.rotateAngleX = a5.muleRightEar.rotateAngleX;
            modelHorse8.frontRightLeg.rotateAngleX = a5.muleRightEar.rotateAngleX;
            modelHorse8.neck.rotateAngleX = a5.muleRightEar.rotateAngleX;
            modelHorse8.head.rotateAngleX = a5.muleRightEar.rotateAngleX;
            modelHorse8.backLeftLeg.rotationPointZ = a5.muleRightEar.rotationPointZ;
            modelHorse8.tailMiddle.rotationPointZ = a5.muleRightEar.rotationPointZ;
            modelHorse8.frontRightLeg.rotationPointZ = a5.muleRightEar.rotationPointZ;
            modelHorse8.neck.rotationPointZ = a5.muleRightEar.rotationPointZ;
            modelHorse8.head.rotationPointZ = a5.muleRightEar.rotationPointZ;
            modelHorse8.backLeftLeg.offsetY = (float)a10;
            modelHorse8.tailMiddle.offsetY = (float)a10;
            modelHorse8.frontRightLeg.offsetY = a5.muleRightEar.offsetY;
            modelHorse8.neck.offsetY = a5.muleRightEar.offsetY;
            modelHorse8.head.offsetY = a5.muleRightEar.offsetY;
            modelHorse8.frontRightLeg.offsetZ = a5.muleRightEar.offsetZ;
            modelHorse8.neck.offsetZ = a5.muleRightEar.offsetZ;
            modelHorse8.backLeftLeg.offsetZ = a5.muleRightEar.offsetZ;
            modelHorse8.head.offsetZ = a5.muleRightEar.offsetZ;
            modelHorse8.tailMiddle.offsetZ = a5.muleRightEar.offsetZ;
            ModelHorse modelHorse9 = a5;
            if (a18) {
                modelHorse9.horseSaddleBack.offsetY = -1.0471976f;
                ModelHorse modelHorse10 = a5;
                modelHorse10.horseRightEar.offsetY = -1.0471976f;
                modelHorse10.body.offsetY = -1.0471976f;
                modelHorse10.horseRightSaddleMetal.offsetY = -1.0471976f;
                modelHorse10.horseSaddleBack.textureHeight = 0.0f;
                modelHorse10.horseRightEar.textureHeight = 0.0f;
                modelHorse10.body.textureHeight = 0.0f;
                modelHorse10.horseRightSaddleMetal.textureHeight = 0.0f;
            } else {
                modelHorse9.horseSaddleBack.offsetY = a21 / 3.0f;
                ModelHorse modelHorse11 = a5;
                modelHorse11.horseRightEar.offsetY = a21 / 3.0f;
                modelHorse11.body.offsetY = a21 / 3.0f;
                modelHorse11.horseRightSaddleMetal.offsetY = a21 / 3.0f;
                modelHorse11.horseSaddleBack.textureHeight = a21 / 5.0f;
                modelHorse11.horseRightEar.textureHeight = a21 / 5.0f;
                modelHorse11.body.textureHeight = -a21 / 5.0f;
                modelHorse11.horseRightSaddleMetal.textureHeight = -a21 / 5.0f;
            }
        }
        a22 = -1.3089f + a3 * 1.5f;
        if (f > 0.0f) {
            a22 = 0.0f;
        }
        ModelHorse modelHorse12 = a5;
        if (a16) {
            modelHorse12.tailTip.offsetZ = MathHelper.sqrt_float(a19 * 0.7f);
            a22 = 0.0f;
            modelHorse = a5;
        } else {
            modelHorse12.tailTip.offsetZ = 0.0f;
            modelHorse = a5;
        }
        modelHorse.field_178711_b.offsetZ = a5.tailTip.offsetZ;
        ModelHorse modelHorse13 = a5;
        modelHorse13.horseSaddleBottom.offsetZ = a5.tailTip.offsetZ;
        modelHorse13.field_178711_b.rotateAngleX = a5.tailTip.rotateAngleX;
        a5.horseSaddleBottom.rotateAngleX = a5.tailTip.rotateAngleX;
        modelHorse13.field_178711_b.rotationPointZ = a5.tailTip.rotationPointZ;
        modelHorse13.horseSaddleBottom.rotationPointZ = a5.tailTip.rotationPointZ;
        modelHorse13.tailTip.offsetY = a22;
        modelHorse13.field_178711_b.offsetY = a22;
        modelHorse13.horseSaddleBottom.offsetY = -0.2618f + a22;
    }
}

