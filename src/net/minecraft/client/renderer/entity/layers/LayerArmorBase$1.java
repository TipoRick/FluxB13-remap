/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.item.ItemArmor$ArmorMaterial;

public class LayerArmorBase$1 {
    public static final int[] field_178747_a = new int[ItemArmor$ArmorMaterial.values().length];

    static {
        try {
            LayerArmorBase$1.field_178747_a[ItemArmor$ArmorMaterial.IRON.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            LayerArmorBase$1.field_178747_a[ItemArmor$ArmorMaterial.DIAMOND.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            LayerArmorBase$1.field_178747_a[ItemArmor$ArmorMaterial.GOLD.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            LayerArmorBase$1.field_178747_a[ItemArmor$ArmorMaterial.CHAIN.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            LayerArmorBase$1.field_178747_a[ItemArmor$ArmorMaterial.LEATHER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

