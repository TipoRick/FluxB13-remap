/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.item.EnumAction;

public class BlockFarmland$1 {
    public static final int[] field_181625_a = new int[EnumAction.values().length];

    static {
        try {
            BlockFarmland$1.field_181625_a[EnumAction.DRINK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockFarmland$1.field_181625_a[EnumAction.NONE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockFarmland$1.field_181625_a[EnumAction.BLOCK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockFarmland$1.field_181625_a[EnumAction.BOW.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockFarmland$1.field_181625_a[EnumAction.EAT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

