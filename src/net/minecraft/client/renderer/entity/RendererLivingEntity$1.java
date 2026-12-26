/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.entity.EnumCreatureType;

public class RendererLivingEntity$1 {
    public static final int[] field_178679_a = new int[EnumCreatureType.values().length];

    static {
        try {
            RendererLivingEntity$1.field_178679_a[EnumCreatureType.WATER_CREATURE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            RendererLivingEntity$1.field_178679_a[EnumCreatureType.CREATURE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            RendererLivingEntity$1.field_178679_a[EnumCreatureType.AMBIENT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            RendererLivingEntity$1.field_178679_a[EnumCreatureType.MONSTER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

