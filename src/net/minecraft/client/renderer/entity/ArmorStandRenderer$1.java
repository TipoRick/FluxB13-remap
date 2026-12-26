/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelArmorStandArmor;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

public class ArmorStandRenderer$1
extends LayerBipedArmor {
    public final ArmorStandRenderer field_177196_a;

    /*
     * WARNING - void declaration
     */
    public ArmorStandRenderer$1(ArmorStandRenderer armorStandRenderer, RendererLivingEntity rendererLivingEntity) {
        ArmorStandRenderer$1 a;
        void a2;
        a.field_177196_a = a2;
        super(rendererLivingEntity);
    }

    @Override
    public void initArmor() {
        ArmorStandRenderer$1 a;
        ArmorStandRenderer$1 armorStandRenderer$1 = a;
        armorStandRenderer$1.field_177186_d = new ModelArmorStandArmor(0.5f);
        ArmorStandRenderer$1 armorStandRenderer$12 = a;
        armorStandRenderer$1.field_177189_c = new ModelArmorStandArmor(1.0f);
    }
}

