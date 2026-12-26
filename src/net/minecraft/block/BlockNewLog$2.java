/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockLog$EnumAxis;
import net.minecraft.block.BlockPlanks$EnumType;

public class BlockNewLog$2 {
    public static final int[] field_181093_a = new int[BlockLog$EnumAxis.values().length];
    public static final int[] field_180191_a;

    static {
        try {
            BlockNewLog$2.field_181093_a[BlockLog$EnumAxis.X.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockNewLog$2.field_181093_a[BlockLog$EnumAxis.NONE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockNewLog$2.field_181093_a[BlockLog$EnumAxis.Y.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockNewLog$2.field_181093_a[BlockLog$EnumAxis.Z.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_180191_a = new int[BlockPlanks$EnumType.values().length];
        try {
            BlockNewLog$2.field_180191_a[BlockPlanks$EnumType.SPRUCE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockNewLog$2.field_180191_a[BlockPlanks$EnumType.JUNGLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

