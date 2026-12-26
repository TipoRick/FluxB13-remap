/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelSign
extends ModelBase {
    public ModelRenderer signBoard;
    public ModelRenderer signStick;

    public ModelSign() {
        ModelSign a;
        ModelSign modelSign = a;
        modelSign.signStick.render(0.0625f);
        modelSign.signBoard.render(0.0625f);
    }

    public void renderSign() {
        ModelSign a;
        ModelSign modelSign = a;
        ((ModelBase)modelSign)();
        modelSign.signStick = new ModelRenderer(a, 0, 0);
        a.signStick.method1829(-12.0f, -14.0f, -1.0f, 24, 12, 2, 0.0f);
        ModelSign modelSign2 = a;
        modelSign.signBoard = new ModelRenderer(a, 0, 14);
        modelSign.signBoard.method1829(-1.0f, -2.0f, -1.0f, 2, 14, 2, 0.0f);
    }
}

