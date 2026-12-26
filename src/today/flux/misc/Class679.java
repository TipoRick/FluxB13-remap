/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;

public final class Class679 {
    public static final int[] array = new int[VertexFormatElement$EnumUsage.values().length];

    static {
        try {
            Class679.array[VertexFormatElement$EnumUsage.UV.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Class679.array[VertexFormatElement$EnumUsage.PADDING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Class679.array[VertexFormatElement$EnumUsage.COLOR.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Class679.array[VertexFormatElement$EnumUsage.BLEND_WEIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    public Class679() {
        Class679 a;
    }
}

