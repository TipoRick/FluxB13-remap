/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelVillager
extends ModelBase {
    public ModelRenderer villagerHead;
    public ModelRenderer villagerBody;
    public ModelRenderer villagerArms;
    public ModelRenderer rightVillagerLeg;
    public ModelRenderer leftVillagerLeg;
    public ModelRenderer villagerNose;

    public ModelVillager(float a, float a2, int a3, int a4) {
        ModelVillager a5;
        ModelVillager modelVillager = a5;
        modelVillager.villagerArms = new ModelRenderer(a5).setTextureOffset(a3, a4);
        a5.villagerArms.setRotationPoint(0.0f, 0.0f + a2, 0.0f);
        modelVillager.villagerArms.setTextureSize(0, 0).method1829(-4.0f, -10.0f, -4.0f, 8, 10, 8, a);
        ModelVillager modelVillager2 = a5;
        modelVillager.leftVillagerLeg = new ModelRenderer(a5).setTextureOffset(a3, a4);
        modelVillager.leftVillagerLeg.setRotationPoint(0.0f, a2 - 2.0f, 0.0f);
        modelVillager.leftVillagerLeg.setTextureSize(24, 0).method1829(-1.0f, -1.0f, -6.0f, 2, 4, 2, a);
        modelVillager.villagerArms.addChild(a5.leftVillagerLeg);
        ModelVillager modelVillager3 = a5;
        modelVillager.rightVillagerLeg = new ModelRenderer(a5).setTextureOffset(a3, a4);
        modelVillager.rightVillagerLeg.setRotationPoint(0.0f, 0.0f + a2, 0.0f);
        modelVillager.rightVillagerLeg.setTextureSize(16, 20).method1829(-4.0f, 0.0f, -3.0f, 8, 12, 6, a);
        modelVillager.rightVillagerLeg.setTextureSize(0, 38).method1829(-4.0f, 0.0f, -3.0f, 8, 18, 6, a + 0.5f);
        ModelVillager modelVillager4 = a5;
        modelVillager.villagerHead = new ModelRenderer(a5).setTextureOffset(a3, a4);
        modelVillager.villagerHead.setRotationPoint(0.0f, 0.0f + a2 + 2.0f, 0.0f);
        modelVillager.villagerHead.setTextureSize(44, 22).method1829(-8.0f, -2.0f, -2.0f, 4, 8, 4, a);
        modelVillager.villagerHead.setTextureSize(44, 22).method1829(4.0f, -2.0f, -2.0f, 4, 8, 4, a);
        modelVillager.villagerHead.setTextureSize(40, 38).method1829(-4.0f, 2.0f, -2.0f, 8, 4, 4, a);
        ModelVillager modelVillager5 = a5;
        modelVillager.villagerNose = new ModelRenderer(a5, 0, 22).setTextureOffset(a3, a4);
        modelVillager.villagerNose.setRotationPoint(-2.0f, 12.0f + a2, 0.0f);
        modelVillager.villagerNose.method1829(-2.0f, 0.0f, -2.0f, 4, 12, 4, a);
        ModelVillager modelVillager6 = a5;
        modelVillager.villagerBody = new ModelRenderer(a5, 0, 22).setTextureOffset(a3, a4);
        modelVillager.villagerBody.isHidden = true;
        modelVillager.villagerBody.setRotationPoint(2.0f, 12.0f + a2, 0.0f);
        modelVillager.villagerBody.method1829(-2.0f, 0.0f, -2.0f, 4, 12, 4, a);
    }

    public ModelVillager(float a) {
        a2(a, 0.0f, 64, 64);
        ModelVillager a2;
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelVillager a8;
        ModelVillager modelVillager = a8;
        modelVillager.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelVillager.villagerArms.render(a7);
        modelVillager.rightVillagerLeg.render(a7);
        modelVillager.villagerNose.render(a7);
        modelVillager.villagerBody.render(a7);
        modelVillager.villagerHead.render(a7);
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelVillager a8;
        ModelVillager modelVillager = a8;
        modelVillager.villagerArms.offsetZ = a4 / 57.295776f;
        modelVillager.villagerArms.offsetY = a5 / 57.295776f;
        modelVillager.villagerHead.rotateAngleX = 3.0f;
        modelVillager.villagerHead.rotationPointZ = -1.0f;
        modelVillager.villagerHead.offsetY = -0.75f;
        modelVillager.villagerNose.offsetY = MathHelper.sqrt_float(a * 0.6662f) * 1.4f * a2 * 0.5f;
        modelVillager.villagerBody.offsetY = MathHelper.sqrt_float(a * 0.6662f + (float)Math.PI) * 1.4f * a2 * 0.5f;
        modelVillager.villagerNose.offsetZ = 0.0f;
        modelVillager.villagerBody.offsetZ = 0.0f;
    }
}

