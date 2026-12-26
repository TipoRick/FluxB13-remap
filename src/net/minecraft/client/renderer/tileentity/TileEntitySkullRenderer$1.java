/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import net.minecraft.util.EnumFacing;

public class TileEntitySkullRenderer$1 {
    public static final int[] field_178458_a = new int[EnumFacing.values().length];

    static {
        try {
            TileEntitySkullRenderer$1.field_178458_a[EnumFacing.UP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TileEntitySkullRenderer$1.field_178458_a[EnumFacing.EAST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TileEntitySkullRenderer$1.field_178458_a[EnumFacing.WEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TileEntitySkullRenderer$1.field_178458_a[EnumFacing.NORTH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

