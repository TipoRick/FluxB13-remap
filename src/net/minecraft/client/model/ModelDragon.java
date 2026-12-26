/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityDragon;

public class ModelDragon
extends ModelBase {
    private float partialTicks;
    private ModelRenderer head;
    private ModelRenderer spine;
    private ModelRenderer jaw;
    private ModelRenderer body;
    private ModelRenderer rearLeg;
    private ModelRenderer frontLeg;
    private ModelRenderer rearLegTip;
    private ModelRenderer frontLegTip;
    private ModelRenderer rearFoot;
    private ModelRenderer frontFoot;
    private ModelRenderer wing;
    private ModelRenderer wingTip;

    /*
     * WARNING - void declaration
     */
    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        int a8;
        int a9;
        float a10;
        double[] a11;
        int a12;
        ModelDragon a13;
        void a14;
        GlStateManager.disableRescaleNormal();
        EntityDragon entityDragon = (EntityDragon)a;
        void v0 = a14;
        float a15 = entityDragon.prevAnimTime + (v0.animTime - a14.prevAnimTime) * a13.partialTicks;
        a13.rearFoot.offsetY = (float)(Math.sin(a15 * (float)Math.PI * 2.0f) + 1.0) * 0.2f;
        float a16 = (float)(Math.sin(a15 * (float)Math.PI * 2.0f - 1.0f) + 1.0);
        a16 = (a16 * a16 * 1.0f + a16 * 2.0f) * 0.05f;
        GlStateManager.translate(0.0f, a16 - 2.0f, -3.0f);
        GlStateManager.clearColor(a16 * 2.0f, 1.0f, 0.0f, 0.0f);
        float a17 = -30.0f;
        float a18 = 0.0f;
        float a19 = 1.5f;
        double[] dArray = v0.getMovementOffsets(6, a13.partialTicks);
        void v1 = a14;
        ModelDragon modelDragon = a13;
        float a20 = modelDragon.updateRotations(v1.getMovementOffsets(5, modelDragon.partialTicks)[0] - a14.getMovementOffsets(10, a13.partialTicks)[0]);
        ModelDragon modelDragon2 = a13;
        float a21 = modelDragon2.updateRotations(v1.getMovementOffsets(5, modelDragon2.partialTicks)[0] + (double)(a20 / 2.0f));
        a17 += 2.0f;
        float a22 = a15 * (float)Math.PI * 2.0f;
        a17 = 20.0f;
        float a23 = -12.0f;
        int n = a12 = 0;
        while (true) {
            if (n >= 5) break;
            double[] a24 = a14.getMovementOffsets(5 - a12, a13.partialTicks);
            float f = (float)Math.cos((float)a12 * 0.45f + a22) * 0.15f;
            ModelDragon modelDragon3 = a13;
            modelDragon3.spine.offsetZ = a13.updateRotations(a24[0] - a11[0]) * (float)Math.PI / 180.0f * a19;
            modelDragon3.spine.offsetY = a10 + (float)(a24[1] - a11[1]) * (float)Math.PI / 180.0f * a19 * 5.0f;
            a13.spine.textureHeight = -a13.updateRotations(a24[0] - (double)a21) * (float)Math.PI / 180.0f * a19;
            modelDragon3.spine.rotateAngleX = a17;
            a13.spine.rotationPointZ = a23;
            a13.spine.rotationPointY = a18;
            a17 = (float)((double)a17 + Math.sin(a13.spine.offsetY) * 10.0);
            a23 = (float)((double)a23 - Math.cos(a13.spine.offsetZ) * Math.cos(a13.spine.offsetY) * 10.0);
            a18 = (float)((double)a18 - Math.sin(a13.spine.offsetZ) * Math.cos(a13.spine.offsetY) * 10.0);
            a13.spine.render(a7);
            n = ++a12;
        }
        ModelDragon modelDragon4 = a13;
        ModelDragon modelDragon5 = a13;
        modelDragon5.wing.rotateAngleX = a17;
        modelDragon5.wing.rotationPointZ = a23;
        modelDragon4.wing.rotationPointY = a18;
        double[] a24 = a14.getMovementOffsets(0, a13.partialTicks);
        ModelDragon modelDragon6 = a13;
        modelDragon4.wing.offsetZ = modelDragon6.updateRotations(a24[0] - a11[0]) * (float)Math.PI / 180.0f * 1.0f;
        a13.wing.textureHeight = -a13.updateRotations(a24[0] - (double)a21) * (float)Math.PI / 180.0f * 1.0f;
        modelDragon6.wing.render(a7);
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate(0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(-a20 * a19 * 1.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.translate(0.0f, -1.0f, 0.0f);
        a13.head.textureHeight = 0.0f;
        a13.head.render(a7);
        int n2 = a9 = 0;
        while (true) {
            if (n2 >= 2) break;
            GlStateManager.disableFog();
            a10 = a15 * (float)Math.PI * 2.0f;
            ModelDragon modelDragon7 = a13;
            modelDragon7.frontLeg.offsetY = 0.125f - (float)Math.cos(a10) * 0.2f;
            modelDragon7.frontLeg.offsetZ = 0.25f;
            modelDragon7.frontLeg.textureHeight = (float)(Math.sin(a10) + 0.125) * 0.8f;
            modelDragon7.body.textureHeight = -((float)(Math.sin(a10 + 2.0f) + 0.5)) * 0.75f;
            modelDragon7.frontLegTip.offsetY = 1.0f + a16 * 0.1f;
            modelDragon7.wingTip.offsetY = 0.5f + a16 * 0.1f;
            modelDragon7.rearLegTip.offsetY = 0.75f + a16 * 0.1f;
            modelDragon7.frontFoot.offsetY = 1.3f + a16 * 0.1f;
            modelDragon7.rearLeg.offsetY = -0.5f - a16 * 0.1f;
            modelDragon7.jaw.offsetY = 0.75f + a16 * 0.1f;
            modelDragon7.frontLeg.render(a7);
            modelDragon7.frontFoot.render(a7);
            modelDragon7.frontLegTip.render(a7);
            GlStateManager.scale(-1.0f, 1.0f, 1.0f);
            if (a9 == 0) {
                GlStateManager.callList(1028);
            }
            n2 = ++a9;
        }
        GlStateManager.pushMatrix();
        GlStateManager.callList(1029);
        GlStateManager.enableDepth();
        float a32 = -((float)Math.sin(a15 * (float)Math.PI * 2.0f)) * 0.0f;
        a22 = a15 * (float)Math.PI * 2.0f;
        a17 = 10.0f;
        a23 = 60.0f;
        a18 = 0.0f;
        a11 = a14.getMovementOffsets(11, a13.partialTicks);
        int n3 = a8 = 0;
        while (true) {
            if (n3 >= 12) break;
            a24 = a14.getMovementOffsets(12 + a8, a13.partialTicks);
            a32 = (float)((double)a32 + Math.sin((float)a8 * 0.45f + a22) * (double)0.05f);
            ModelDragon modelDragon8 = a13;
            modelDragon8.spine.offsetZ = (a13.updateRotations(a24[0] - a11[0]) * a19 + 180.0f) * (float)Math.PI / 180.0f;
            modelDragon8.spine.offsetY = a32 + (float)(a24[1] - a11[1]) * (float)Math.PI / 180.0f * a19 * 5.0f;
            a13.spine.textureHeight = a13.updateRotations(a24[0] - (double)a21) * (float)Math.PI / 180.0f * a19;
            modelDragon8.spine.rotateAngleX = a17;
            a13.spine.rotationPointZ = a23;
            a13.spine.rotationPointY = a18;
            a17 = (float)((double)a17 + Math.sin(a13.spine.offsetY) * 10.0);
            a23 = (float)((double)a23 - Math.cos(a13.spine.offsetZ) * Math.cos(a13.spine.offsetY) * 10.0);
            a18 = (float)((double)a18 - Math.sin(a13.spine.offsetZ) * Math.cos(a13.spine.offsetY) * 10.0);
            a13.spine.render(a7);
            n3 = ++a8;
        }
        GlStateManager.pushMatrix();
    }

    public ModelDragon(float f) {
        ModelDragon a;
        ModelDragon modelDragon = a;
        ModelDragon modelDragon2 = a;
        ModelDragon modelDragon3 = a;
        ModelDragon modelDragon4 = a;
        ModelDragon modelDragon5 = a;
        ModelDragon modelDragon6 = a;
        ModelDragon modelDragon7 = a;
        ModelDragon modelDragon8 = a;
        ModelDragon modelDragon9 = a;
        ModelDragon modelDragon10 = a;
        ModelDragon modelDragon11 = a;
        modelDragon11.frontLeg = (ModelRenderer)256;
        modelDragon11.frontLegTip = (ModelRenderer)256;
        modelDragon10.setTextureOffset("body.body", 0, 0);
        modelDragon10.setTextureOffset("wing.skin", -56, 88);
        modelDragon9.setTextureOffset("wingtip.skin", -56, 144);
        modelDragon9.setTextureOffset("rearleg.main", 0, 0);
        modelDragon8.setTextureOffset("rearfoot.main", 112, 0);
        modelDragon8.setTextureOffset("rearlegtip.main", 196, 0);
        modelDragon7.setTextureOffset("head.upperhead", 112, 30);
        modelDragon7.setTextureOffset("wing.bone", 112, 88);
        modelDragon6.setTextureOffset("head.upperlip", 176, 44);
        modelDragon6.setTextureOffset("jaw.jaw", 176, 65);
        modelDragon5.setTextureOffset("frontleg.main", 112, 104);
        modelDragon5.setTextureOffset("wingtip.bone", 112, 136);
        modelDragon4.setTextureOffset("frontfoot.main", 144, 104);
        modelDragon4.setTextureOffset("neck.box", 192, 104);
        modelDragon3.setTextureOffset("frontlegtip.main", 226, 138);
        modelDragon3.setTextureOffset("body.scale", 220, 53);
        modelDragon2.setTextureOffset("head.scale", 0, 0);
        modelDragon2.setTextureOffset("neck.scale", 48, 0);
        modelDragon.setTextureOffset("head.nostril", 112, 0);
        float a2 = -16.0f;
        ModelDragon modelDragon12 = a;
        modelDragon.wing = new ModelRenderer(a, "head");
        modelDragon.wing.addBox("upperlip", -6.0f, -1.0f, -8.0f + a2, 12, 5, 16);
        a.wing.addBox("upperhead", -8.0f, -8.0f, 6.0f + a2, 16, 16, 16);
        a.wing.isHidden = true;
        a.wing.addBox("scale", -5.0f, -12.0f, 12.0f + a2, 2, 4, 6);
        a.wing.addBox("nostril", -5.0f, -3.0f, -6.0f + a2, 2, 2, 4);
        a.wing.isHidden = false;
        a.wing.addBox("scale", 3.0f, -12.0f, 12.0f + a2, 2, 4, 6);
        a.wing.addBox("nostril", 3.0f, -3.0f, -6.0f + a2, 2, 2, 4);
        a.rearFoot = new ModelRenderer(a, "jaw");
        a.rearFoot.setRotationPoint(0.0f, 4.0f, 8.0f + a2);
        a.rearFoot.addBox("jaw", -6.0f, 0.0f, -16.0f, 12, 4, 16);
        ModelDragon modelDragon13 = a;
        a.wing.addChild(modelDragon13.rearFoot);
        ModelDragon modelDragon14 = a;
        a.spine = new ModelRenderer(a, "neck");
        modelDragon13.spine.addBox("box", -5.0f, -5.0f, -5.0f, 10, 10, 10);
        a.spine.addBox("scale", -1.0f, -9.0f, -3.0f, 2, 4, 6);
        a.head = new ModelRenderer(a, "body");
        a.head.setRotationPoint(0.0f, 4.0f, 8.0f);
        a.head.addBox("body", -12.0f, 0.0f, -16.0f, 24, 24, 64);
        a.head.addBox("scale", -1.0f, -6.0f, -10.0f, 2, 6, 12);
        a.head.addBox("scale", -1.0f, -6.0f, 10.0f, 2, 6, 12);
        a.head.addBox("scale", -1.0f, -6.0f, 30.0f, 2, 6, 12);
        a.frontLeg = new ModelRenderer(a, "wing");
        a.frontLeg.setRotationPoint(-12.0f, 5.0f, 2.0f);
        a.frontLeg.addBox("bone", -56.0f, -4.0f, -4.0f, 56, 8, 8);
        a.frontLeg.addBox("skin", -56.0f, 0.0f, 2.0f, 56, 0, 56);
        a.body = new ModelRenderer(a, "wingtip");
        a.body.setRotationPoint(-56.0f, 0.0f, 0.0f);
        a.body.addBox("bone", -56.0f, -2.0f, -2.0f, 56, 4, 4);
        a.body.addBox("skin", -56.0f, 0.0f, 2.0f, 56, 0, 56);
        ModelDragon modelDragon15 = a;
        ModelDragon modelDragon16 = a;
        modelDragon15.frontLeg.addChild(modelDragon16.body);
        ModelDragon modelDragon17 = a;
        modelDragon15.frontFoot = new ModelRenderer(a, "frontleg");
        modelDragon16.frontFoot.setRotationPoint(-12.0f, 20.0f, 2.0f);
        modelDragon15.frontFoot.addBox("main", -4.0f, -4.0f, -4.0f, 8, 24, 8);
        a.rearLeg = new ModelRenderer(a, "frontlegtip");
        a.rearLeg.setRotationPoint(0.0f, 20.0f, -1.0f);
        a.rearLeg.addBox("main", -3.0f, -1.0f, -3.0f, 6, 24, 6);
        ModelDragon modelDragon18 = a;
        ModelDragon modelDragon19 = a;
        modelDragon18.frontFoot.addChild(modelDragon19.rearLeg);
        ModelDragon modelDragon20 = a;
        modelDragon18.jaw = new ModelRenderer(a, "frontfoot");
        modelDragon19.jaw.setRotationPoint(0.0f, 23.0f, 0.0f);
        modelDragon18.jaw.addBox("main", -4.0f, 0.0f, -12.0f, 8, 4, 16);
        ModelDragon modelDragon21 = a;
        ModelDragon modelDragon22 = a;
        modelDragon21.rearLeg.addChild(modelDragon22.jaw);
        ModelDragon modelDragon23 = a;
        modelDragon21.frontLegTip = new ModelRenderer(a, "rearleg");
        modelDragon22.frontLegTip.setRotationPoint(-16.0f, 16.0f, 42.0f);
        modelDragon21.frontLegTip.addBox("main", -8.0f, -4.0f, -8.0f, 16, 32, 16);
        a.wingTip = new ModelRenderer(a, "rearlegtip");
        a.wingTip.setRotationPoint(0.0f, 32.0f, -4.0f);
        a.wingTip.addBox("main", -6.0f, -2.0f, 0.0f, 12, 32, 12);
        ModelDragon modelDragon24 = a;
        ModelDragon modelDragon25 = a;
        modelDragon24.frontLegTip.addChild(modelDragon25.wingTip);
        ModelDragon modelDragon26 = a;
        modelDragon24.rearLegTip = new ModelRenderer(a, "rearfoot");
        modelDragon25.rearLegTip.setRotationPoint(0.0f, 31.0f, 4.0f);
        modelDragon24.rearLegTip.addBox("main", -9.0f, 0.0f, -20.0f, 18, 6, 24);
        ModelDragon modelDragon27 = a;
        modelDragon27.wingTip.addChild(modelDragon27.rearLegTip);
    }

    private float updateRotations(double a) {
        double d = a;
        while (d >= 180.0) {
            d = a - 360.0;
        }
        double d2 = a;
        while (d2 < -180.0) {
            d2 = a + 360.0;
        }
        return (float)a;
    }

    @Override
    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
        a.partialTicks = a4;
    }
}

