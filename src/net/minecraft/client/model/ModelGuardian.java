/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class ModelGuardian
extends ModelBase {
    private ModelRenderer[] guardianSpines;
    private ModelRenderer[] guardianTail;
    private ModelRenderer guardianBody;
    private ModelRenderer guardianEye;

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelGuardian a8;
        ModelGuardian modelGuardian = a8;
        modelGuardian.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelGuardian.guardianEye.render(a7);
    }

    /*
     * WARNING - void declaration
     */
    public ModelGuardian() {
        void a;
        ModelGuardian a2;
        ModelGuardian modelGuardian = a2;
        a2.textureWidth = 64;
        modelGuardian.textureHeight = 64;
        modelGuardian.guardianSpines = new ModelRenderer[12];
        a2.guardianEye = new ModelRenderer(a2);
        a2.guardianEye.setTextureSize(0, 0).addBox(-6.0f, 10.0f, -8.0f, 12, 12, 16);
        a2.guardianEye.setTextureSize(0, 28).addBox(-8.0f, 10.0f, -6.0f, 2, 12, 12);
        a2.guardianEye.setTextureSize(0, 28).addBox(6.0f, 10.0f, -6.0f, 2, 12, 12, true);
        a2.guardianEye.setTextureSize(16, 40).addBox(-6.0f, 8.0f, -6.0f, 12, 2, 12);
        a2.guardianEye.setTextureSize(16, 40).addBox(-6.0f, 22.0f, -6.0f, 12, 2, 12);
        boolean bl = false;
        void v1 = a;
        while (v1 < a2.guardianSpines.length) {
            ModelGuardian modelGuardian2 = a2;
            modelGuardian2.guardianSpines[a] = new ModelRenderer(a2, 0, 0);
            modelGuardian2.guardianSpines[a].addBox(-1.0f, -4.5f, -1.0f, 2, 9, 2);
            ModelGuardian modelGuardian3 = a2;
            modelGuardian3.guardianEye.addChild(modelGuardian3.guardianSpines[++a]);
            v1 = a;
        }
        ModelGuardian modelGuardian4 = a2;
        modelGuardian4.guardianBody = new ModelRenderer(modelGuardian4, 8, 0);
        modelGuardian4.guardianBody.addBox(-1.0f, 15.0f, 0.0f, 2, 2, 1);
        ModelGuardian modelGuardian5 = a2;
        modelGuardian5.guardianEye.addChild(modelGuardian5.guardianBody);
        a2.guardianTail = new ModelRenderer[3];
        ModelGuardian modelGuardian6 = a2;
        modelGuardian6.guardianTail[0] = new ModelRenderer(a2, 40, 0);
        modelGuardian6.guardianTail[0].addBox(-2.0f, 14.0f, 7.0f, 4, 4, 8);
        ModelGuardian modelGuardian7 = a2;
        modelGuardian7.guardianTail[1] = new ModelRenderer(a2, 0, 54);
        modelGuardian7.guardianTail[1].addBox(0.0f, 14.0f, 0.0f, 3, 3, 7);
        ModelGuardian modelGuardian8 = a2;
        modelGuardian8.guardianTail[2] = new ModelRenderer(a2);
        modelGuardian8.guardianTail[2].setTextureSize(41, 32).addBox(0.0f, 14.0f, 0.0f, 2, 2, 6);
        a2.guardianTail[2].setTextureSize(25, 19).addBox(1.0f, 10.5f, 3.0f, 1, 9, 9);
        ModelGuardian modelGuardian9 = a2;
        ModelGuardian modelGuardian10 = a2;
        modelGuardian9.guardianEye.addChild(modelGuardian10.guardianTail[0]);
        modelGuardian9.guardianTail[0].addChild(a2.guardianTail[1]);
        modelGuardian10.guardianTail[1].addChild(a2.guardianTail[2]);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        int a8;
        void a9;
        ModelGuardian a10;
        EntityGuardian a11 = (EntityGuardian)a7;
        float f = a3 - (float)a11.chunkCoordY;
        ModelGuardian modelGuardian = a10;
        modelGuardian.guardianEye.offsetZ = a4 / 57.295776f;
        modelGuardian.guardianEye.offsetY = a5 / 57.295776f;
        float[] fArray = new float[12];
        fArray[0] = 1.75f;
        fArray[1] = 0.25f;
        fArray[2] = 0.0f;
        fArray[3] = 0.0f;
        fArray[4] = 0.5f;
        fArray[5] = 0.5f;
        fArray[6] = 0.5f;
        fArray[7] = 0.5f;
        fArray[8] = 1.25f;
        fArray[9] = 0.75f;
        fArray[10] = 0.0f;
        fArray[11] = 0.0f;
        float[] a12 = fArray;
        float[] fArray2 = new float[12];
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.25f;
        fArray2[5] = 1.75f;
        fArray2[6] = 1.25f;
        fArray2[7] = 0.75f;
        fArray2[8] = 0.0f;
        fArray2[9] = 0.0f;
        fArray2[10] = 0.0f;
        fArray2[11] = 0.0f;
        float[] a13 = fArray2;
        float[] fArray3 = new float[12];
        fArray3[0] = 0.0f;
        fArray3[1] = 0.0f;
        fArray3[2] = 0.25f;
        fArray3[3] = 1.75f;
        fArray3[4] = 0.0f;
        fArray3[5] = 0.0f;
        fArray3[6] = 0.0f;
        fArray3[7] = 0.0f;
        fArray3[8] = 0.0f;
        fArray3[9] = 0.0f;
        fArray3[10] = 0.75f;
        fArray3[11] = 1.25f;
        float[] a14 = fArray3;
        float[] fArray4 = new float[12];
        fArray4[0] = 0.0f;
        fArray4[1] = 0.0f;
        fArray4[2] = 8.0f;
        fArray4[3] = -8.0f;
        fArray4[4] = -8.0f;
        fArray4[5] = 8.0f;
        fArray4[6] = 8.0f;
        fArray4[7] = -8.0f;
        fArray4[8] = 0.0f;
        fArray4[9] = 0.0f;
        fArray4[10] = 8.0f;
        fArray4[11] = -8.0f;
        float[] a15 = fArray4;
        float[] fArray5 = new float[12];
        fArray5[0] = -8.0f;
        fArray5[1] = -8.0f;
        fArray5[2] = -8.0f;
        fArray5[3] = -8.0f;
        fArray5[4] = 0.0f;
        fArray5[5] = 0.0f;
        fArray5[6] = 0.0f;
        fArray5[7] = 0.0f;
        fArray5[8] = 8.0f;
        fArray5[9] = 8.0f;
        fArray5[10] = 8.0f;
        fArray5[11] = 8.0f;
        float[] a16 = fArray5;
        float[] fArray6 = new float[12];
        fArray6[0] = 8.0f;
        fArray6[1] = -8.0f;
        fArray6[2] = 0.0f;
        fArray6[3] = 0.0f;
        fArray6[4] = -8.0f;
        fArray6[5] = -8.0f;
        fArray6[6] = 8.0f;
        fArray6[7] = 8.0f;
        fArray6[8] = 8.0f;
        fArray6[9] = -8.0f;
        fArray6[10] = 0.0f;
        fArray6[11] = 0.0f;
        float[] a17 = fArray6;
        float a18 = (1.0f - a11.func_175469_o((float)a9)) * 0.55f;
        int n = a8 = 0;
        while (true) {
            if (n >= 12) break;
            a10.guardianSpines[a8].offsetY = (float)Math.PI * a12[a8];
            a10.guardianSpines[a8].offsetZ = (float)Math.PI * a13[a8];
            a10.guardianSpines[a8].textureHeight = (float)Math.PI * a14[a8];
            a10.guardianSpines[a8].rotationPointY = a15[a8] * (1.0f + MathHelper.sqrt_float(a3 * 1.5f + (float)a8) * 0.01f - a18);
            a10.guardianSpines[a8].rotateAngleX = 16.0f + a16[a8] * (1.0f + MathHelper.sqrt_float(a3 * 1.5f + (float)a8) * 0.01f - a18);
            ModelRenderer modelRenderer = a10.guardianSpines[a8];
            float f2 = a17[a8];
            float f3 = 1.0f + MathHelper.sqrt_float(a3 * 1.5f + (float)a8) * 0.01f;
            modelRenderer.rotationPointZ = f2 * (f3 - a18);
            n = ++a8;
        }
        a10.guardianBody.rotationPointZ = -8.25f;
        Entity a22 = Minecraft.getMinecraft().getRenderViewEntity();
        if (a11.isElder()) {
            a22 = a11.getTargetedEntity();
        }
        if (a22 != null) {
            void a19;
            Entity entity;
            Vec3 a20 = a22.getLook(0.0f);
            Vec3 a21 = a7.getLook(0.0f);
            if (a20.yCoord - a21.yCoord > 0.0) {
                entity = a7;
                a10.guardianBody.rotateAngleX = 0.0f;
            } else {
                a10.guardianBody.rotateAngleX = 1.0f;
                entity = a7;
            }
            Vec3 a23 = entity.getPositionEyes(0.0f);
            a23 = new Vec3(a23.zCoord, 0.0, a23.xCoord);
            Vec3 vec3 = new Vec3(a21.zCoord - a20.zCoord, 0.0, a21.xCoord - a20.xCoord).normalize().rotatePitch(1.5707964f);
            double a24 = a23.squareDistanceTo((Vec3)a19);
            a10.guardianBody.rotationPointY = MathHelper.abs((float)Math.abs(a24)) * 2.0f * (float)Math.signum(a24);
        }
        ModelGuardian modelGuardian2 = a10;
        ModelGuardian modelGuardian3 = a10;
        modelGuardian3.guardianBody.compiled = true;
        float a25 = a11.func_175471_a((float)a9);
        modelGuardian3.guardianTail[0].offsetZ = MathHelper.cos(a25) * (float)Math.PI * 0.05f;
        modelGuardian2.guardianTail[1].offsetZ = MathHelper.cos(a25) * (float)Math.PI * 0.1f;
        modelGuardian2.guardianTail[1].rotationPointY = -1.5f;
        modelGuardian2.guardianTail[1].rotateAngleX = 0.5f;
        modelGuardian2.guardianTail[1].rotationPointZ = 14.0f;
        modelGuardian2.guardianTail[2].offsetZ = MathHelper.cos(a25) * (float)Math.PI * 0.15f;
        modelGuardian2.guardianTail[2].rotationPointY = 0.5f;
        modelGuardian2.guardianTail[2].rotateAngleX = 0.5f;
        modelGuardian2.guardianTail[2].rotationPointZ = 6.0f;
    }

    public int func_178706_a() {
        return 54;
    }
}

