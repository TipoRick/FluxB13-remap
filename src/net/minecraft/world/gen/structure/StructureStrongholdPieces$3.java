/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;

public class StructureStrongholdPieces$3 {
    public static final int[] field_75245_a = new int[EntityMinecart$EnumMinecartType.values().length];
    public static final int[] field_175951_b;

    static {
        try {
            StructureStrongholdPieces$3.field_75245_a[EntityMinecart$EnumMinecartType.FURNACE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StructureStrongholdPieces$3.field_75245_a[EntityMinecart$EnumMinecartType.SPAWNER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StructureStrongholdPieces$3.field_75245_a[EntityMinecart$EnumMinecartType.HOPPER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StructureStrongholdPieces$3.field_75245_a[EntityMinecart$EnumMinecartType.RIDEABLE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StructureStrongholdPieces$3.field_75245_a[EntityMinecart$EnumMinecartType.CHEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_175951_b = new int[MovingObjectPosition$MovingObjectType.values().length];
        try {
            StructureStrongholdPieces$3.field_175951_b[MovingObjectPosition$MovingObjectType.MISS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StructureStrongholdPieces$3.field_175951_b[MovingObjectPosition$MovingObjectType.ENTITY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StructureStrongholdPieces$3.field_175951_b[MovingObjectPosition$MovingObjectType.BLOCK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

