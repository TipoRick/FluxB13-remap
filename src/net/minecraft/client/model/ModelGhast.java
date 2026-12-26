/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import java.util.Random;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelGhast
extends ModelBase {
    public ModelRenderer[] tentacles = new ModelRenderer[9];
    public ModelRenderer body;

    /*
     * WARNING - void declaration
     */
    @Override
    public void render(Entity entity, float f, float f2, float f3, float f4, float f5, float f6) {
        int n;
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        ModelGhast a8;
        ModelGhast modelGhast = a8;
        modelGhast.setRotationAngles((float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2, (Entity)a);
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate(0.0f, 0.6f, 0.0f);
        modelGhast.body.render((float)a2);
        ModelRenderer[] modelRendererArray = modelGhast.tentacles;
        int n2 = modelGhast.tentacles.length;
        int n3 = n = 0;
        while (n3 < n2) {
            modelRendererArray[n++].render((float)a2);
            n3 = n;
        }
        GlStateManager.pushMatrix();
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelGhast a8;
        int a9;
        int n = a9 = 0;
        while (n < a8.tentacles.length) {
            ModelRenderer modelRenderer = a8.tentacles[a9];
            float f = 0.2f * MathHelper.cos(a3 * 0.3f + (float)a9);
            modelRenderer.offsetY = f + 0.4f;
            n = ++a9;
        }
    }

    /*
     * WARNING - void declaration
     */
    public ModelGhast() {
        void a;
        ModelGhast a2;
        int n = -16;
        a2.body = new ModelRenderer(a2, 0, 0);
        a2.body.addBox(-8.0f, -8.0f, -8.0f, 16, 16, 16);
        a2.body.rotateAngleX += (float)(24 + a);
        Random a3 = new Random(1660L);
        int a4 = 0;
        int n2 = a4;
        while (n2 < a2.tentacles.length) {
            ModelGhast modelGhast = a2;
            modelGhast.tentacles[a4] = new ModelRenderer(a2, 0, 0);
            float a5 = (((float)(a4 % 3) - (float)(a4 / 3 % 2) * 0.5f + 0.25f) / 2.0f * 2.0f - 1.0f) * 5.0f;
            float a6 = ((float)(a4 / 3) / 2.0f * 2.0f - 1.0f) * 5.0f;
            int a7 = a3.nextInt(7) + 8;
            modelGhast.tentacles[a4].addBox(-1.0f, 0.0f, -1.0f, 2, a7, 2);
            a2.tentacles[a4].rotationPointY = a5;
            a2.tentacles[a4].rotationPointZ = a6;
            ModelRenderer modelRenderer = a2.tentacles[a4];
            modelRenderer.rotateAngleX = 31 + a;
            n2 = ++a4;
        }
    }
}

