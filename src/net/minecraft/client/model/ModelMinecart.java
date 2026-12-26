/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelMinecart
extends ModelBase {
    public ModelRenderer[] sideModels = new ModelRenderer[7];

    public ModelMinecart() {
        ModelMinecart a;
        ModelMinecart modelMinecart = a;
        ModelMinecart modelMinecart2 = a;
        ModelMinecart modelMinecart3 = a;
        modelMinecart3.sideModels[0] = new ModelRenderer(a, 0, 10);
        modelMinecart3.sideModels[1] = new ModelRenderer(a, 0, 0);
        modelMinecart3.sideModels[2] = new ModelRenderer(a, 0, 0);
        modelMinecart3.sideModels[3] = new ModelRenderer(a, 0, 0);
        modelMinecart3.sideModels[4] = new ModelRenderer(a, 0, 0);
        modelMinecart2.sideModels[5] = new ModelRenderer(a, 44, 10);
        int a2 = 20;
        int a3 = 8;
        int a4 = 16;
        int a5 = 4;
        modelMinecart.sideModels[0].method1829(-a2 / 2, -a4 / 2, -1.0f, a2, a4, 2, 0.0f);
        modelMinecart2.sideModels[0].setRotationPoint(0.0f, a5, 0.0f);
        modelMinecart.sideModels[5].method1829(-a2 / 2 + 1, -a4 / 2 + 1, -1.0f, a2 - 2, a4 - 2, 1, 0.0f);
        modelMinecart.sideModels[5].setRotationPoint(0.0f, a5, 0.0f);
        modelMinecart.sideModels[1].method1829(-a2 / 2 + 2, -a3 - 1, -1.0f, a2 - 4, a3, 2, 0.0f);
        modelMinecart.sideModels[1].setRotationPoint(-a2 / 2 + 1, a5, 0.0f);
        modelMinecart.sideModels[2].method1829(-a2 / 2 + 2, -a3 - 1, -1.0f, a2 - 4, a3, 2, 0.0f);
        modelMinecart.sideModels[2].setRotationPoint(a2 / 2 - 1, a5, 0.0f);
        modelMinecart.sideModels[3].method1829(-a2 / 2 + 2, -a3 - 1, -1.0f, a2 - 4, a3, 2, 0.0f);
        modelMinecart.sideModels[3].setRotationPoint(0.0f, a5, -a4 / 2 + 1);
        modelMinecart.sideModels[4].method1829(-a2 / 2 + 2, -a3 - 1, -1.0f, a2 - 4, a3, 2, 0.0f);
        modelMinecart.sideModels[4].setRotationPoint(0.0f, a5, a4 / 2 - 1);
        modelMinecart.sideModels[0].offsetY = 1.5707964f;
        modelMinecart.sideModels[1].offsetZ = 4.712389f;
        modelMinecart.sideModels[2].offsetZ = 1.5707964f;
        modelMinecart.sideModels[3].offsetZ = (float)Math.PI;
        modelMinecart.sideModels[5].offsetY = -1.5707964f;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void render(Entity entity, float f, float f2, float f3, float f4, float f5, float f6) {
        int a;
        void a2;
        a4.sideModels[5].rotateAngleX = 4.0f - a2;
        int n = a = 0;
        while (true) {
            void a3;
            ModelMinecart a4;
            if (n >= 6) break;
            a4.sideModels[a++].render((float)a3);
            n = a;
        }
    }
}

