/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.block.BlockDirt$DirtType;

public class SoundHandler$3 {
    public static final int[] field_148765_a = new int[BlockDirt$DirtType.values().length];

    static {
        try {
            SoundHandler$3.field_148765_a[BlockDirt$DirtType.PODZOL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SoundHandler$3.field_148765_a[BlockDirt$DirtType.DIRT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

