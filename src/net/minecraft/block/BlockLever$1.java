/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockLever$EnumOrientation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;

public class BlockLever$1 {
    public static final int[] field_180165_a;
    public static final int[] field_180163_b;
    public static final int[] field_180164_c;

    static {
        field_180163_b = new int[EnumFacing$Axis.values().length];
        try {
            BlockLever$1.field_180163_b[EnumFacing$Axis.Y.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180163_b[EnumFacing$Axis.X.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_180165_a = new int[BlockLever$EnumOrientation.values().length];
        try {
            BlockLever$1.field_180165_a[BlockLever$EnumOrientation.UP_Z.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180165_a[BlockLever$EnumOrientation.DOWN_X.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180165_a[BlockLever$EnumOrientation.EAST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180165_a[BlockLever$EnumOrientation.NORTH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180165_a[BlockLever$EnumOrientation.DOWN_Z.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180165_a[BlockLever$EnumOrientation.UP_X.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180165_a[BlockLever$EnumOrientation.WEST.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180165_a[BlockLever$EnumOrientation.SOUTH.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_180164_c = new int[EnumFacing.values().length];
        try {
            BlockLever$1.field_180164_c[EnumFacing.SOUTH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180164_c[EnumFacing.DOWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180164_c[EnumFacing.WEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180164_c[EnumFacing.NORTH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180164_c[EnumFacing.UP.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockLever$1.field_180164_c[EnumFacing.EAST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

