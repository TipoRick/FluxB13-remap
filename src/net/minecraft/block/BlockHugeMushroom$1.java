/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockHugeMushroom$EnumType;

public class BlockHugeMushroom$1 {
    public static final int[] field_181092_a = new int[BlockHugeMushroom$EnumType.values().length];

    static {
        try {
            BlockHugeMushroom$1.field_181092_a[BlockHugeMushroom$EnumType.ALL_INSIDE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockHugeMushroom$1.field_181092_a[BlockHugeMushroom$EnumType.SOUTH_WEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockHugeMushroom$1.field_181092_a[BlockHugeMushroom$EnumType.WEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

