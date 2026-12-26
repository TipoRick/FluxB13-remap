/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.network.play.server.S42PacketCombatEvent$Event;

public class BlockPressurePlate$1 {
    public static final int[] field_180127_a = new int[S42PacketCombatEvent$Event.values().length];

    static {
        try {
            BlockPressurePlate$1.field_180127_a[S42PacketCombatEvent$Event.ENTITY_DIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockPressurePlate$1.field_180127_a[S42PacketCombatEvent$Event.END_COMBAT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

