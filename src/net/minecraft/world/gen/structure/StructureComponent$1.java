/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import net.minecraft.network.EnumConnectionState;

public class StructureComponent$1 {
    public static final int[] field_176100_a = new int[EnumConnectionState.values().length];

    static {
        try {
            StructureComponent$1.field_176100_a[EnumConnectionState.LOGIN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StructureComponent$1.field_176100_a[EnumConnectionState.PLAY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

