/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.client.renderer.block.model.ItemModelGenerator$SpanFacing;

public class BlockTripWireHook$1 {
    public static final int[] field_177056_a = new int[ItemModelGenerator$SpanFacing.values().length];

    static {
        try {
            BlockTripWireHook$1.field_177056_a[ItemModelGenerator$SpanFacing.DOWN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockTripWireHook$1.field_177056_a[ItemModelGenerator$SpanFacing.RIGHT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockTripWireHook$1.field_177056_a[ItemModelGenerator$SpanFacing.UP.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockTripWireHook$1.field_177056_a[ItemModelGenerator$SpanFacing.LEFT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

