/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.EnumFacing$Axis;

public class BlockQuartz$1 {
    public static final int[] field_180101_a = new int[EnumFacing$Axis.values().length];

    static {
        try {
            BlockQuartz$1.field_180101_a[EnumFacing$Axis.Y.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockQuartz$1.field_180101_a[EnumFacing$Axis.Z.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockQuartz$1.field_180101_a[EnumFacing$Axis.X.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

