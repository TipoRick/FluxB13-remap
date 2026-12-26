/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import net.minecraft.block.BlockSilverfish$EnumType;

public class S38PacketPlayerListItem$1 {
    public static final int[] field_179938_a = new int[BlockSilverfish$EnumType.values().length];

    static {
        try {
            S38PacketPlayerListItem$1.field_179938_a[BlockSilverfish$EnumType.STONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            S38PacketPlayerListItem$1.field_179938_a[BlockSilverfish$EnumType.STONEBRICK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            S38PacketPlayerListItem$1.field_179938_a[BlockSilverfish$EnumType.CRACKED_STONEBRICK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            S38PacketPlayerListItem$1.field_179938_a[BlockSilverfish$EnumType.COBBLESTONE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            S38PacketPlayerListItem$1.field_179938_a[BlockSilverfish$EnumType.MOSSY_STONEBRICK.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

