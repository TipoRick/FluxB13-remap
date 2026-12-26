/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;

public class LayerBipedArmor
extends LayerArmorBase {
    @Override
    public void initArmor() {
        ModelBiped modelBiped;
        ModelBiped modelBiped2;
        LayerBipedArmor a;
        LayerBipedArmor layerBipedArmor = a;
        modelBiped2.postRenderArm(0.5f);
        layerBipedArmor.field_177186_d = modelBiped2;
        LayerBipedArmor layerBipedArmor2 = a;
        modelBiped.postRenderArm(1.0f);
        layerBipedArmor.field_177189_c = modelBiped;
    }

    public LayerBipedArmor(RendererLivingEntity a) {
        super(a);
        LayerBipedArmor a2;
    }

    public void func_177194_a(ModelBiped a) {
        a.setInvisible(false);
    }

    /*
     * WARNING - void declaration
     */
    public void func_177179_a(ModelBiped modelBiped, int n) {
        void a;
        LayerBipedArmor a2;
        a2.func_177194_a((ModelBiped)a);
        switch (n) {
            case 1: {
                void v0 = a;
                while (false) {
                }
                v0.bipedRightLeg.compiled = true;
                v0.bipedRightArm.compiled = true;
                return;
            }
            case 2: {
                void v1 = a;
                v1.bipedHead.compiled = true;
                v1.bipedRightLeg.compiled = true;
                v1.bipedRightArm.compiled = true;
                return;
            }
            case 3: {
                void v2 = a;
                v2.bipedHead.compiled = true;
                v2.bipedLeftLeg.compiled = true;
                v2.bipedLeftArm.compiled = true;
                return;
            }
            case 4: {
                void v3 = a;
                v3.bipedHeadwear.compiled = true;
                v3.bipedBody.compiled = true;
            }
        }
    }
}

