/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import net.minecraft.client.audio.SoundList$SoundEntry$Type;

public class StructureVillagePieces$1 {
    public static final int[] field_176064_a = new int[SoundList$SoundEntry$Type.values().length];

    static {
        try {
            StructureVillagePieces$1.field_176064_a[SoundList$SoundEntry$Type.SOUND_EVENT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StructureVillagePieces$1.field_176064_a[SoundList$SoundEntry$Type.FILE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

