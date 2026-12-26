/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.util.EnumFacing$Axis;

public class TileEntityPiston$1 {
    public static final int[] field_177248_a = new int[EnumFacing$Axis.values().length];

    static {
        try {
            TileEntityPiston$1.field_177248_a[EnumFacing$Axis.Y.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TileEntityPiston$1.field_177248_a[EnumFacing$Axis.Z.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TileEntityPiston$1.field_177248_a[EnumFacing$Axis.X.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

