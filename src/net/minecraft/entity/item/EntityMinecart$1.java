/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.block.BlockRailBase$EnumRailDirection;
import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;

public class EntityMinecart$1 {
    public static final int[] field_180037_a = new int[BlockRailBase$EnumRailDirection.values().length];
    public static final int[] field_180036_b;

    static {
        try {
            EntityMinecart$1.field_180037_a[BlockRailBase$EnumRailDirection.ASCENDING_NORTH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityMinecart$1.field_180037_a[BlockRailBase$EnumRailDirection.NORTH_SOUTH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityMinecart$1.field_180037_a[BlockRailBase$EnumRailDirection.NORTH_WEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityMinecart$1.field_180037_a[BlockRailBase$EnumRailDirection.SOUTH_EAST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_180036_b = new int[EntityMinecart$EnumMinecartType.values().length];
        try {
            EntityMinecart$1.field_180036_b[EntityMinecart$EnumMinecartType.SPAWNER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityMinecart$1.field_180036_b[EntityMinecart$EnumMinecartType.FURNACE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityMinecart$1.field_180036_b[EntityMinecart$EnumMinecartType.HOPPER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityMinecart$1.field_180036_b[EntityMinecart$EnumMinecartType.TNT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityMinecart$1.field_180036_b[EntityMinecart$EnumMinecartType.RIDEABLE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityMinecart$1.field_180036_b[EntityMinecart$EnumMinecartType.CHEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

