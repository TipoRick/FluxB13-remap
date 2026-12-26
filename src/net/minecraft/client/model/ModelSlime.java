/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelSlime
extends ModelBase {
    public ModelRenderer slimeBodies;
    public ModelRenderer slimeRightEye;
    public ModelRenderer slimeLeftEye;
    public ModelRenderer slimeMouth;

    /*
     * WARNING - void declaration
     */
    public ModelSlime(int n) {
        void a;
        ModelSlime a2;
        this.slimeRightEye = new ModelRenderer(a2, 0, (int)a);
        a2.slimeRightEye.addBox(-4.0f, 16.0f, -4.0f, 8, 8, 8);
        if (n > 0) {
            a2.slimeRightEye = new ModelRenderer(a2, 0, (int)a);
            a2.slimeRightEye.addBox(-3.0f, 17.0f, -3.0f, 6, 6, 6);
            a2.slimeBodies = new ModelRenderer(a2, 32, 0);
            a2.slimeBodies.addBox(-3.25f, 18.0f, -3.5f, 2, 2, 2);
            a2.slimeMouth = new ModelRenderer(a2, 32, 4);
            a2.slimeMouth.addBox(1.25f, 18.0f, -3.5f, 2, 2, 2);
            a2.slimeLeftEye = new ModelRenderer(a2, 32, 8);
            a2.slimeLeftEye.addBox(0.0f, 21.0f, -3.5f, 1, 1, 1);
        }
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelSlime a8;
        ModelSlime modelSlime = a8;
        modelSlime.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelSlime.slimeRightEye.render(a7);
        if (modelSlime.slimeBodies != null) {
            ModelSlime modelSlime2 = a8;
            modelSlime2.slimeBodies.render(a7);
            modelSlime2.slimeMouth.render(a7);
            modelSlime2.slimeLeftEye.render(a7);
        }
    }
}

