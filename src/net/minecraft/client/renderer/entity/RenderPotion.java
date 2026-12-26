/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class RenderPotion
extends RenderSnowball {
    public ItemStack func_177082_d(EntityPotion a) {
        RenderPotion a2;
        return new ItemStack(a2.field_177084_a, 1, a.getPotionDamage());
    }

    public RenderPotion(RenderManager a, RenderItem a2) {
        super(a, Items.potionitem, a2);
        RenderPotion a3;
    }
}

