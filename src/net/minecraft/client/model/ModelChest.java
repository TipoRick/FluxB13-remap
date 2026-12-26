/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelChest
extends ModelBase {
    public ModelRenderer chestLid;
    public ModelRenderer chestBelow;
    public ModelRenderer chestKnob;

    public ModelChest() {
        ModelChest a;
        ModelChest modelChest = a;
        modelChest.chestBelow = new ModelRenderer(a, 0, 0).setTextureOffset(64, 64);
        a.chestBelow.method1829(0.0f, -5.0f, -14.0f, 14, 5, 14, 0.0f);
        modelChest.chestBelow.rotationPointY = 1.0f;
        modelChest.chestBelow.rotateAngleX = 7.0f;
        modelChest.chestBelow.rotationPointZ = 15.0f;
        ModelChest modelChest2 = a;
        modelChest.chestKnob = new ModelRenderer(a, 0, 0).setTextureOffset(64, 64);
        modelChest.chestKnob.method1829(-1.0f, -2.0f, -15.0f, 2, 4, 1, 0.0f);
        modelChest.chestKnob.rotationPointY = 8.0f;
        modelChest.chestKnob.rotateAngleX = 7.0f;
        modelChest.chestKnob.rotationPointZ = 15.0f;
        ModelChest modelChest3 = a;
        modelChest.chestLid = new ModelRenderer(a, 0, 19).setTextureOffset(64, 64);
        modelChest.chestLid.method1829(0.0f, 0.0f, 0.0f, 14, 10, 14, 0.0f);
        modelChest.chestLid.rotationPointY = 1.0f;
        modelChest.chestLid.rotateAngleX = 6.0f;
        modelChest.chestLid.rotationPointZ = 1.0f;
    }

    public void renderAll() {
        ModelChest a;
        ModelChest modelChest = a;
        ModelChest modelChest2 = a;
        modelChest.chestKnob.offsetY = modelChest2.chestBelow.offsetY;
        modelChest.chestBelow.render(0.0625f);
        modelChest2.chestKnob.render(0.0625f);
        modelChest.chestLid.render(0.0625f);
    }
}

