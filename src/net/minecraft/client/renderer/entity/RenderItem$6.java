/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;

public class RenderItem$6
implements ItemMeshDefinition {
    public final RenderItem field_178118_a;

    public RenderItem$6(RenderItem a) {
        RenderItem$6 a2;
        a2.field_178118_a = a;
    }

    @Override
    public ModelResourceLocation getModelLocation(ItemStack a) {
        return new ModelResourceLocation("spawn_egg", "inventory");
    }
}

