/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.network;

import net.minecraft.network.play.server.S38PacketPlayerListItem$Action;
import net.minecraft.network.play.server.S45PacketTitle$Type;

public class NetHandlerPlayClient$4 {
    public static final int[] field_178885_a = new int[S38PacketPlayerListItem$Action.values().length];
    public static final int[] field_178884_b;

    static {
        try {
            NetHandlerPlayClient$4.field_178885_a[S38PacketPlayerListItem$Action.ADD_PLAYER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayClient$4.field_178885_a[S38PacketPlayerListItem$Action.REMOVE_PLAYER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayClient$4.field_178885_a[S38PacketPlayerListItem$Action.UPDATE_DISPLAY_NAME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayClient$4.field_178885_a[S38PacketPlayerListItem$Action.UPDATE_LATENCY.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_178884_b = new int[S45PacketTitle$Type.values().length];
        try {
            NetHandlerPlayClient$4.field_178884_b[S45PacketTitle$Type.RESET.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayClient$4.field_178884_b[S45PacketTitle$Type.TITLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayClient$4.field_178884_b[S45PacketTitle$Type.CLEAR.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

