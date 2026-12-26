/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;

public class GenLayerEdge$1 {
    public static final int[] field_151642_a = new int[VertexFormatElement$EnumUsage.values().length];

    static {
        try {
            GenLayerEdge$1.field_151642_a[VertexFormatElement$EnumUsage.BLEND_WEIGHT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GenLayerEdge$1.field_151642_a[VertexFormatElement$EnumUsage.COLOR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GenLayerEdge$1.field_151642_a[VertexFormatElement$EnumUsage.PADDING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

