/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.block.BlockQuartz$EnumType;

public class ItemRenderer$1 {
    public static final int[] field_178094_a = new int[BlockQuartz$EnumType.values().length];

    static {
        try {
            ItemRenderer$1.field_178094_a[BlockQuartz$EnumType.CHISELED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ItemRenderer$1.field_178094_a[BlockQuartz$EnumType.DEFAULT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ItemRenderer$1.field_178094_a[BlockQuartz$EnumType.LINES_Z.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ItemRenderer$1.field_178094_a[BlockQuartz$EnumType.LINES_Y.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ItemRenderer$1.field_178094_a[BlockQuartz$EnumType.LINES_X.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

