/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.world.gen.layer.GenLayerEdge$Mode;

public class BlockLog$1 {
    public static final int[] field_180167_a = new int[GenLayerEdge$Mode.values().length];

    static {
        try {
            BlockLog$1.field_180167_a[GenLayerEdge$Mode.HEAT_ICE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLog$1.field_180167_a[GenLayerEdge$Mode.SPECIAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLog$1.field_180167_a[GenLayerEdge$Mode.COOL_WARM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

