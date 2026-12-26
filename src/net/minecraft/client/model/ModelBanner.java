/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelBanner
extends ModelBase {
    public ModelRenderer bannerSlate;
    public ModelRenderer bannerStand;
    public ModelRenderer bannerTop;

    public ModelBanner() {
        ModelBanner a;
        ModelBanner modelBanner = a;
        ModelBanner modelBanner2 = a;
        modelBanner2.textureWidth = 64;
        modelBanner2.textureHeight = 64;
        modelBanner.bannerSlate = new ModelRenderer(a, 0, 0);
        a.bannerSlate.method1829(-10.0f, 0.0f, -2.0f, 20, 40, 1, 0.0f);
        ModelBanner modelBanner3 = a;
        modelBanner.bannerStand = new ModelRenderer(a, 44, 0);
        modelBanner.bannerStand.method1829(-1.0f, -30.0f, -1.0f, 2, 42, 2, 0.0f);
        ModelBanner modelBanner4 = a;
        modelBanner.bannerTop = new ModelRenderer(a, 0, 42);
        modelBanner.bannerTop.method1829(-10.0f, -32.0f, -1.0f, 20, 2, 2, 0.0f);
    }

    public void renderBanner() {
        ModelBanner a;
        ModelBanner modelBanner = a;
        modelBanner.bannerSlate.rotateAngleX = -32.0f;
        modelBanner.bannerSlate.render(0.0625f);
        modelBanner.bannerStand.render(0.0625f);
        modelBanner.bannerTop.render(0.0625f);
    }
}

