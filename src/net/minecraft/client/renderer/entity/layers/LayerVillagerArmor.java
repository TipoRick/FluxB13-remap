/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelZombieVillager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

public class LayerVillagerArmor
extends LayerBipedArmor {
    public LayerVillagerArmor(RendererLivingEntity a) {
        super(a);
        LayerVillagerArmor a2;
    }

    @Override
    public void initArmor() {
        LayerVillagerArmor a;
        LayerVillagerArmor layerVillagerArmor = a;
        layerVillagerArmor.field_177186_d = new ModelZombieVillager(0.5f, 0.0f, true);
        LayerVillagerArmor layerVillagerArmor2 = a;
        layerVillagerArmor.field_177189_c = new ModelZombieVillager(1.0f, 0.0f, true);
    }
}

