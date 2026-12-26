/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.network.play.server.S38PacketPlayerListItem$Action;

public class BlockSkull$2 {
    public static final int[] field_177063_a = new int[S38PacketPlayerListItem$Action.values().length];

    static {
        try {
            BlockSkull$2.field_177063_a[S38PacketPlayerListItem$Action.ADD_PLAYER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockSkull$2.field_177063_a[S38PacketPlayerListItem$Action.REMOVE_PLAYER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockSkull$2.field_177063_a[S38PacketPlayerListItem$Action.UPDATE_DISPLAY_NAME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockSkull$2.field_177063_a[S38PacketPlayerListItem$Action.UPDATE_LATENCY.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockSkull$2.field_177063_a[S38PacketPlayerListItem$Action.UPDATE_GAME_MODE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

