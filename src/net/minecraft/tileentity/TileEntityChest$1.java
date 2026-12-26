/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.util.EnumFacing;

public class TileEntityChest$1 {
    public static final int[] field_177366_a = new int[EnumFacing.values().length];

    static {
        try {
            TileEntityChest$1.field_177366_a[EnumFacing.WEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TileEntityChest$1.field_177366_a[EnumFacing.NORTH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

