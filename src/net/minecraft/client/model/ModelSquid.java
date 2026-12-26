/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelSquid
extends ModelBase {
    public ModelRenderer[] squidTentacles = new ModelRenderer[8];
    public ModelRenderer squidBody;

    /*
     * WARNING - void declaration
     */
    public ModelSquid() {
        void a;
        ModelSquid a2;
        int n = -16;
        a2.squidBody = new ModelRenderer(a2, 0, 0);
        a2.squidBody.addBox(-6.0f, -8.0f, -6.0f, 12, 16, 12);
        a2.squidBody.rotateAngleX += (float)(24 + a);
        int a3 = 0;
        int n2 = a3;
        while (n2 < a2.squidTentacles.length) {
            int n3 = a3;
            int n4 = a3;
            a2.squidTentacles[n3] = new ModelRenderer(a2, 48, 0);
            double a4 = (double)n3 * Math.PI * 2.0 / (double)a2.squidTentacles.length;
            float a5 = (float)Math.cos(a4) * 5.0f;
            float a6 = (float)Math.sin(a4) * 5.0f;
            ModelSquid modelSquid = a2;
            modelSquid.squidTentacles[a3].rotationPointY = a5;
            modelSquid.squidTentacles[a3].rotationPointZ = a6;
            a2.squidTentacles[a3].addBox(-1.0f, 0.0f, -1.0f, 2, 18, 2);
            modelSquid.squidTentacles[a3].rotateAngleX = 31 + a;
            a4 = (double)a3 * Math.PI * -2.0 / (double)a2.squidTentacles.length + 1.5707963267948966;
            ModelRenderer modelRenderer = a2.squidTentacles[a3];
            modelRenderer.offsetZ = (float)a4;
            n2 = ++a3;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void render(Entity entity, float f, float f2, float f3, float f4, float f5, float f6) {
        int a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        ModelSquid a9;
        ModelSquid modelSquid = a9;
        modelSquid.setRotationAngles((float)a8, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (Entity)a2);
        modelSquid.squidBody.render((float)a3);
        int n = a = 0;
        while (n < a9.squidTentacles.length) {
            a9.squidTentacles[a++].render((float)a3);
            n = a;
        }
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        int n;
        ModelSquid a8;
        ModelRenderer[] modelRendererArray = a8.squidTentacles;
        int n2 = a8.squidTentacles.length;
        int n3 = n = 0;
        while (n3 < n2) {
            modelRendererArray[n++].offsetY = a3;
            n3 = n;
        }
    }
}

