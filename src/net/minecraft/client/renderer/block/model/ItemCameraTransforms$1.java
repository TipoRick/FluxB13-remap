/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

import net.minecraft.network.play.server.S44PacketWorldBorder$Action;

public class ItemCameraTransforms$1 {
    public static final int[] field_181684_a = new int[S44PacketWorldBorder$Action.values().length];

    static {
        try {
            ItemCameraTransforms$1.field_181684_a[S44PacketWorldBorder$Action.SET_WARNING_TIME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ItemCameraTransforms$1.field_181684_a[S44PacketWorldBorder$Action.LERP_SIZE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ItemCameraTransforms$1.field_181684_a[S44PacketWorldBorder$Action.SET_SIZE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ItemCameraTransforms$1.field_181684_a[S44PacketWorldBorder$Action.SET_WARNING_BLOCKS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ItemCameraTransforms$1.field_181684_a[S44PacketWorldBorder$Action.SET_CENTER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ItemCameraTransforms$1.field_181684_a[S44PacketWorldBorder$Action.INITIALIZE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

