/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

import net.minecraft.block.BlockRailBase$EnumRailDirection;

public class BreakingFour$1 {
    public static final int[] field_178419_a = new int[BlockRailBase$EnumRailDirection.values().length];

    static {
        try {
            BreakingFour$1.field_178419_a[BlockRailBase$EnumRailDirection.ASCENDING_SOUTH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BreakingFour$1.field_178419_a[BlockRailBase$EnumRailDirection.ASCENDING_WEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BreakingFour$1.field_178419_a[BlockRailBase$EnumRailDirection.ASCENDING_NORTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BreakingFour$1.field_178419_a[BlockRailBase$EnumRailDirection.NORTH_SOUTH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BreakingFour$1.field_178419_a[BlockRailBase$EnumRailDirection.NORTH_WEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BreakingFour$1.field_178419_a[BlockRailBase$EnumRailDirection.SOUTH_EAST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

