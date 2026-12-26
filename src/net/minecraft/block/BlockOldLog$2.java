/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockLog$EnumAxis;
import net.minecraft.block.BlockPlanks$EnumType;

public class BlockOldLog$2 {
    public static final int[] field_181094_a = new int[BlockLog$EnumAxis.values().length];
    public static final int[] field_180203_a;

    static {
        try {
            BlockOldLog$2.field_181094_a[BlockLog$EnumAxis.X.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockOldLog$2.field_181094_a[BlockLog$EnumAxis.NONE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockOldLog$2.field_181094_a[BlockLog$EnumAxis.Y.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockOldLog$2.field_181094_a[BlockLog$EnumAxis.Z.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_180203_a = new int[BlockPlanks$EnumType.values().length];
        try {
            BlockOldLog$2.field_180203_a[BlockPlanks$EnumType.OAK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockOldLog$2.field_180203_a[BlockPlanks$EnumType.DARK_OAK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockOldLog$2.field_180203_a[BlockPlanks$EnumType.BIRCH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockOldLog$2.field_180203_a[BlockPlanks$EnumType.ACACIA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

