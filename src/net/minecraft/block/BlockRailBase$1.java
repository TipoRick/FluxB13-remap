/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockRailBase$EnumRailDirection;

public class BlockRailBase$1 {
    public static final int[] field_180371_a = new int[BlockRailBase$EnumRailDirection.values().length];

    static {
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.ASCENDING_SOUTH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.ASCENDING_WEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.ASCENDING_NORTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.NORTH_SOUTH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.NORTH_WEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.SOUTH_EAST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.NORTH_EAST.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.ASCENDING_EAST.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.SOUTH_WEST.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockRailBase$1.field_180371_a[BlockRailBase$EnumRailDirection.EAST_WEST.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

