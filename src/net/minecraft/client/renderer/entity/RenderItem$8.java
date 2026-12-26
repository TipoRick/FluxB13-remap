/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;

public class RenderItem$8
implements ItemMeshDefinition {
    public final RenderItem field_178116_a;

    @Override
    public ModelResourceLocation getModelLocation(ItemStack a) {
        return new ModelResourceLocation("enchanted_book", "inventory");
    }

    public RenderItem$8(RenderItem a) {
        RenderItem$8 a2;
        a2.field_178116_a = a;
    }
}

