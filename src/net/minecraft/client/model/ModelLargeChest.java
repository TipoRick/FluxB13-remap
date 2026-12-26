/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelChest;
import net.minecraft.client.model.ModelRenderer;

public class ModelLargeChest
extends ModelChest {
    public ModelLargeChest() {
        ModelLargeChest a;
        ModelLargeChest modelLargeChest = a;
        modelLargeChest.chestBelow = new ModelRenderer(a, 0, 0).setTextureOffset(128, 64);
        a.chestBelow.method1829(0.0f, -5.0f, -14.0f, 30, 5, 14, 0.0f);
        modelLargeChest.chestBelow.rotationPointY = 1.0f;
        modelLargeChest.chestBelow.rotateAngleX = 7.0f;
        modelLargeChest.chestBelow.rotationPointZ = 15.0f;
        ModelLargeChest modelLargeChest2 = a;
        modelLargeChest.chestKnob = new ModelRenderer(a, 0, 0).setTextureOffset(128, 64);
        modelLargeChest.chestKnob.method1829(-1.0f, -2.0f, -15.0f, 2, 4, 1, 0.0f);
        modelLargeChest.chestKnob.rotationPointY = 16.0f;
        modelLargeChest.chestKnob.rotateAngleX = 7.0f;
        modelLargeChest.chestKnob.rotationPointZ = 15.0f;
        ModelLargeChest modelLargeChest3 = a;
        modelLargeChest.chestLid = new ModelRenderer(a, 0, 19).setTextureOffset(128, 64);
        modelLargeChest.chestLid.method1829(0.0f, 0.0f, 0.0f, 30, 10, 14, 0.0f);
        modelLargeChest.chestLid.rotationPointY = 1.0f;
        modelLargeChest.chestLid.rotateAngleX = 6.0f;
        modelLargeChest.chestLid.rotationPointZ = 1.0f;
    }
}

