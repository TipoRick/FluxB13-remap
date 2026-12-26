/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelBoat
extends ModelBase {
    public ModelRenderer[] boatSides = new ModelRenderer[5];

    public ModelBoat() {
        ModelBoat a;
        ModelBoat modelBoat = a;
        ModelBoat modelBoat2 = a;
        ModelBoat modelBoat3 = a;
        modelBoat3.boatSides[0] = new ModelRenderer(a, 0, 8);
        modelBoat3.boatSides[1] = new ModelRenderer(a, 0, 0);
        modelBoat3.boatSides[2] = new ModelRenderer(a, 0, 0);
        modelBoat3.boatSides[3] = new ModelRenderer(a, 0, 0);
        modelBoat2.boatSides[4] = new ModelRenderer(a, 0, 0);
        int a2 = 24;
        int a3 = 6;
        int a4 = 20;
        int a5 = 4;
        modelBoat.boatSides[0].method1829(-a2 / 2, -a4 / 2 + 2, -3.0f, a2, a4 - 4, 4, 0.0f);
        modelBoat2.boatSides[0].setRotationPoint(0.0f, a5, 0.0f);
        modelBoat.boatSides[1].method1829(-a2 / 2 + 2, -a3 - 1, -1.0f, a2 - 4, a3, 2, 0.0f);
        modelBoat.boatSides[1].setRotationPoint(-a2 / 2 + 1, a5, 0.0f);
        modelBoat.boatSides[2].method1829(-a2 / 2 + 2, -a3 - 1, -1.0f, a2 - 4, a3, 2, 0.0f);
        modelBoat.boatSides[2].setRotationPoint(a2 / 2 - 1, a5, 0.0f);
        modelBoat.boatSides[3].method1829(-a2 / 2 + 2, -a3 - 1, -1.0f, a2 - 4, a3, 2, 0.0f);
        modelBoat.boatSides[3].setRotationPoint(0.0f, a5, -a4 / 2 + 1);
        modelBoat.boatSides[4].method1829(-a2 / 2 + 2, -a3 - 1, -1.0f, a2 - 4, a3, 2, 0.0f);
        modelBoat.boatSides[4].setRotationPoint(0.0f, a5, a4 / 2 - 1);
        modelBoat.boatSides[0].offsetY = 1.5707964f;
        modelBoat.boatSides[1].offsetZ = 4.712389f;
        modelBoat.boatSides[2].offsetZ = 1.5707964f;
        modelBoat.boatSides[3].offsetZ = (float)Math.PI;
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        int a8;
        int n = a8 = 0;
        while (true) {
            ModelBoat a9;
            if (n >= 5) break;
            a9.boatSides[a8++].render(a7);
            n = a8;
        }
    }
}

