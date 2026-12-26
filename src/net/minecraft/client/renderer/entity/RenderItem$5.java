/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;

public class RenderItem$5
implements ItemMeshDefinition {
    public final RenderItem field_178117_a;

    public RenderItem$5(RenderItem a) {
        RenderItem$5 a2;
        a2.field_178117_a = a;
    }

    @Override
    public ModelResourceLocation getModelLocation(ItemStack a) {
        if (ItemPotion.isEffectInstant(a.getMetadata())) {
            return new ModelResourceLocation("bottle_splash", "inventory");
        }
        return new ModelResourceLocation("bottle_drinkable", "inventory");
    }
}

